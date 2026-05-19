package com.example.pz3vmp.logic;

import org.junit.Test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

import kotlin.ranges.IntRange;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class GuessNumberGameTest {
    @Test
    public void givesFeedbackAndCountsAttempts() {
        GuessNumberGame game = new GuessNumberGame(new IntRange(1, 100), new FixedSecretNumberGenerator(42));

        assertEquals(GuessFeedback.TOO_SMALL, game.guess(20).getFeedback());
        assertEquals(GuessFeedback.TOO_LARGE, game.guess(80).getFeedback());
        assertEquals(GuessFeedback.CORRECT, game.guess(42).getFeedback());

        assertEquals(3, game.getAttempts());
        assertTrue(game.isFinished());
    }

    @Test
    public void resetStartsNewGameWithFreshSecretNumber() {
        QueueSecretNumberGenerator generator = new QueueSecretNumberGenerator(7, 9);
        GuessNumberGame game = new GuessNumberGame(new IntRange(1, 10), generator);

        assertEquals(GuessFeedback.CORRECT, game.guess(7).getFeedback());
        game.reset();

        assertEquals(0, game.getAttempts());
        assertFalse(game.isFinished());
        assertEquals(GuessFeedback.CORRECT, game.guess(9).getFeedback());
    }

    private static class FixedSecretNumberGenerator implements SecretNumberGenerator {
        private final int value;

        FixedSecretNumberGenerator(int value) {
            this.value = value;
        }

        @Override
        public int generate(IntRange range) {
            return value;
        }
    }

    private static class QueueSecretNumberGenerator implements SecretNumberGenerator {
        private final Queue<Integer> values;

        QueueSecretNumberGenerator(Integer... values) {
            this.values = new ArrayDeque<>(Arrays.asList(values));
        }

        @Override
        public int generate(IntRange range) {
            return values.remove();
        }
    }
}
