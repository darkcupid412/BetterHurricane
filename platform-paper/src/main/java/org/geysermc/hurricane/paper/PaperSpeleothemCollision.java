package org.geysermc.hurricane.paper;

import org.bukkit.block.BlockFace;
import org.geysermc.hurricane.core.collision.BedrockPointedDripstoneCollision;
import org.geysermc.hurricane.core.math.Aabb;
import org.geysermc.hurricane.core.math.BlockPosition;

public class PaperSpeleothemCollision {
    private PaperSpeleothemCollision() {
    }

    public static Aabb boxAt(
            BlockPosition position,
            BedrockPointedDripstoneCollision.Thickness thickness,
            BlockFace face
    ) {
        return BedrockPointedDripstoneCollision.boxAt(position, thickness, face == BlockFace.DOWN);
    }
}
