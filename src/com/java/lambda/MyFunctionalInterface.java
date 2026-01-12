package com.java.lambda;

@FunctionalInterface
public interface MyFunctionalInterface {
    void print(String msg);

    default void m1() {
        System.out.println("m1");
    }

    static void m2() {
        System.out.println("m2");
    }
}
