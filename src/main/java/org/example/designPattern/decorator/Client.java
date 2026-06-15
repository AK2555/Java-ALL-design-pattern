package org.example.designPattern.decorator;

public class Client {
    public static void main(String[] args) {
        BasePizza obj=new Mushroom(new ExtraCheese(new Mushroom(new VegDelight())));
        System.out.println(obj.cost());
    }
}
