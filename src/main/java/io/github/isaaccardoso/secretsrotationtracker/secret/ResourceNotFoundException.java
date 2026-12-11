package io.github.isaaccardoso.secretsrotationtracker.secret;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

}
