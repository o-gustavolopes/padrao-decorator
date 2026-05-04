package com.designpatterns.decorator;

abstract class CafeDecorator implements ICafe {
    ICafe iCafe;

    public CafeDecorator(ICafe iCafe) {
        this.iCafe = iCafe;
    }

    @Override
    public abstract String getDescricao();

    @Override
    public abstract double getPreco();
}
