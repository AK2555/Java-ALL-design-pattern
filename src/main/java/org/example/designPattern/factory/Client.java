package org.example.designPattern.factory;

import org.example.designPattern.strategy.Vehicle;

public class Client {
    private Shape shape;

    public Client(String type){
        if(type.equals("SQUARE")){
            this.shape=new Square();
        }else if(type.equals("RECTANGLE")){
            this.shape=new Rectangle();
        }else{
            System.out.println("Invalid Request");
        }
    }
    public void cleanup(){
        if(shape!=null){
            shape=null;
        }
    }

    public Shape getShape(){
        return shape;
    }
}
