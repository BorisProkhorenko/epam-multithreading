package com.epam.task4.service;

import com.epam.task4.dto.Employee;

import java.util.List;
import java.util.concurrent.CompletionStage;

public interface HiredEmployeesService {
    CompletionStage<List<Employee>> hiredEmployees();
}
