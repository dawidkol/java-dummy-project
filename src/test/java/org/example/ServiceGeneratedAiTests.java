package org.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.mock;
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
        assertEquals(true, service.isEven(a));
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
        assertEquals(false, service.isEven(a));
    }

    @Test
    void givenPositiveA_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = 2;
        int b = 0;
        int c = 3;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, service.isEven(a));
    }

    @Test
    void givenLargeEvenNumber_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = Integer.MAX_VALUE - 1;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenLargeOddNumber_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = Integer.MAX_VALUE;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
    }

    @Test
    void givenNullService_whenIsEven_thenThrowsNullPointerException() {
        // GIVEN
        Service nullService = null;

        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> nullService.isEven(2));
    }

    @Test
    void givenNullService_whenHighComplexityMethod_thenThrowsNullPointerException() {
        // GIVEN
        Service nullService = null;

        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> nullService.highComplexityMethod(1, 2, 3));
    }

    @Test
    void givenNegativeLargeOddNumber_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = Integer.MIN_VALUE + 1;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
    }

    @Test
    void givenNegativeLargeEvenNumber_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = Integer.MIN_VALUE;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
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
        assertEquals(true, service.isEven(a));
    }

    @Test
    void givenMixedSigns_whenHighComplexityMethod_thenOutputsExpected() {
        // GIVEN
        int a = -5;
        int b = 10;
        int c = -3;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(false, service.isEven(a));
    }
}
