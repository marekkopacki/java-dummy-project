package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.BeforeAll;

import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    public void setup() {
        service = new Service();
    }

    @Test
    public void testIsEven_GivenPositiveNumber_ThenReturnsTrue() {
        // GIVEN: A positive number
        int input = 10;
        
        // WHEN: The isEven method is called with the given input
        boolean result = service.isEven(input);
        
        // THEN: The method returns true
        assertEquals(true, result);
    }

    @Test
    public void testIsEven_GivenNegativeNumber_ThenReturnsFalse() {
        // GIVEN: A negative number
        int input = -10;
        
        // WHEN: The isEven method is called with the given input
        boolean result = service.isEven(input);
        
        // THEN: The method returns false
        assertEquals(false, result);
    }

    @Test
    public void testHighComplexityMethod_GivenPositiveAAndBAndC_ThenPrintsAllPositive() {
        // GIVEN: Positive values for a, b, and c
        int a = 10;
        int b = 20;
        int c = 30;
        
        // WHEN: The highComplexityMethod is called with the given inputs
        service.highComplexityMethod(a, b, c);
        
        // THEN: All three numbers are printed as positive
        assertEquals("a is positive\nb is positive\nc is positive", System.out.toString());
    }

    @Test
    public void testHighComplexityMethod_GivenNegativeAAndPositiveBAndC_ThenPrintsABPositiveAndCCNonPositive() {
        // GIVEN: Negative value for a, and positive values for b and c
        int a = -10;
        int b = 20;
        int c = 30;
        
        // WHEN: The highComplexityMethod is called with the given inputs
        service.highComplexityMethod(a, b, c);
        
        // THEN: a and b are printed as positive, while c is printed as non-positive
        assertEquals("a is non-positive\nb is positive\nc is non-positive", System.out.toString());
    }

    @Test
    public void testHighComplexityMethod_GivenZeroAAndPositiveBAndC_ThenPrintsABNonPositiveAndCCPositive() {
        // GIVEN: Zero value for a, and positive values for b and c
        int a = 0;
        int b = 20;
        int c = 30;
        
        // WHEN: The highComplexityMethod is called with the given inputs
        service.highComplexityMethod(a, b, c);
        
        // THEN: a is printed as non-positive, while b and c are printed as positive
        assertEquals("a is positive\nb is positive\nc is positive", System.out.toString());
    }

    @Test
    public void testHighComplexityMethod_ThrowsNullPointerException_WhenNullInput() {
        // GIVEN: Null input
        int a = 10;
        Integer b = null; // Change type to Integer
        
        // WHEN: The highComplexityMethod is called with the given inputs
        NullPointerException exception = assertThrows(NullPointerException.class, () -> service.highComplexityMethod(a, b));
        
        // THEN: A NullPointerException is thrown
        assertEquals("Cannot invoke \"int b(int)\" because 'b' is null", exception.getMessage());
    }
}
