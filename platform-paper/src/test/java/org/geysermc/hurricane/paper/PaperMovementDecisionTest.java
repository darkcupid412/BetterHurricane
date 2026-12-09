package org.geysermc.hurricane.paper;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaperMovementDecisionTest {
    @Test
    void allowsMoveRejectedOnlyByJavaTranslatedCollisionForBedrockPlayer() {
        assertTrue(evaluation(
                true, true, true, false, false, false
        ).shouldAllowFailedMove());
    }

    @Test
    void refusesOverrideForJavaPlayerOrDifferentFailureReason() {
        assertFalse(evaluation(
                false, true, true, false, false, false
        ).shouldAllowFailedMove());
        assertFalse(evaluation(
                true, false, true, false, false, false
        ).shouldAllowFailedMove());
    }

    @Test
    void refusesOverrideWithoutTranslatedCollisionMismatch() {
        assertFalse(evaluation(
                true, true, false, false, false, false
        ).shouldAllowFailedMove());
        assertFalse(evaluation(
                true, true, true, true, false, false
        ).shouldAllowFailedMove());
    }

    @Test
    void preservesOtherBlockAndEntityCollision() {
        assertFalse(evaluation(
                true, true, true, false, true, false
        ).shouldAllowFailedMove());
        assertFalse(evaluation(
                true, true, true, false, false, true
        ).shouldAllowFailedMove());
    }

    private static FailedMoveEvaluation evaluation(
            boolean bedrockPlayer,
            boolean clippedIntoBlock,
            boolean javaTranslatedOverlap,
            boolean bedrockTranslatedOverlap,
            boolean otherBlockCollision,
            boolean entityCollision
    ) {
        return new FailedMoveEvaluation(
                bedrockPlayer,
                clippedIntoBlock,
                javaTranslatedOverlap,
                bedrockTranslatedOverlap,
                otherBlockCollision,
                entityCollision
        );
    }
}
