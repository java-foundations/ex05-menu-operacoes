package com.findmore.training;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class OperationMenuTest {
    @Test
    void shouldUseSwitch() throws Exception {
        String source = Files.readString(Path.of("src/main/java/com/findmore/training/OperationMenu.java"));

        assertTrue(source.contains("switch"), "Deve usar switch.");
    }

    @Test
    void shouldCalculateAllOperations() {
        assertEquals(5.0, OperationMenu.calculate(2, 3, 1), 0.001);
        assertEquals(-1.0, OperationMenu.calculate(2, 3, 2), 0.001);
        assertEquals(6.0, OperationMenu.calculate(2, 3, 3), 0.001);
        assertEquals(2.0, OperationMenu.calculate(6, 3, 4), 0.001);
    }

    @Test
    void shouldRejectInvalidOptionAndDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> OperationMenu.calculate(2, 3, 99));
        assertThrows(ArithmeticException.class, () -> OperationMenu.calculate(2, 0, 4));
    }
}
