package io.github.isaaccardoso.secretsrotationtracker.secret;

public record ApiErrorResponse(
    int status,
    String error,
    String message,
    String path
) {}
