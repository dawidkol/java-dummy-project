package org.example;

import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;

import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.mockito.Mockito;

@ExtendWith(MockitoExtension.class)
public class ClientGeneratedAiTests {

    private Service serviceMock;
    private Client client;

    @BeforeEach
    void setUp() {
        serviceMock = Mockito.mock(Service.class);
        client = new Client(serviceMock);
    }

    @Test
    void givenValidNameWithEvenLength_whenGreeting_thenReturnsUppercaseGreeting() {
        // GIVEN
        String name = "John";
        Mockito.when(serviceMock.isEven(name.length())).thenReturn(true);

        // WHEN
        String result = client.greeting(name);

        // THEN
        assertThat(result).isEqualTo("HELLO, JOHN");
        Mockito.verify(serviceMock).isEven(name.length());
    }

    @Test
    void givenValidNameWithOddLength_whenGreeting_thenReturnsNormalGreeting() {
        // GIVEN
        String name = "Bob";
        Mockito.when(serviceMock.isEven(name.length())).thenReturn(false);

        // WHEN
        String result = client.greeting(name);

        // THEN
        assertThat(result).isEqualTo("Hello, Bob");
        Mockito.verify(serviceMock).isEven(name.length());
    }

    @Test
    void givenNullName_whenGreeting_thenThrowsIllegalArgumentException() {
        // GIVEN
        String name = null;

        // WHEN / THEN
        assertThatThrownBy(() -> client.greeting(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'name' must not be null or empty");
        Mockito.verifyNoInteractions(serviceMock);
    }

    @Test
    void givenBlankName_whenGreeting_thenThrowsIllegalArgumentException() {
        // GIVEN
        String name = "   ";

        // WHEN / THEN
        assertThatThrownBy(() -> client.greeting(name))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("'name' must not be null or empty");
        Mockito.verifyNoInteractions(serviceMock);
    }
}
