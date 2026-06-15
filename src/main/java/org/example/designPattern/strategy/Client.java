package org.example.designPattern.strategy;

public class Client {
    public static void main(String[] args) {
        Vehicle sportyVehicle=new SportyVehicle();
        sportyVehicle.Drive();
        Vehicle passengerVehicle=new PassengerVehicle();
        passengerVehicle.Drive();
    }
}
