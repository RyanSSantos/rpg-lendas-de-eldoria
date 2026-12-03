package br.com.eldoria.model.item;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InventarioTest {
    @Test
    void consumoNaoPermiteQuantidadeNegativaEAdicaoReabastece() {
        Inventario inventario = new Inventario(1);

        assertTrue(inventario.consumirPocao());
        assertFalse(inventario.consumirPocao());
        assertEquals(0, inventario.getQuantidadePocoes());

        inventario.adicionarPocoes(2);
        assertEquals(2, inventario.getQuantidadePocoes());
        assertThrows(IllegalArgumentException.class, () -> inventario.adicionarPocoes(0));
        assertThrows(IllegalArgumentException.class, () -> new Inventario(-1));
    }

    @Test
    void pocaoExigeValorDeRecuperacaoPositivo() {
        assertEquals(40, new Pocao(40).getRecuperacaoVida());
        assertThrows(IllegalArgumentException.class, () -> new Pocao(0));
    }
}
