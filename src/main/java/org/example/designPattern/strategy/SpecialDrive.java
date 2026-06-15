package org.example.designPattern.strategy;

public class SpecialDrive implements DriveStrategy{
    @Override
    public void drive() {
        System.out.println("Special Drive Strategy");
    }
}
