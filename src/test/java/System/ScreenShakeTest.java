package System;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScreenShakeTest {
    @Test
    void shakeFadesWithinItsStrengthAndStopsAfterItsDuration() {
        ScreenShake shake = new ScreenShake();
        assertEquals(0, shake.getX(), 1e-9);
        assertEquals(0, shake.getY(), 1e-9);

        shake.trigger(1, 10);
        shake.update(0.1);
        assertTrue(Math.abs(shake.getX()) <= 9);
        assertTrue(Math.abs(shake.getY()) <= 9);

        shake.update(1.5);
        assertEquals(0, shake.getX(), 1e-9);
        assertEquals(0, shake.getY(), 1e-9);
    }

    @Test
    void retriggerRestartsTheWaveAndUsesTheNewStrength() {
        ScreenShake shake = new ScreenShake();
        shake.trigger(1, 10);
        shake.update(0.1);
        assertNotEquals(0, shake.getX());

        shake.trigger(2, 4);
        assertEquals(0, shake.getX(), 1e-9);
        assertEquals(Math.sin(1) * 4, shake.getY(), 1e-9);
    }
}
