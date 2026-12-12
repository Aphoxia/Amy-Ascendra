package Utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class UtilityTest {
    @ParameterizedTest
    @CsvSource({"3,4,0.2", "-3,-4,0.2", "1,1,0.7071067811865475", "0,0,1"})
    void normalizationReturnsTheInverseLength(int x, int y, double expected) {
        assertEquals(expected, Utility.Normalize(x, y), 1e-9);
    }

    @Test
    void distanceAndScreenCoordinatesUseTheExpectedAxes() {
        assertEquals(5, Utility.Distance(3, 4), 1e-9);
        assertEquals(0, Utility.Distance(0, 0), 1e-9);
        assertEquals(640, Utility.shiftCordX(0), 1e-9);
        assertEquals(360, Utility.shiftCordY(0), 1e-9);
        assertEquals(260, Utility.shiftCordY(100), 1e-9);
    }

    @ParameterizedTest
    @CsvSource({"-1,0,0", "0,0,0", "0.5,0.5,0.875", "1,1,1", "5,1,1"})
    void easingClampsProgress(double input, double smooth, double cubic) {
        assertEquals(smooth, Utility.smoothStep(input), 1e-9);
        assertEquals(cubic, Utility.easeOutCubic(input), 1e-9);
    }

    @Test
    void randomIntIncludesBothBoundsAndRejectsAnInvertedRange() {
        assertEquals(5, Utility.RandomInt(5, 5));
        assertThrows(IllegalArgumentException.class, () -> Utility.RandomInt(3, 1));
        boolean sawUpperBound = false;
        for (int draw = 0; draw < 100; draw++) {
            int value = Utility.RandomInt(1, 3);
            assertTrue(value >= 1 && value <= 3);
            sawUpperBound |= value == 3;
        }
        assertTrue(sawUpperBound, "RandomInt must include the upper bound");
    }

    @Test
    void randomDoubleUsesAHalfOpenRangeAndAcceptsEqualBounds() {
        assertEquals(2, Utility.RandomDouble(2, 2), 1e-9);
        for (int draw = 0; draw < 100; draw++) {
            double value = Utility.RandomDouble(-2, 3);
            assertTrue(value >= -2 && value < 3);
        }
    }
}
