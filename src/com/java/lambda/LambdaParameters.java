package com.java.lambda;

interface Addable {
    int additional(int a, int b);
}

class AddableImpl implements Addable {

    @Override
    public int additional(int a, int b) {
        return (a + b);
    }
}

public class LambdaParameters {
    public static void main(String[] args) {
//        Addable additional = (a, b) -> (a + b);
//        int result = additional.additional(10, 20);
//        System.out.println(result);

        Addable additional = (a, b) -> {
            int c = a + b;
            return c;
        };
    }
}
