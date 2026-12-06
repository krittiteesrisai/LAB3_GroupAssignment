package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {

    @Test
    void convert1ReturnsOne() {
        assertEquals("1", FizzBuzz.convert(1));
    }
}