package com.java.lambda.methodref;

import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;

@FunctionalInterface
interface Printable {
    void print(String msg);
}

public class MethodReferencesDemo {

    public void display(String msg) {
        msg = msg.toUpperCase();
        System.out.println(msg);
    }

    public static int addition( int a, int b){
        return (a + b);
    }

    public static void main(String[] args) {
        // 1. Method reference to a static method
        // lambda expression
        Function<Integer, Double> function = (input) -> Math.sqrt(input);
        System.out.println(function.apply(4));

        // method reference
        Function<Integer, Double> functionMethod = Math::sqrt;
        System.out.println(function.apply(25));

        // lambda expression
        BiFunction<Integer, Integer, Integer> biFunction = (a,b) -> (a+b);
        System.out.println(biFunction.apply(5,6));

        // method reference
        BiFunction<Integer, Integer, Integer> biFunctionMethod =MethodReferencesDemo::addition;
        System.out.println(biFunction.apply(5,9));

        // 2. Method reference to an instance method of an object
        MethodReferencesDemo methodReferencesDemo = new MethodReferencesDemo();

        //lambda expression
        Printable printable = (msg) -> methodReferencesDemo.display(msg);
        printable.print("Hello");

        //method reference
        Printable printable2 = methodReferencesDemo::display;
        printable2.print("Hello");

        // 3. Reference to the instance method of arbitrary object
        // Sometimes, we call a method of argument in the lambda expression.
        // In that case, we can use a method reference to call an instance
        // method of an arbitrary object of a specific type
        Function<String, String> stringFunction = (input) -> input.toLowerCase();
        System.out.println(stringFunction.apply("Good bye"));

        //method reference
        Function<String, String> stringFunctionMethod = String::toLowerCase;
        System.out.println(stringFunctionMethod.apply("Good bye"));

        String[] strArray = {"A", "E", "I", "O", "U", "a", "e", "i", "o", "u"};

        //using lambda
        Arrays.sort(strArray, (s1, s2) -> s1.compareToIgnoreCase(s2));

        //using method reference
        Arrays.sort(strArray, String::compareToIgnoreCase);

        // 4. reference to a constructor
        List<String> fruits = new ArrayList<>();
        fruits.add("banana");
        fruits.add("apple");
        fruits.add("mango");
        fruits.add("watermelon");

        Function<List<String>, Set<String>> setFunction = (fruitsList) -> new HashSet<>(fruitsList);
        System.out.println(setFunction.apply(fruits));

        // method reference
        Function<List<String>, Set<String>> setFunctionMethodRef = HashSet::new;
        System.out.println(setFunctionMethodRef.apply(fruits));

    }
}
