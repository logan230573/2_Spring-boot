package com.logan.employee_api.model;

public record Employee(
        Long id,
        String name,
        String department) {
}