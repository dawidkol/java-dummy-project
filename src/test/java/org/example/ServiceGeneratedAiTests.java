package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;

import static org.mockito.Mockito.mock;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class ServiceGeneratedAiTests {

    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    @Test
    void givenEvenNumber_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = 4;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenOddNumber_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = 5;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
    }

    @Test
    void givenZero_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = 0;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenPositiveAZeroBPositiveC_whenHighComplexityMethod_thenExecutesWithoutException() {
        // GIVEN
        int a = 0;
        int b = 1;
        int c = 1;

        // WHEN & THEN
        assertDoesNotThrow(() -> service.highComplexityMethod(a, b, c));
    }

    @Test
    void givenNegativeAZeroBPositiveC_whenHighComplexityMethod_thenExecutesWithoutException() {
        // GIVEN
        int a = -1;
        int b = 1;
        int c = 1;

        // WHEN & THEN
        assertDoesNotThrow(() -> service.highComplexityMethod(a, b, c));
    }

    @Test
    void givenPositiveANegativeBZeroC_whenHighComplexityMethod_thenExecutesWithoutException() {
        // GIVEN
        int a = 1;
        int b = -1;
        int c = 0;

        // WHEN & THEN
        assertDoesNotThrow(() -> service.highComplexityMethod(a, b, c));
    }

    @Test
    void givenLargeNumbers_whenHighComplexityMethod_thenExecutesWithoutException() {
        // GIVEN
        int a = Integer.MAX_VALUE;
        int b = Integer.MIN_VALUE;
        int c = Integer.MAX_VALUE;

        // WHEN & THEN
        assertDoesNotThrow(() -> service.highComplexityMethod(a, b, c));
    }

    @Test
    void givenNegativeNumbers_whenHighComplexityMethod_thenExecutesWithoutException() {
        // GIVEN
        int a = -100;
        int b = -200;
        int c = -300;

        // WHEN & THEN
        assertDoesNotThrow(() -> service.highComplexityMethod(a, b, c));
    }
}
