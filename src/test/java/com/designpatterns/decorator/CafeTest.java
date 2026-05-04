package com.designpatterns.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CafeTest {
    @Test
    void deveCriarCafeSimplesSemDecoradores() {
        ICafe cafe = new CafeSimples();
        assertEquals("Café simples", cafe.getDescricao());
        assertEquals(5.0, cafe.getPreco());
    }

    @Test
    void deveCriarExpressoComLeite() {
        ICafe cafe = new ComLeite(new Expresso());
        assertEquals("Expresso, com leite", cafe.getDescricao());
        assertEquals(9.0, cafe.getPreco());
    }

    @Test
    void deveCriarCafeSimplesComChocolate() {
        ICafe cafe = new ComChocolate(new CafeSimples());
        assertEquals("Café simples, com chocolate", cafe.getDescricao());
        assertEquals(8.0, cafe.getPreco());
    }

    @Test
    void deveCriarExpressoComChantilly() {
        ICafe cafe = new ComChantilly(new Expresso());
        assertEquals("Expresso, com chantilly", cafe.getDescricao());
        assertEquals(9.5, cafe.getPreco());
    }

    @Test
    void deveEmpilharDecoradoresLeiteEChocolate() {
        ICafe cafe = new ComChocolate(new ComLeite(new CafeSimples()));
        assertEquals("Café simples, com leite, com chocolate", cafe.getDescricao());
        assertEquals(10.0, cafe.getPreco());
    }

    @Test
    void deveEmpilharTodosOsDecoradoresEmExpresso() {
        ICafe cafe = new ComChantilly(new ComChocolate(new ComLeite(new Expresso())));
        assertEquals("Expresso, com leite, com chocolate, com chantilly", cafe.getDescricao());
        assertEquals(14.5, cafe.getPreco());
    }
}
