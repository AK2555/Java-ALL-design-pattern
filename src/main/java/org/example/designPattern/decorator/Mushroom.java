package org.example.designPattern.decorator;

public class Mushroom extends ToppingDecorator{
    public Mushroom(BasePizza basePizza){
        super(basePizza);
    }

    @Override
    int cost() {
        return basePizza.cost()+30;
    }
}
