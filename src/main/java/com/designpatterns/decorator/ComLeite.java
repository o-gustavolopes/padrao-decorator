package com.designpatterns.decorator;

public class ComLeite extends CafeDecorator {
    public ComLeite(ICafe iCafe) {
        super(iCafe);
    }

    @Override
    public String getDescricao() {
        return iCafe.getDescricao() + ", com leite";
    }

    @Override
    public double getPreco() {
        return iCafe.getPreco() + 2.0;
    }
}
