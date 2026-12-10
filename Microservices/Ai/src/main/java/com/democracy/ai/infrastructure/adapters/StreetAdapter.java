package com.democracy.ai.infrastructure.adapters;

import com.democracy.ai.domain.models.Street;
import com.democracy.ai.domain.ports.out.StreetOut;
import com.democracy.ai.infrastructure.repository.neo4j.StreetN4jRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class StreetAdapter implements StreetOut {

    private final StreetN4jRepository n4jRepository;

    public StreetAdapter(StreetN4jRepository n4jRepository) {
        this.n4jRepository = n4jRepository;
    }

    @Override
    public Mono<?> createStreet(Street street) {
        return null;
    }

    @Override
    public Mono<?> createMultipleStreet(List<Street> streetList) {
        return null;
    }

    @Override
    public Mono<?> createMultipleStreetNode4J(List<Street> streetList) {
        return null;
    }

    @Override
    public List<Street> findStreetsNeo4j(List<String> streets) {
        return n4jRepository.findStreets(streets);
    }

    @Override
    public List<Street> findAll() {
        return n4jRepository.findAll();
    }

    @Override
    public Integer selectCount() {
        return n4jRepository.selectCount();
    }
}
