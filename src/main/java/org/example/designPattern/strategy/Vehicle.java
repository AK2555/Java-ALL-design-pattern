package org.example.designPattern.strategy;

public abstract class Vehicle {
    protected DriveStrategy driveStrategy;
    public Vehicle(DriveStrategy driveStrategy){
        this.driveStrategy=driveStrategy;
    }
    public void Drive(){
        driveStrategy.drive();
    }
}
