package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import static org.assertj.core.api.Assertions.assertThat;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

class ClientGeneratedAiTests {

    @Mock
    private Service service;

    @InjectMocks
    private Client client;

    @BeforeEach
    void setup() {
        reset(service);
    }

    @Test
    void testGreeting_withValidName_returnsCorrectGreeting() {
        // GIVEN
        String name = "John Doe";
        when(service.isEven(name.length())).thenReturn(false);

        // WHEN
        String greeting = client.greeting(name);

        // THEN
        assertThat(greeting).isEqualTo("Hello, John Doe");
    }

    @Test
    void testGreeting_withEmptyName_throwsIllegalArgumentException() {
        // GIVEN
        String name = "";

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));
    }

    @Test
    void testGreeting_withNullName_throwsIllegalArgumentException() {
        // GIVEN
        String name = null;

        // WHEN & THEN
        assertThrows(IllegalArgumentException.class, () -> client.greeting(name));
    }
}
