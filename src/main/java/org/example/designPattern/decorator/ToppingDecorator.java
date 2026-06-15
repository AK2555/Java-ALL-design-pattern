package org.example.designPattern.decorator;

public abstract class ToppingDecorator extends BasePizza{
    protected BasePizza basePizza;
    protected ToppingDecorator(BasePizza basePizza){
        this.basePizza=basePizza;
    }
}
