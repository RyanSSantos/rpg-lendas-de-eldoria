package br.com.eldoria.patterns.observer;

public record EventoBatalha(TipoEventoBatalha tipo, String mensagem, int valor) {
    public EventoBatalha {
        if (tipo == null) {
            throw new IllegalArgumentException("O tipo do evento é obrigatório.");
        }
        if (mensagem == null || mensagem.isBlank()) {
            throw new IllegalArgumentException("A mensagem do evento não pode ser vazia.");
        }
        if (valor < 0) {
            throw new IllegalArgumentException("O valor do evento não pode ser negativo.");
        }
    }
}
