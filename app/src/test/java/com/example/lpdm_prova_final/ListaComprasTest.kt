package com.example.lpdm_prova_final

import org.junit.Assert.assertEquals
import org.junit.Test

class ListaComprasTest {

    @Test
    fun listaVazia() {
        val resultado = mensagemDoContador(0)
        assertEquals("Sua lista está vazia", resultado)
    }

    @Test
    fun umItem() {
        val resultado = mensagemDoContador(1)
        assertEquals("1 item na lista", resultado)
    }

    @Test
    fun variosItens() {
        val resultado = mensagemDoContador(3)
        assertEquals("3 itens na lista", resultado)
    }
}
