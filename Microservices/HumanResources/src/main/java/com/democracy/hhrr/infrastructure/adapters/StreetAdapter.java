package com.democracy.hhrr.infrastructure.adapters;

import com.democracy.hhrr.domain.models.Street;
import com.democracy.hhrr.domain.ports.out.StreetOut;
import com.democracy.hhrr.infrastructure.repository.mybatis.jdbc.mappers.StreetMapperSecuencial;
import com.democracy.hhrr.infrastructure.repository.mybatis.r2dbc.mappers.StreetMapper;
import com.democracy.hhrr.infrastructure.repository.neo4j.StreetN4jRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class StreetAdapter implements StreetOut {

    @Autowired
    private StreetMapper streetMapper;

    @Autowired
    private StreetN4jRepository n4jRepository;

    @Autowired
    private StreetMapperSecuencial streetMapperSecuencial;




    @Override
    public Mono<Integer> createStreet(Street street) {
        return streetMapper.insert(street);
    }

    @Override
    public Mono<Integer> createMultipleStreet(List<Street> streetList) {
        return streetMapper.insertMultiple(streetList);
    }

    @Override
    public Mono<Integer> deleteStreet(String streetId) {
        return this.streetMapper.deleteStreet(streetId);
    }

    @Override
    public Flux<Street> selectStreet(Street street) {
        return this.streetMapper.selectStreet(street);
    }

    @Override
    public Mono<Long> selectCount() {
        return this.streetMapper.count();
    }

    @Override
    public Mono<Integer> updateStreet(Street street) {
        return this.streetMapper.updateSelectiveByPrimaryKey(street);
    }

    @Override
    public List<Street> selectStreetSecuencia(Street street) {
        return streetMapperSecuencial.selectStreet(street);
    }

    @Override
    public Mono<?> createMultipleStreetNode4J(List<Street> streetList) {
        var returnValue = n4jRepository.saveAll(streetList);
        return Mono.just(returnValue);
    }
}
