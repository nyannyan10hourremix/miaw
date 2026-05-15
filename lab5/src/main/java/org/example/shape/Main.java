package org.example.shape;

public class Main {
    static void main() {
        Shape rectangle = new Rectangle(4,5);
        rectangle.getArea();
        System.out.println("The area of rectangle is: "+rectangle.getArea());
        Shape triangle = new Triangle(2,7);
        triangle.getArea();
        System.out.println("The area of triangle is: "+triangle.getArea());
        Shape circle = new Circle(4);
        circle.getArea();
        System.out.println("The area of circle is: "+circle.getArea());
    }
}
