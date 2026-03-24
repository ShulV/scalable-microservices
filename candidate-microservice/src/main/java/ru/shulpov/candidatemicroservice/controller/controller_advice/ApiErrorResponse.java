package ru.shulpov.candidatemicroservice.controller.controller_advice;

import java.util.List;

public record ApiErrorResponse(
        String timestamp,
        String message,
        String path,
        List<FieldValidationError> fieldErrors
) {
}
