package org.example.shape;

public class Triangle implements Shape{
    private double h;
    private double b;
    public Triangle(double h, double b){
        this.h=h;
        this.b=b;
    }
    @Override
    public double getArea(){
        return (h*b)/2;
    }
}
