
package com.example.maven_github;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GradeCalculatorTest {

    @Test
    void testAddition() {
        assertEquals(25.0, GradeCalculator.add(20, 5), 0.0001);
    }

    @Test
    void testSubtraction() {
        assertEquals(15.0, GradeCalculator.subtract(20, 5), 0.0001);
    }

    @Test
    void testMultiplication() {
        assertEquals(100.0, GradeCalculator.multiply(20, 5), 0.0001);
    }

    @Test
    void testDivision() {
        assertEquals(4.0, GradeCalculator.divide(20, 5), 0.0001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
            () -> GradeCalculator.divide(20, 0));
    }
}
