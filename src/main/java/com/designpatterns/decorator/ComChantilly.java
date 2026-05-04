package com.designpatterns.decorator;

public class ComChantilly extends CafeDecorator {
    public ComChantilly(ICafe iCafe) {
        super(iCafe);
    }

    @Override
    public String getDescricao() {
        return iCafe.getDescricao() + ", com chantilly";
    }

    @Override
    public double getPreco() {
        return iCafe.getPreco() + 2.5;
    }
}
