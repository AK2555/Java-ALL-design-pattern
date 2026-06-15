package org.example.designPattern.observer;

public class Main {
    public static void main(String[] args) {
        WeatherStation observable=new WeatherStation();
        observable.addObserver(new PhoneDisplay());
        observable.addObserver(new TvDisplay());

        observable.setWeather("40C");
    }
}
