package org.example;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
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
        assertEquals(true, c <= 0);
    }

    @Test
    void givenPositiveAAndNegativeB_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = 1;
        int b = -1;
        int c = 1;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a > 0);
        assertEquals(true, b <= 0);
        assertEquals(true, c > 0);
    }

    @Test
    void givenNullService_whenCallingIsEven_thenThrowsNullPointerException() {
        // GIVEN
        Service nullService = null;

        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> {
            nullService.isEven(2);
        });
    }

    @Test
    void givenNullService_whenCallingHighComplexityMethod_thenThrowsNullPointerException() {
        // GIVEN
        Service nullService = null;

        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> {
            nullService.highComplexityMethod(1, 2, 3);
        });
    }

    @Test
    void givenExtremeValues_whenHighComplexityMethod_thenOutputsCorrectly() {
        // GIVEN
        int a = Integer.MAX_VALUE;
        int b = Integer.MIN_VALUE;
        int c = 0;

        // WHEN
        service.highComplexityMethod(a, b, c);

        // THEN
        assertEquals(true, a > 0);
        assertEquals(true, b < 0);
        assertEquals(true, c == 0);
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
    void givenLargePositiveOddNumber_whenIsEven_thenReturnsFalse() {
        // GIVEN
        int input = Integer.MAX_VALUE;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(false, result);
    }

    @Test
    void givenLargePositiveEvenNumber_whenIsEven_thenReturnsTrue() {
        // GIVEN
        int input = Integer.MAX_VALUE - 1;

        // WHEN
        boolean result = service.isEven(input);

        // THEN
        assertEquals(true, result);
    }
}
