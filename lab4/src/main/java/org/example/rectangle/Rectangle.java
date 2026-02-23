package org.example.rectangle;

public class Rectangle {
    private int width;
    private int height;

    public int getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }
    public int setWidth(int width){
        if(width>0){
            this.width=width;
        }
        return width;
    }
    public int setHeight(int height){
        if(height>0){
            this.height=height;
        }
        return height;
    }
    public void findArea(){
        int area = width*height;
        System.out.println(area);
    }
}
