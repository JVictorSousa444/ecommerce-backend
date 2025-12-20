package dev.joao.api.handler;

public class EntityAlreadyExistsException extends BusinessException {
    public EntityAlreadyExistsException(String mensagem) {
        super(mensagem);
    }
}