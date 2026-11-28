
/*Allison Holt
Week 13: Assignment 11A
11/10/2026

In the class AreaCalculator, overload a method called calculateArea() as follows:
calculateArea(int side)
→ returns the area of a square
calculateArea(int length, int width)
→ returns the area of a rectangle
calculateArea(double radius)
→ returns the area of a circle (use 3.14 for π)
In the main method:
Create an object of AreaCalculator.
Call each version of calculateArea() with appropriate arguments.
Print each result with a label. */

public class AreaCalculator {
    public static void main(String[] Args){
        int side=5;
        int length = 8;
        int width=6;
        double radius= 7.5;
        AreaCalculator calc = new AreaCalculator();//creating the object calc
        System.out.println("The area of the rectangle is "+ calc.calculateArea(length, width) );//call methods through calc object using dot notation, so dont use static n methods below
        System.out.println("The area of the square is "+ calc.calculateArea(side) );
        System.out.println("The area of the circle is "+ calc.calculateArea(radius) );

    }
    public int calculateArea (int length, int width){
        int area=length*width;
        return area;
    }
    public int calculateArea (int side){
        int area= side*side;
        return area;
    }
    public double calculateArea (double radius){
        double pi=3.14;
        double area= radius*radius*pi;
        return area;
    }
    
}
