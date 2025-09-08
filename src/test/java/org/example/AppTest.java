package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */

    @Test
    public void fizz_buzz_lower_than_zero(){
        int num = 0;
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
        String expected = "1";

        // assert
        String actual = FizzBuzz.interate(num);
        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_3(){
        // arrange
        int num = 3;
        String expected = "1 2 Fizz";

        //act
        String actual = FizzBuzz.interate(num);


        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_5(){
        // arrange
        int num = 5;
        String expected = "1 2 Fizz 4 Buzz";

        //act
        String actual = FizzBuzz.interate(num);

        // assert

        assertEquals(expected, actual);
    }
    @Test
    public void fizz_buzz_15(){
        // arrange
        int num = 15;
        String expected = "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz";

        //act
        String actual = FizzBuzz.interate(num);

        // assert

        assertEquals(expected, actual);
    }
}
