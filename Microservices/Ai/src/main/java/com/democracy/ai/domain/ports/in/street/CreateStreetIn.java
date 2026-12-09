package com.democracy.ai.domain.ports.in.street;

import com.democracy.ai.domain.models.Street;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CreateStreetIn {

    Mono<?> createStreet(Street street);
    Mono<?>createMultipleStreet(List<Street> streetList);
    Mono<?> createMultipleStreetNode4J(List<Street> streetList);
}
