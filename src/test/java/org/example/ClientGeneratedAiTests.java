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

class ClientGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = mock(Service.class);
    }

    @Test
    void testGreeting_WithValidName_ReturnsUppercaseGreetingIfEvenLength() {
        // Given
        String name = "John";
        when(service.isEven(name.length())).thenReturn(true);

        // When
        Client client = new Client(service);
        String result = client.greeting(name);

        // Then
        assertEquals("HELLO, JOHN", result);
    }

    @Test
    void testGreeting_WithValidName_ReturnsOriginalGreetingIfOddLength() {
        // Given
        String name = "Alice";
        when(service.isEven(name.length())).thenReturn(false);

        // When
        Client client = new Client(service);
        String result = client.greeting(name);

        // Then
        assertEquals("Hello, Alice", result);
    }

    @Test
    void testGreeting_WithNullName_ThrowsIllegalArgumentException() {
        // Given
        String name = null;

        // When
        Client client = new Client(service);

        // Then
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));
    }

    @Test
    void testGreeting_WithEmptyName_ThrowsIllegalArgumentException() {
        // Given
        String name = "";

        // When
        Client client = new Client(service);

        // Then
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));
    }
}
