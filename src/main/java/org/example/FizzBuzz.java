package org.example;

public class FizzBuzz {
    public static String interate(int num) {
        if (num<=0){
            throw new IllegalArgumentException("num should be greater than zero");
        } else {
            String result = "1";
            for (int i=2;i<=num;i++){
                result +=" ";
                result += calculate(i);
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
