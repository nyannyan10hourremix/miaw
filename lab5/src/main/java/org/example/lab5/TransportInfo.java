package org.example.lab5;

public class TransportInfo {
    static void main() {
        Transport car = new Car();
        car.move();
        car.uses();
        Transport boat = new Boat();
        boat.move();
        boat.uses();
        Transport plane = new Plane();
        plane.move();
        plane.uses();
    }
}
