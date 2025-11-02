package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    void givenZeroA_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = 0;
        int b = 1;
        int c = 1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(0, a);
        assertEquals(1, b);
        assertEquals(1, c);
    }

    @Test
    void givenNegativeA_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = -1;
        int b = -1;
        int c = -1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(-1, a);
        assertEquals(-1, b);
        assertEquals(-1, c);
    }

    @Test
    void givenPositiveA_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = 2;
        int b = 0;
        int c = 5;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(2, a);
        assertEquals(0, b);
        assertEquals(5, c);
    }

    @Test
    void givenNegativeOddNumber_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = -3;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
    }

    @Test
    void givenNegativeEvenNumber_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = -4;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenNullService_whenIsEvenCalled_thenThrowsNullPointerException() {
        // GIVEN
        Service nullService = null;

        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> nullService.isEven(2));
    }

    @Test
    void givenNullService_whenHighComplexityMethodCalled_thenThrowsNullPointerException() {
        // GIVEN
        Service nullService = null;

        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> nullService.highComplexityMethod(1, 2, 3));
    }

    @Test
    void givenZeroValues_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = 0;
        int b = 0;
        int c = 0;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(0, a);
        assertEquals(0, b);
        assertEquals(0, c);
    }

    @Test
    void givenMixedValues_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = -5;
        int b = 10;
        int c = -15;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(-5, a);
        assertEquals(10, b);
        assertEquals(-15, c);
    }

    @Test
    void givenLargePositiveValues_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = Integer.MAX_VALUE - 1;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenLargePositiveValues_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = Integer.MAX_VALUE;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
    }
}
