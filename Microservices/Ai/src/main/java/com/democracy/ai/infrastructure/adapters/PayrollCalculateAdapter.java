package com.democracy.ai.infrastructure.adapters;

import com.democracy.ai.domain.ports.out.PayrollCalculationOut;
import com.democracy.ai.domain.records.PayrollResponse;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class PayrollCalculateAdapter implements PayrollCalculationOut {
    @Override
    public Mono<PayrollResponse> calculatePayroll(Mono<PayrollResponse> response) {
        return response;
    }
}
