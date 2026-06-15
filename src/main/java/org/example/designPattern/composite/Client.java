package org.example.designPattern.composite;

public class Client {
    public static void main(String[] args) {
        Directory d1=new Directory("c");
        Directory d2=new Directory("c1");
        Directory d3=new Directory("c2");
        FileSystem f1=new File("f1");
        FileSystem f2=new File("f2");
        FileSystem f3=new File("f3");
        FileSystem f4=new File("f4");
        d1.addFile(d2);
        d2.addFile(d3);
        d3.addFile(f1);
        d2.addFile(f2);
        d3.addFile(f3);
        d3.addFile(f4);
        d1.ls();
    }
}
