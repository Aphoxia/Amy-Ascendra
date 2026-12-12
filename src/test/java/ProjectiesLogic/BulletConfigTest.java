package ProjectiesLogic;

import SpriteLoader.BulletType;
import org.junit.jupiter.api.Test;
import support.FxBase;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BulletConfigTest extends FxBase {
    @Test
    void speedUsesTheFixedValueOrStaysInTheConfiguredRange() {
        BulletConfig fixed = config(List.of(BulletType.ENEMY_ORB1), 150, 150);
        assertEquals(150, fixed.getRandomSpeed(), 1e-9);

        BulletConfig range = config(List.of(BulletType.ENEMY_ORB1), 100, 200);
        for (int draw = 0; draw < 100; draw++) {
            double speed = range.getRandomSpeed();
            assertTrue(speed >= 100 && speed < 200);
        }
    }

    @Test
    void copiesTheTypeListAndRejectsSelectionFromAnEmptyList() {
        List<BulletType> source = new ArrayList<>(List.of(BulletType.ENEMY_ORB1));
        BulletConfig copy = config(source, 150, 150);
        source.clear();

        assertEquals(BulletType.ENEMY_ORB1, copy.getRandomType());
        assertThrows(UnsupportedOperationException.class, () -> copy.getTypes().clear());
        assertThrows(IllegalArgumentException.class, () -> config(List.of(), 150, 150).getRandomType());
    }

    private static BulletConfig config(List<BulletType> types, double min, double max) {
        return new BulletConfig(types, 0, min, max, 0, 0, 5, false, false);
    }
}
