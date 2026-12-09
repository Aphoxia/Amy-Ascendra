package Utils;

import Entities.Boss;
import ProjectiesLogic.BulletPool;
import org.junit.jupiter.api.Test;
import support.FxBase;

import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class TimedActionTest extends FxBase {
    @Test
    void keepsTheScheduledTimeAndPassesTheBossToTheAction() throws Exception {
        withGameState(() -> {
            Boss boss = new Boss(640, 120, 1, 96, new BulletPool(0));
            AtomicReference<Boss> received = new AtomicReference<>();
            TimedAction action = new TimedAction(2.5, received::set);

            action.run(boss);

            assertEquals(2.5, action.getTime(), 1e-9);
            assertSame(boss, received.get());
        });
    }
}
