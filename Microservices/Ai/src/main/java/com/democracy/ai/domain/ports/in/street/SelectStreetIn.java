package com.democracy.ai.domain.ports.in.street;

import com.democracy.ai.domain.models.Street;
import reactor.core.publisher.Flux;

import java.util.List;

public interface SelectStreetIn {
    List<Street>findStreetsNeo4j(List<String> streets);
    List<Street>findAll();
    Integer selectCount();
}
