package com.epam.task4;

import com.epam.task4.service.HiredEmployeesService;
import com.epam.task4.service.SalaryService;
import com.epam.task4.service.impl.MockHiredEmployeesService;
import com.epam.task4.service.impl.MockSalaryService;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EmployeeMain {
    public static void main(String[] args) {
        ExecutorService ioPool = Executors.newFixedThreadPool(
                Math.max(4, Runtime.getRuntime().availableProcessors()));

        HiredEmployeesService hiredSvc = new MockHiredEmployeesService(ioPool);
        SalaryService salarySvc = new MockSalaryService(ioPool);

        var orchestrator = new EmployeeOrchestrator(hiredSvc, salarySvc);

        orchestrator.fetchHiresWithSalaries()
                .thenAccept(list -> list.forEach(System.out::println))
                .toCompletableFuture()
                .join();

        ioPool.shutdown();
    }
}
