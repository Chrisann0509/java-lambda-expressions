package com.java.lambda;

interface Shape {
    void draw();

    default void m1() {
        System.out.println("m1 default method");
    }
}

public class LambdaExample {
    public static void main(String[] args) {
        Shape rectangle = () -> System.out.println("Rectangle class: draw() method");
        //rectangle.draw();
        Shape square = () -> System.out.println("Square class: draw() method");
        //square.draw();
        Shape circle = () -> System.out.println("Circle class: draw() method");
        //circle.draw();

        print(square);
        print(rectangle);
        print(circle);

        //behavior
        print(() -> System.out.println("Rectangle class: draw() method") );

    }

    private static void print(Shape shape) {
        shape.draw();
    }
}
