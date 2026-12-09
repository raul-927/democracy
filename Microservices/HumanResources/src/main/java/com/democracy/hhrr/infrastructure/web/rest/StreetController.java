package com.democracy.hhrr.infrastructure.web.rest;


import com.democracy.hhrr.application.services.StreetService;
import com.democracy.hhrr.domain.models.Street;
import com.democracy.hhrr.infrastructure.repository.neo4j.StreetN4jRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.neo4j.Neo4jVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/humanresources/street")
@RefreshScope
public class StreetController {



    private final ChatClient chatClient;

    private final Neo4jVectorStore vectorStore;

    private final StreetN4jRepository n4jRepository;

    @Autowired
    private StreetService streetService;

    public StreetController(ChatClient.Builder chatClient, Neo4jVectorStore vectorStore, StreetN4jRepository n4jRepository) {
        this.chatClient = chatClient.build();
        this.vectorStore = vectorStore;
        this.n4jRepository = n4jRepository;
    }

    @PostMapping(
            value = "/select",
            produces = {MediaType.TEXT_EVENT_STREAM_VALUE, MediaType.APPLICATION_JSON_VALUE})
    public Flux<Street> selectStreet(){
        return this.streetService.selectStreet(new Street())
                .map(m -> new Street(m.getStreetId(), m.getStreetName(), m.getStreetType()))
                .sort(Comparator.comparing(Street::getStreetName))
                .doOnNext(d->{
                })
                .delayElements(Duration.ofSeconds(1));
    }


    @GetMapping(
            value = "/selectp", produces = {MediaType.TEXT_EVENT_STREAM_VALUE})
    public Flux<String> selectStreetp(){
        return Flux.interval(Duration.ofSeconds(1))
                .doOnNext(index ->System.out.println("Event " + (index + 1) +", "))
                .map(index -> "Event " + (index + 1) +", ")
                .take(10);
    }

    @PostMapping(
            value="/save",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<?> createStreet(@RequestBody Street street){
        return this.streetService.createStreet(street);
    }

    @PostMapping(
            value="/insert",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<?> insertMultiple(@RequestBody List<Street> street){
        return streetService.createMultipleStreet(street);
    }

    @PostMapping(
            value="/insertnode",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<?> insertMultipleNode4j(@RequestBody List<Street> street){
        return streetService.createMultipleStreetNode4J(street);
    }

    @PutMapping(
            value="/update",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<Integer> updateStreet(@RequestBody Street street){
        return this.streetService.updateStreet(street);
    }

    @GetMapping(value="/select-count", produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<Long> selectCount(){
        return this.streetService.selectCount();
    }

    @DeleteMapping(value="/delete/{streetId}")
    public Mono<Integer> deleteStreet(@PathVariable String streetId){
        return this.streetService.deleteStreet(streetId);
    }

    @PostMapping(
            value = "/selectsecuencial",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces ={MediaType.APPLICATION_JSON_VALUE})
    @ResponseBody
    public ResponseEntity<?> getStreetSecuencial(@RequestBody Street street){
        HttpHeaders headers = new HttpHeaders();
        List<Street> streetListResponse = this.streetService.selectStreetSecuencia(street);
        //String message = this.getIAdemo("please tell me about books that have dragons and magic");
        //System.out.println("MESSAGE: "+message);
        return new ResponseEntity<>(streetListResponse, headers, HttpStatus.OK);
    }

    private String getIAdemo(@RequestParam String searchPhrase){
        String prompt = """
            You are a book expert providing recommendations from high-quality book information in the CONTEXT section.
            Please summarize the books provided in the context section.
            
            CONTEXT:
            {context}
            
            PHRASE:
            {searchPhrase}
            """;
        List<Document> results = vectorStore.similaritySearch(searchPhrase);
        List<Street> streetList = n4jRepository.findStreets(results.stream().map(Document::getId).toList());

        var template = new PromptTemplate(prompt).create(
                Map.of("context", streetList.stream().map(Street::toString).collect(Collectors.joining("\n")),
                        "searchPhrase", searchPhrase)
        );
        System.out.println("----- PROMPT -----");
        System.out.println(template);

        //call the LLM with the message and return the answer string (content)
        return chatClient.prompt(template).call().content();
    }

}
