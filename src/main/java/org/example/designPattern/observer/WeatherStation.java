package org.example.designPattern.observer;

import java.util.ArrayList;
import java.util.List;


public class WeatherStation implements Observable {
    private String weather;
    private List<Observer> observers=new ArrayList<>();
    @Override
    public void addObserver(Observer observer){
        observers.add(observer);
    }
    @Override
    public void removeObserver(Observer observer){
        observers.remove(observer);
    }

    @Override
    public void notifyObserver() {
        for(Observer observer: observers){
            observer.update(weather);
        }
    }

    public void setWeather(String weather){
        this.weather=weather;
        notifyObserver();
    }
}
