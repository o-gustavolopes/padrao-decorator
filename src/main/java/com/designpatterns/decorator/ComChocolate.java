package com.designpatterns.decorator;

public class ComChocolate extends CafeDecorator {
    public ComChocolate(ICafe iCafe) {
        super(iCafe);
    }

    @Override
    public String getDescricao() {
        return iCafe.getDescricao() + ", com chocolate";
    }

    @Override
    public double getPreco() {
        return iCafe.getPreco() + 3.0;
    }
}
