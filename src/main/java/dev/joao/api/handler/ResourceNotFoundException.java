package dev.joao.api.handler;

public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(String recurso, Long id) {
        super(String.format("%s com ID %d não encontrado(a).", recurso, id));
    }
}