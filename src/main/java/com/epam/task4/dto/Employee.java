package com.epam.task4.dto;

import java.math.BigDecimal;

public record Employee(long id, String firstName, String lastName, BigDecimal salary) {
    public Employee withSalary(BigDecimal s) {
        return new Employee(id, firstName, lastName, s);
    }

    @Override public String toString() {
        return "%d: %s %s — salary=%s".formatted(id, firstName, lastName, salary);
    }
}
