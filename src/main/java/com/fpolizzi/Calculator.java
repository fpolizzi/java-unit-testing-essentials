package com.fpolizzi;

/**
 * Created by fpolizzi on 07.04.26
 */
public class Calculator {

    public int add(int ...numbers) {

        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
}
