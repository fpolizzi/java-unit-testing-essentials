package com.fpolizzi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Created by fpolizzi on 07.04.26
 */
class CalculatorTest {

    @Test
    void itShouldAddTwoNumbers() {

        // Given
        Calculator underTest = new Calculator();
        int number1 = 10;
        int number2 = 20;

        // When
        int result = underTest.add(number1, number2);

        // Then
        assertEquals(30, result);
    }

    @Test
    void canHandleWhenInputIsZero() {

        // Given
        Calculator underTest = new Calculator();

        // When
        int result = underTest.add(0);

        // Then
        assertEquals(0, result);
    }

    @Test
    void canAddNumbersFromAGivenArray() {

        // Given
        Calculator underTest = new Calculator();
        var numbers = new int[] {1, 2, 3};

        // When
        int result = underTest.add(numbers);

        // Then
        assertEquals(6, result);
    }
}