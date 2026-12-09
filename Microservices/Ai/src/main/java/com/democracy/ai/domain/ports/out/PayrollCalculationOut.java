package com.democracy.ai.domain.ports.out;

import com.democracy.ai.domain.records.PayrollRequest;
import com.democracy.ai.domain.records.PayrollResponse;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface PayrollCalculationOut {
    Mono<PayrollResponse> calculatePayroll(Mono<PayrollResponse> response);
}
