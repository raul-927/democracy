package com.democracy.hhrr.infrastructure.web.rest;



import com.democracy.hhrr.application.services.aux.CityNeighborhoodService;
import com.democracy.hhrr.domain.aux.CityNeighborhood;
import com.democracy.hhrr.domain.models.Street;
import com.democracy.hhrr.infrastructure.repository.neo4j.StreetN4jRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.neo4j.Neo4jVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/humanresources/cityneigh")
@RefreshScope
public class CityNeighController {

    @Autowired
    private CityNeighborhoodService cityNeighborhoodService;

    @PostMapping(
            value="/insert",
            consumes ={MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public Mono<Integer> insertMultipleCityNeigh(@RequestBody List<CityNeighborhood> cityNeighborhoodList){
        return cityNeighborhoodService.createMultipleCityNeigh(cityNeighborhoodList);
    }





}
