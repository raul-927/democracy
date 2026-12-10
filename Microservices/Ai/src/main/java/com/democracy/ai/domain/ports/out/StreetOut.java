package com.democracy.ai.domain.ports.out;

import com.democracy.ai.domain.models.Street;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface StreetOut {

    Mono<?> createStreet(Street street);
    Mono<?>createMultipleStreet(List<Street> streetList);
    Mono<?> createMultipleStreetNode4J(List<Street> streetList);
    List<Street> findStreetsNeo4j(List<String> streets);
    List<Street>findAll();
    Integer selectCount();
}
