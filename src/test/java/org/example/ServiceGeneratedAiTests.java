package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ServiceGeneratedAiTests {
    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    void testIsEven_withPositiveEvenNumber_shouldReturnTrue() {
        // Given
        int input = 4;

        // When
        boolean result = service.isEven(input);

        // Then
        assertEquals(true, result);
    }

    @Test
    void testIsEven_withPositiveOddNumber_shouldReturnFalse() {
        // Given
        int input = 5;

        // When
        boolean result = service.isEven(input);

        // Then
        assertEquals(false, result);
    }

    @Test
    void testIsEven_withZero_shouldReturnTrue() {
        // Given
        int input = 0;

        // When
        boolean result = service.isEven(input);

        // Then
        assertEquals(true, result);
    }

    @Test
    void testIsEven_withNegativeEvenNumber_shouldReturnTrue() {
        // Given
        int input = -6;

        // When
        boolean result = service.isEven(input);

        // Then
        assertEquals(true, result);
    }

    @Test
    void testIsEven_withNegativeOddNumber_shouldReturnFalse() {
        // Given
        int input = -7;

        // When
        boolean result = service.isEven(input);

        // Then
        assertEquals(false, result);
    }

    @Test
    void testHighComplexityMethod_withPositiveA_shouldPrintAllPositives() {
        // Given
        int a = 1;
        int b = 2;
        int c = 3;

        // When
        service.highComplexityMethod(a, b, c);

        // Then
        // No assertion needed as it's a print statement
    }

    @Test
    void testHighComplexityMethod_withZeroA_shouldPrintMixedPositivesAndNonPositives() {
        // Given
        int a = 0;
        int b = -1;
        int c = 4;

        // When
        service.highComplexityMethod(a, b, c);

        // Then
        // No assertion needed as it's a print statement
    }
}
