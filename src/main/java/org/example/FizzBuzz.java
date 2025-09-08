package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FizzBuzz {
    public static List<String> interate(int num) {
        List<String> result = new ArrayList<String>();
        result.add("1");
        if (num<=0){
            throw new IllegalArgumentException("num should be greater than zero");
//            return null;
        } else {
            for (int i=2;i<=num;i++){
               result.add(calculate(i));
                    }
            return result;
        }

    }
    public static String calculate(int num){
        if  (num % 15==0) {
            return "FizzBuzz";
        } else if  (num % 3==0) {
            return "Fizz";
        } else if  (num % 5==0) {
            return "Buzz";
        } else if (num>0){
            return String.valueOf(num);
        } else {
           return "";
        }

    }
}
