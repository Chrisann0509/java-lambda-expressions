package com.java.lambda.collectionstream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        //List collection is used to store data
        List<String> fruits = new ArrayList<>();

        //collection method
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("kiwi");
        fruits.add("blueberry");
        fruits.remove("apple");

        //Stream are using to perform operation like filtering, mapping, collection result
        List<String> res = fruits.stream()
                .filter(line -> !"banana".equals(line))
                .collect(Collectors.toList()); //collect the output and convert streams to a List

        res.forEach(System.out::println);

        //Point 3: Collection have to be iterated externally (Using for loop). Stream are internally iterated (using forEach method)
        System.out.println("Iterate using for loop with index");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println(fruits.get(i));
        }

        System.out.println("=== Iterate using Java 8 forEach and lambda ===");
        fruits.forEach(fruit -> {
            System.out.println(fruit);
        });

        //Internal iteration of Streams, No more for loop
        fruits.stream().forEach((e) -> System.out.println(e));

        //Point 4: Collections can be traversed multiple times. Streams are traversed only once
        List<Integer> numbers = Arrays.asList(4, 5, 6, 7, 8, 9); //collections are eagerly constructed
        Stream<Integer> numberGreaterThan5 = numbers.stream().filter(i->i>5); //streams are lazily constructed
        //Traversing numberGreaterThan5 stream first time
        numberGreaterThan5.forEach(System.out::println);
        //Second time traversal will throw error
        //Error: stream has already been operated upon or closed
        numberGreaterThan5.forEach(System.out::println);

    }
}
