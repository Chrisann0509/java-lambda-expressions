package com.java.lambda.optional;

import javax.swing.text.html.Option;
import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        String email = "chris@gmail.com";
//        String email = null;
        //1. of(), empty(), ofNullable()
        Optional<Object> emptyoptional = Optional.empty();
        System.out.println(emptyoptional);

        //Optional<String> emailOptional = Optional.of(email);
        //System.out.println(emailOptional);

        Optional<String> stringOptional = Optional.ofNullable(email);
        // System.out.println(stringOptional.get());

        //2. get(), isPresent()
        if (stringOptional.isPresent()) {
            System.out.println(stringOptional.get());
        } else {
            System.out.println("no value");
        }

        //3. orElse(), orElseGet(), orElseThrow()
        String defaultOptional = stringOptional.orElse("default@gmail.com");
        System.out.println(defaultOptional);

        String defaultOptional2 = stringOptional.orElseGet(() -> "default@gmail.com");
        System.out.println(defaultOptional2);

//        String defaultOptionalObject = stringOptional.orElseThrow(() -> new IllegalArgumentException("Email is null"));
//        System.out.println(defaultOptionalObject);

        //4. ifPresent(), filter()
        Optional<String> gender = Optional.of("Male");
        Optional<String> emptyOptional = Optional.empty();

        gender.ifPresent((s) -> System.out.println("value is present"));
        emptyOptional.ifPresent((s) -> System.out.println("no value is present"));


        String result = "abc";
        if (result != null && result.contains("abc")) {
            System.out.println(result);
        }

        Optional<String> optionalStr = Optional.of(result);
        optionalStr.filter(res -> res.contains("abc"))
                .ifPresent(res -> System.out.println(res));

        //5. map method is Optional provides a way to transform value in Optional from one type to another
        optionalStr.filter(res -> res.contains("abc"))
                .map(String::trim)
                .ifPresent(res -> System.out.println(res));
    }
}
