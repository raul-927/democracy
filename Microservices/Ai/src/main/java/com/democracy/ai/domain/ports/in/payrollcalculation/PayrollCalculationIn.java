package com.democracy.ai.domain.ports.in.payrollcalculation;

import com.democracy.ai.domain.records.PayrollRequest;
import com.democracy.ai.domain.records.PayrollResponse;
import reactor.core.publisher.Mono;

public interface PayrollCalculationIn {
    Mono<PayrollResponse> calculatePayroll(PayrollRequest request);
}
