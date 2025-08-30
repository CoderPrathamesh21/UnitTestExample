package com.junittest.Services;

public class CalculatorService {

    public static int addTwoNumbers(int a, int b) {
        return a+b;
    }

    public static int ProductTwoNumbers(int a, int b) {
        return a*b;
    }

    public static int divideTwoNumbers(int a, int b) {
        return a/b;
    }

    public static int sumAnyNumbers(int ...nums) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        return sum;
    }
}
