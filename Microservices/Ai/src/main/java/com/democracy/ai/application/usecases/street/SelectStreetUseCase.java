package com.democracy.ai.application.usecases.street;

import com.democracy.ai.domain.models.Street;
import com.democracy.ai.domain.ports.in.street.SelectStreetIn;
import com.democracy.ai.domain.ports.out.StreetOut;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.List;

@Component
public class SelectStreetUseCase implements SelectStreetIn {

    private final StreetOut streetOut;

    public SelectStreetUseCase(StreetOut streetOut) {
        this.streetOut = streetOut;
    }

    @Override
    public List<Street> findStreetsNeo4j(List<String> streets) {
        return streetOut.findStreetsNeo4j(streets);
    }

    @Override
    public List<Street> findAll() {
        return streetOut.findAll();
    }

    @Override
    public Integer selectCount() {
        return streetOut.selectCount();
    }
}
