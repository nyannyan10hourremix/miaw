package org.example.rectangle;

import java.util.Scanner;

public class MainRec {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Rectangle obj = new Rectangle();
        System.out.println("Width and height right now are: "+obj.getHeight()+" "+obj.getWidth());
        System.out.print("Enter width: ");
        int width = sc.nextInt();
        obj.setWidth(width);
        System.out.println("Width equal to: "+obj.getWidth());
        System.out.print("Enter height: ");
        int height = sc.nextInt();
        obj.setHeight(height);
        System.out.println("Height equal to: "+obj.getHeight());
        obj.findArea();
    }
}
