package dev.joao.api.handler;

public class NoRecordsFoundException extends BusinessException {
    public NoRecordsFoundException(String recurso) {
        super(String.format("Nenhum registro de %s encontrado no sistema.", recurso));
    }
}