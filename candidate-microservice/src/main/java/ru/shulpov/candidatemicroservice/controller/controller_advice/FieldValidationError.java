package ru.shulpov.candidatemicroservice.controller.controller_advice;

public record FieldValidationError(
        String field,
        String message
) {
}