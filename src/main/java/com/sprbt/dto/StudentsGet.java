package com.sprbt.dto;

public record StudentsGet(
        String firstName,
        String lastName,
        String email,
        int age
) {
}
