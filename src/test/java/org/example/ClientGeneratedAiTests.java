package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

public class ClientGeneratedAiTests {

    private Service service;

    @BeforeEach
    public void setup() {
        service = Mockito.mock(Service.class);
    }

    @Test
    public void testGreeting_NameIsEven_ReturnsUppercaseGreeting() {
        // GIVEN
        String name = "test";
        Mockito.when(service.isEven(name.length())).thenReturn(true);

        // WHEN
        Client client = new Client(service);
        String greeting = client.greeting(name);

        // THEN
        assertEquals("HELLO, TEST".toUpperCase(), greeting);
    }

    @Test
    public void testGreeting_NameIsOdd_ReturnsNormalGreeting() {
        // GIVEN
        String name = "test";
        Mockito.when(service.isEven(name.length())).thenReturn(false);

        // WHEN
        Client client = new Client(service);
        String greeting = client.greeting(name);

        // THEN
        assertEquals("Hello, test", greeting);
    }

    @Test
    public void testGreeting_NameIsNull_ThrowsIllegalArgumentException() {
        // GIVEN

        // WHEN
        Client client = new Client(service);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> client.greeting(null));

        // THEN
        assertEquals("'name' must not be null or empty", exception.getMessage());
    }

    @Test
    public void testGreeting_NameIsEmpty_ThrowsIllegalArgumentException() {
        // GIVEN

        // WHEN
        Client client = new Client(service);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> client.greeting(""));

        // THEN
        assertEquals("'name' must not be null or empty", exception.getMessage());
    }

    @Test
    public void testGreeting_ServiceIsEven() {
        // GIVEN
        String name = "test";
        Service serviceMock = Mockito.mock(Service.class);
        Mockito.when(serviceMock.isEven(name.length())).thenReturn(true);

        Client client = new Client(serviceMock);
        String greeting = client.greeting(name);

        // THEN
        assertEquals("HELLO, TEST".toUpperCase(), greeting);
    }

    @Test
    public void testGreeting_ServiceIsOdd() {
        // GIVEN
        String name = "test";
        Service serviceMock = Mockito.mock(Service.class);
        Mockito.when(serviceMock.isEven(name.length())).thenReturn(false);

        Client client = new Client(serviceMock);
        String greeting = client.greeting(name);

        // THEN
        assertEquals("Hello, test", greeting);
    }
}
