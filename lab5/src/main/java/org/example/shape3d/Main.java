package org.example.shape3d;

public class Main {
    static void main() {
        Figure sphere = new Sphere(53);
        Figure cube = new Cube(42);
        sphere.calculateVolume();
        sphere.calculateSurfaceArea();
        System.out.println("Spehre's volume: "+sphere.calculateVolume());
        System.out.println("Sphere's surface area: "+sphere.calculateSurfaceArea());
        cube.calculateVolume();
        cube.calculateSurfaceArea();
        System.out.println("Cube's volume: "+cube.calculateVolume());
        System.out.println("Cube's surface area: "+cube.calculateSurfaceArea());
    }
}
