package io.github.isaaccardoso.secretsrotationtracker.secret;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.List;
/**
 * 
 * Rest Controller for registering and managing secret metadata.
 * Secret values are never stored or handled in this application.
 */

@RestController 
@RequestMapping ("/api/secrets")
public class SecretController {
    
    private final SecretService secretService;

    public SecretController(SecretService secretService) {
        this.secretService = secretService;
    }

    @PostMapping
    public Secret registerSecret(@RequestBody Secret secret) {
        return secretService.registerSecret(secret);
    }

    @GetMapping 
    public List<Secret> getAllSecrets() {
        return secretService.getAllSecrets();
    }

    @GetMapping ("/{id}")
    public Secret getSecretById(@PathVariable Long id) {
        return secretService.getSecretById(id);
    }

    @PutMapping ("/{id}")
    public Secret updateSecret(@PathVariable Long id, @RequestBody Secret secret) {
        return secretService.updateSecret(id, secret);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Map<String, String>> deleteSecret(@PathVariable Long id) {
        secretService.deleteSecret(id);

        return ResponseEntity.ok(
            Map.of("message", "Secret deleted successfully")
    );
    }
}
