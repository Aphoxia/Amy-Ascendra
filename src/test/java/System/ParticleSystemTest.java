package System;

import org.junit.jupiter.api.Test;
import support.FxBase;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParticleSystemTest extends FxBase {
    @Test
    void recyclesAFlashWhenItExpiresAndReusesItWithAFreshLifetime() throws Exception {
        Field activeFlashes = ParticleSystem.class.getDeclaredField("active");
        activeFlashes.setAccessible(true);

        onFxThread(() -> {
            ParticleSystem particles = new ParticleSystem(1);
            List<?> active = (List<?>) assertDoesNotThrow(() -> activeFlashes.get(particles));
            particles.flashCircle(640, 300, 1);
            Object original = active.getFirst();

            particles.update(0.75);
            assertEquals(1, active.size());
            particles.update(0.25);
            assertTrue(active.isEmpty());

            particles.flashCircle(640, 300, 2);
            assertSame(original, active.getFirst());
            particles.update(1);
            assertEquals(1, active.size());
            particles.update(1);
            assertTrue(active.isEmpty());
        });
    }
}
