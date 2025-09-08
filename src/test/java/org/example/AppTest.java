package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */

    @Test
    public void fizz_buzz_lower_than_zero(){
        int num = -1;
        Exception ex = Assertions.assertThrows(IllegalArgumentException.class, () -> FizzBuzz.interate(num));
//        String expected = "";
//
//        String actual = FizzBuzz.calculate(num);
//        assertEquals(expected, actual);
        assertEquals(ex.getMessage(),"num should be greater than zero");
    }
    @Test
    public void fizz_buzz_nothing(){
        // arrange
        int num = 1;
        List<String> expected = Arrays.asList("1");
//        String expected = "1";

        // assert
        List<String> actual = FizzBuzz.interate(num);
        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_3(){
        // arrange
        int num = 3;
        List<String> expected = Arrays.asList("1","2","Fizz");
//        String expected = "1";

        // assert
        List<String> actual = FizzBuzz.interate(num);
//        boolean result = expected.equals(actual);
        assertArrayEquals(expected.toArray(),actual.toArray());
    }

    

    @Test
    public void fizz_buzz_5(){
        int num = 5;
        List<String> expected = Arrays.asList("1","2","Fizz","4","Buzz");
//        String expected = "1";

        // assert
        List<String> actual = FizzBuzz.interate(num);
        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_15(){
        // arrange
        int num = 15;
        List<String> expected = Arrays.asList("1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz");

        //act
        List<String> actual = FizzBuzz.interate(num);

        // assert

        assertEquals(expected, actual);
    }
}
