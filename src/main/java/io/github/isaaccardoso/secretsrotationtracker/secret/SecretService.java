package io.github.isaaccardoso.secretsrotationtracker.secret;

import org.springframework.stereotype.Service;

import java.util.List;
/**
 * 
 * SecretService is a service class that provides methods for managing secrets in the application. 
 * It interacts with the SecretRepository to perform CRUD operations on secrets.
 */
@Service
public class SecretService {
    private final SecretRepository secretRepository;

    public SecretService(SecretRepository secretRepository) {
        this.secretRepository = secretRepository;
    }

    public Secret registerSecret(Secret secret) {
        return secretRepository.save(secret);
    }
    
    public List<Secret> getAllSecrets() {
        return secretRepository.findAll();
    }

    public Secret getSecretById(Long id) {
    return secretRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Secret not found with id: " + id));
    }

    public Secret updateSecret(Long id, Secret secret) {
        Secret existingSecret = secretRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Secret not found with id: " + id));
        
        existingSecret.setName(secret.getName());
        existingSecret.setOwner(secret.getOwner());
        existingSecret.setVault(secret.getVault());
        existingSecret.setApplication(secret.getApplication());
        existingSecret.setRotationDueDate(secret.getRotationDueDate());
        return secretRepository.save(existingSecret);
    }

    public void deleteSecret(Long id) {
        Secret existingSecret = secretRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Secret not found with id: " + id));

        secretRepository.delete(existingSecret);
    }
}
