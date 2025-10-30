package com.epam.task4;

import com.epam.task4.dto.Employee;
import com.epam.task4.service.HiredEmployeesService;
import com.epam.task4.service.SalaryService;
import com.epam.task4.util.Stages;

import java.util.List;
import java.util.concurrent.CompletionStage;

public class EmployeeOrchestrator {

    private final HiredEmployeesService hiredService;
    private final SalaryService salaryService;

    public EmployeeOrchestrator(HiredEmployeesService hiredService, SalaryService salaryService) {
        this.hiredService = hiredService;
        this.salaryService = salaryService;
    }

    public CompletionStage<List<Employee>> fetchHiresWithSalaries() {
        return hiredService.hiredEmployees()
                .thenCompose(hires -> {
                    var stages = hires.stream()
                            .map(emp -> salaryService.getSalary(emp.id())
                                    .thenApply(emp::withSalary))
                            .toList();
                    return Stages.sequence(stages);
                });
    }
}
