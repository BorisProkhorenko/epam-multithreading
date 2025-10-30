package com.epam.task4.service;

import java.math.BigDecimal;
import java.util.concurrent.CompletionStage;

public interface SalaryService {
    CompletionStage<BigDecimal> getSalary(long employeeId);
}
