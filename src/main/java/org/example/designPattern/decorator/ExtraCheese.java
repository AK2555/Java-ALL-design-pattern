package org.example.designPattern.decorator;

public class ExtraCheese extends ToppingDecorator{

    public ExtraCheese(BasePizza basePizza){
        super(basePizza);
    }

    @Override
    int cost() {
        return basePizza.cost()+10;
    }
}
