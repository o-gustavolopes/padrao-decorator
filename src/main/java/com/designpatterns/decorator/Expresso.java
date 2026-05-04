package com.designpatterns.decorator;

public class Expresso implements ICafe {
    @Override
    public String getDescricao() {
        return "Expresso";
    }

    @Override
    public double getPreco() {
        return 7.0;
    }
}
