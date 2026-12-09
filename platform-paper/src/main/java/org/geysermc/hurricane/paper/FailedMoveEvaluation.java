package org.geysermc.hurricane.paper;

public record FailedMoveEvaluation(
        boolean bedrockPlayer,
        boolean clippedIntoBlock,
        boolean javaTranslatedOverlap,
        boolean bedrockTranslatedOverlap,
        boolean otherBlockCollision,
        boolean entityCollision
) {
    public boolean shouldAllowFailedMove() {
        return this.bedrockPlayer()
                && this.clippedIntoBlock()
                && this.javaTranslatedOverlap()
                && !this.bedrockTranslatedOverlap()
                && !this.otherBlockCollision()
                && !this.entityCollision();
    }
}
