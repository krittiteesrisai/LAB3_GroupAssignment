package com.example.demo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test ชุดเต็มของ FizzBuzz (รอบ 2)
 *
 * เมธอดที่ Dev ต้องสร้างใน FizzBuzz.java:
 *   public static String convert(int n)
 *   public static List<String> generate()   // คืนผลของเลข 1-100 รวม 100 ตัว
 *
 * @Tag บอกกลุ่มของ test / @DisplayName บอกผลที่คาดหวัง
 */
@DisplayName("FizzBuzz")
class FizzBuzzTest {

    @Tag("normal")
    @DisplayName("Normal number -> returns the number itself")
    @ParameterizedTest(name = "convert({0}) should be \"{0}\"")
    @ValueSource(ints = {1, 2, 4, 7, 98})
    void normalNumberReturnsItself(int n) {
        assertEquals(String.valueOf(n), FizzBuzz.convert(n));
    }

    @Tag("fizz")
    @DisplayName("Multiple of 3 -> Fizz")
    @ParameterizedTest(name = "convert({0}) should be \"Fizz\"")
    @ValueSource(ints = {3, 6, 9, 99})
    void multipleOf3ReturnsFizz(int n) {
        assertEquals("Fizz", FizzBuzz.convert(n));
    }

    @Tag("buzz")
    @DisplayName("Multiple of 5 -> Buzz")
    @ParameterizedTest(name = "convert({0}) should be \"Buzz\"")
    @ValueSource(ints = {5, 10, 20, 100})
    void multipleOf5ReturnsBuzz(int n) {
        assertEquals("Buzz", FizzBuzz.convert(n));
    }

    @Tag("fizzbuzz")
    @DisplayName("Multiple of 3 and 5 (15) -> FizzBuzz")
    @ParameterizedTest(name = "convert({0}) should be \"FizzBuzz\"")
    @ValueSource(ints = {15, 30, 45, 90})
    void multipleOf15ReturnsFizzBuzz(int n) {
        assertEquals("FizzBuzz", FizzBuzz.convert(n));
    }

    @Tag("range")
    @Test
    @DisplayName("generate() -> 100 items, first is \"1\", last is \"Buzz\"")
    void generateReturns1To100() {
        List<String> result = FizzBuzz.generate();
        assertEquals(100, result.size());
        assertEquals("1", result.get(0));
        assertEquals("Buzz", result.get(99));
    }
}
