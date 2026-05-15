package org.example.shape3d;

public class Sphere extends Figure{
    private double radius;
    private double Pi = 3.14159;

    public Sphere(double radius) {
        this.radius = radius;
    }
    @Override
    double calculateVolume() {
        return (4.0 / 3.0) * Pi * radius * radius * radius;
    }
    @Override
    double calculateSurfaceArea() {
        return 4 * Pi * radius * radius;
    }
}
