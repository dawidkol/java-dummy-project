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
    void givenZero_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = 0;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenPositiveValues_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = 0;
        int b = 1;
        int c = 1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(0, a);
        assertEquals(true, b > 0);
        assertEquals(true, c > 0);
    }

    @Test
    void givenNegativeA_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = -1;
        int b = 1;
        int c = -1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a < 0);
        assertEquals(true, b > 0);
        assertEquals(true, c < 0);
    }

    @Test
    void givenNegativeBAndC_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = 1;
        int b = -1;
        int c = -1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a > 0);
        assertEquals(true, b < 0);
        assertEquals(true, c < 0);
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
    void givenNegativeEvenNumber_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = -4;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }

    @Test
    void givenNegativeOddNumber_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = -5;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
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
    void givenZeroAAndNegativeBPositiveC_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = 0;
        int b = -1;
        int c = 2;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(0, a);
        assertEquals(true, b < 0);
        assertEquals(true, c > 0);
    }

    @Test
    void givenPositiveAAndNegativeBPositiveC_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = 3;
        int b = -2;
        int c = 5;

        // WHEN
       // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a > 0);
        assertEquals(true, b < 0);
        assertEquals(true, c > 0);
    }

    @Test
    void givenPositiveAAndPositiveBNegativeC_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = 2;
        int b = 3;
        int c = -1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a > 0);
        assertEquals(true, b > 0);
        assertEquals(true, c < 0);
    }

    @Test
    void givenNegativeAAndNegativeBPositiveC_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = -2;
        int b = -3;
        int c = 4;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a < 0);
        assertEquals(true, b < 0);
        assertEquals(true, c > 0);
    }

    @Test
    void givenNegativeAAndNegativeBNegativeC_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = -2;
        int b = -3;
        int c = -4;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a < 0);
        assertEquals(true, b < 0);
        assertEquals(true, c < 0);
    }
}
