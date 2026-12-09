package com.democracy.ai.infrastructure.web.rest;

import com.democracy.ai.application.services.StreetService;
import com.democracy.ai.domain.models.Street;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.neo4j.Neo4jVectorStore;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ai")
@RefreshScope
public class AiController {

    private final ChatClient chatClient;

    private final Neo4jVectorStore vectorStore;

    private final StreetService streetService;

    public AiController(ChatClient.Builder chatClient, Neo4jVectorStore vectorStore, StreetService streetService) {
        this.chatClient = chatClient.build();
        this.vectorStore = vectorStore;
        this.streetService = streetService;
    }

    @PostMapping(
            value="/insertnode",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<?> insertMultipleNode4j(@RequestBody List<Street> street){
        return streetService.createMultipleStreetNode4J(street);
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
        List<Street> streetList = streetService.findStreetsNeo4j(results.stream().map(Document::getId).toList());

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

