package dev.joao.api.handler;

// Usada quando tentam cadastrar algo com nome que já existe (Unique Constraint)
public class EntidadeJaExistenteException extends BusinessException {
    public EntidadeJaExistenteException(String mensagem) {
        super(mensagem);
    }
}