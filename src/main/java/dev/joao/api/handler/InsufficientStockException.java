package dev.joao.api.handler;

public class InsufficientStockException extends BusinessException {
    public InsufficientStockException(String produtoNome, Integer solicitado, Integer disponivel) {
        super(String.format("Estoque insuficiente para o produto '%s'. Solicitado: %d, Disponível: %d",
                produtoNome, solicitado, disponivel));
    }
}