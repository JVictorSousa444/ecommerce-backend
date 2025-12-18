package dev.joao.api.handler;

// Usada quando um ID (Produto ou Categoria) não existe no banco
public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(String recurso, Long id) {
        super(String.format("%s com ID %d não encontrado(a).", recurso, id));
    }
}