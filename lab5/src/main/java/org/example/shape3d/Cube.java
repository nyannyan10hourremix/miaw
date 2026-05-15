package org.example.shape3d;

public class Cube extends Figure{
    private double side;

    public Cube(double side) {
        this.side = side;
    }
    @Override
    double calculateVolume() {
        return side * side * side;
    }
    @Override
    double calculateSurfaceArea() {
        return 6 * side * side;
    }
}