package com.designpatterns.decorator;

public class CafeSimples implements ICafe {
    @Override
    public String getDescricao() {
        return "Café simples";
    }

    @Override
    public double getPreco() {
        return 5.0;
    }
}
