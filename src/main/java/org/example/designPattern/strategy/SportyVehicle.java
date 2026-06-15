package org.example.designPattern.strategy;

public class SportyVehicle extends Vehicle{
    public SportyVehicle(){
        super(new SpecialDrive());
    }
}
