package org.example.designPattern.factory;

public class Main {
    public static void main(String[] args) {
        Client client=new Client("RECTANGLE");
        Shape shape=client.getShape();
        shape.draw();
    }
}
