package com.democracy.ai.application.usecases.street;

import com.democracy.ai.domain.models.Street;
import com.democracy.ai.domain.ports.in.street.CreateStreetIn;
import com.democracy.ai.domain.ports.out.StreetOut;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class CreateStreetUseCase implements CreateStreetIn {

    private final StreetOut streetOut;

    public CreateStreetUseCase(StreetOut streetOut) {
        this.streetOut = streetOut;
    }

    @Override
    public Mono<?> createStreet(Street street) {
        return streetOut.createStreet(street);
    }

    @Override
    public Mono<?> createMultipleStreet(List<Street> streetList) {
        return streetOut.createMultipleStreetNode4J(streetList);
    }

    @Override
    public Mono<?> createMultipleStreetNode4J(List<Street> streetList) {
        return streetOut.createMultipleStreetNode4J(streetList);
    }
}
