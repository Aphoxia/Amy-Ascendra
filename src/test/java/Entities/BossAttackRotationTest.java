package Entities;

import BossStates.BossState;
import ProjectiesLogic.BulletPool;
import System.ParticleSystem;
import UI.CharacterScroller;
import Utils.Settings;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import support.FxBase;

import java.lang.reflect.Field;
import java.util.ArrayDeque;

import static org.junit.jupiter.api.Assertions.*;

class BossAttackRotationTest extends FxBase {
    @ParameterizedTest
    @CsvSource({"100,Phase1State", "50,Phase2State", "20,Phase3State"})
    void choosesAttacksForItsPhaseAndExcludesTheTwoPreviousChoices(
            int healthPercent, String phasePrefix) throws Exception {
        Field currentState = Boss.class.getDeclaredField("currentState");
        currentState.setAccessible(true);

        withGameState(() -> {
            BulletPool pool = new BulletPool(0);
            Boss boss = new Boss(640, 120, 1, 96, pool);
            new Player(-10_000, -10_000, 128, .0625, new BulletPool(0));
            new CharacterScroller();
            boss.setHp(Settings.BOSSHP * healthPercent / 100);
            boss.update(0);

            ArrayDeque<Class<?>> recentAttacks = new ArrayDeque<>();
            for (int selection = 0; selection < 16; selection++) {
                boss.update(32);
                Class<?> attack = ((BossState) assertDoesNotThrow(() -> currentState.get(boss))).getClass();
                String attackName = attack.getSimpleName();
                boolean sharedAttack = healthPercent != 100 && attackName.equals("Phase2_3Shared");
                assertTrue(attackName.startsWith(phasePrefix) || sharedAttack, attackName);
                assertFalse(recentAttacks.contains(attack), attackName + " repeated within two selections");
                recentAttacks.addLast(attack);
                if (recentAttacks.size() > 2) recentAttacks.removeFirst();
                pool.updateAll(32);
                ParticleSystem.INSTANCE.resetParticleSystem();
            }
        });
    }
}
