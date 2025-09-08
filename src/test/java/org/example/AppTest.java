package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */

    @Test
    public void fizz_buzz_nothing(){
        // arrange
        int num = 1;
        String expected = "";

        //act
        String actual = FizzBuzz.check(num);

        // assert

        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_3(){
        // arrange
        int num = 9;
        String expected = "Fizz";

        //act
        String actual = FizzBuzz.check(num);

        // assert

        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_5(){
        // arrange
        int num = 10;
        String expected = "Buzz";

        //act
        String actual = FizzBuzz.check(num);

        // assert

        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_15(){
        // arrange
        int num = 135;
        String expected = "FizzBuzz";

        //act
        String actual = FizzBuzz.check(num);

        // assert

        assertEquals(expected, actual);
    }
}
