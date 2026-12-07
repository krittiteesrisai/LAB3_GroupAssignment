package com.example.demo;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public static String convert(int number) {

        if (number % 3 == 0 && number % 5 == 0) {
            return "FizzBuzz";
        }

        if (number % 3 == 0) {
            return "Fizz";
        }

        if (number % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(number);
    }

    public static List<String> generate() {

        List<String> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            result.add(convert(i));
        }

        return result;
    }
}
