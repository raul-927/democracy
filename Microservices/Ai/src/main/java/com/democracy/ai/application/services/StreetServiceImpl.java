package com.democracy.ai.application.services;

import com.democracy.ai.domain.models.Street;
import com.democracy.ai.domain.ports.in.street.CreateStreetIn;
import com.democracy.ai.domain.ports.in.street.SelectStreetIn;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class StreetServiceImpl implements StreetService{

    private final CreateStreetIn createStreetIn;
    private final SelectStreetIn selectStreetIn;

    public StreetServiceImpl(CreateStreetIn createStreetIn, SelectStreetIn selectStreetIn) {
        this.createStreetIn = createStreetIn;
        this.selectStreetIn = selectStreetIn;
    }


    @Override
    public Mono<?> createStreet(Street street) {
        return this.createStreetIn.createStreet(street);
    }

    @Override
    public Mono<?> createMultipleStreet(List<Street> streetList) {
        return this.createStreetIn.createMultipleStreet(streetList);
    }

    @Override
    public Mono<?> createMultipleStreetNode4J(List<Street> streetList) {
        return createStreetIn.createMultipleStreetNode4J(streetList);
    }

    @Override
    public List<Street> findStreetsNeo4j(List<String> streets) {
        return selectStreetIn.findStreetsNeo4j(streets);
    }

    @Override
    public List<Street> findAll() {
        return selectStreetIn.findAll();
    }

    @Override
    public Integer selectCount() {
        return selectStreetIn.selectCount();
    }


}