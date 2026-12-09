package System;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CollisionSystemTest {
    @ParameterizedTest(name = "{0}")
    @CsvSource({
            "touching, 3, 4, 2, 3, true",
            "just outside, 3, 4, 2, 2.9, false",
            "coincident, 0, 0, 1, 1, true",
            "coincident zero radii, 0, 0, 0, 0, true"
    })
    void comparesTheDistanceToTheCombinedRadii(String scenario, double x, double y,
                                               double firstRadius, double secondRadius, boolean expected) {
        assertEquals(expected, CollisionSystem.checkCollisionCircle(0, 0, firstRadius, x, y, secondRadius));
        assertEquals(expected, CollisionSystem.checkCollisionCircle(x, y, secondRadius, 0, 0, firstRadius));
    }
}
