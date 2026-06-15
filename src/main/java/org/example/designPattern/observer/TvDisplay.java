package org.example.designPattern.observer;

public class TvDisplay implements Observer{

    private String weather;

    @Override
    public void update(String weather) {
        this.weather=weather;
        display();
    }

    public void display(){
        System.out.println("Current Weather on TV Display: "+weather);
    }
}
