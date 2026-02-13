package com.company;

public class Rectangle {
    private int width, height;
    private String color;

    //2 constructors
    public Rectangle(){

        width=0;
        height=0;
        color="purple";
    }

    public Rectangle(int a ,int b) {

        this();
        setWidth(a);
        setHeight(b);
    }

    //print
    public void print(){

        System.out.println(width);
        System.out.println(height);
        System.out.println(color);
    }

    //getter & setter

    public void setWidth(int w){

        if(w <= 0)
            width=0;
        else
            width=w;
    }

    public void setHeight(int h){

        if(h <= 0)
            height=0;
        else
            height=h;
    }

    public void setColor(String c) {

        color = c;
    }

    public String getColor() {

        return color;
    }

    public int getWidth(){

        return width;
    }

    public int getHeight(){

        return height;
    }

    //2 additional functions;
    public int pre(){

        return (width+height)*2;
    }

    public int area(){

        return width*height;
    }

    public void changecolor(String a) {

        setColor(a);
    }

}