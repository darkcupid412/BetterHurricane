package org.geysermc.hurricane.core;

import java.util.UUID;
import org.geysermc.floodgate.api.FloodgateApi;
import org.geysermc.geyser.api.GeyserApi;

public abstract class BedrockPlayerResolver {
    public static BedrockPlayerResolver INSTANCE = null;

    public static final String FLOODGATE_API =
            "org.geysermc.floodgate.api.FloodgateApi";
    public static final String GEYSER_API =
            "org.geysermc.geyser.api.GeyserApi";

    public static BedrockPlayerResolver detect() {
        if (INSTANCE != null) return INSTANCE;
        if (isAvailable(FLOODGATE_API)) {
            return INSTANCE = new FloodgateProvider();
        } else if (isAvailable(GEYSER_API)) {
            return INSTANCE = new GeyserProvider();
        }
        return INSTANCE = new NoopProvider();
    }

    public abstract boolean isBedrockPlayer(UUID uuid);

    public static boolean isAvailable(String className) {
        try {
            Class.forName(className, false, BedrockPlayerResolver.class.getClassLoader());
            return true;
        } catch (ClassNotFoundException | LinkageError ignored) {
            return false;
        }
    }

    public static final class FloodgateProvider extends BedrockPlayerResolver {
        public boolean isBedrockPlayer(UUID uuid) {
            return FloodgateApi.getInstance().isFloodgatePlayer(uuid);
        }
    }

    public static final class GeyserProvider extends BedrockPlayerResolver {
        public boolean isBedrockPlayer(UUID uuid) {
            return GeyserApi.api().isBedrockPlayer(uuid);
        }
    }

    public static final class NoopProvider extends BedrockPlayerResolver {
        @Override
        public boolean isBedrockPlayer(UUID uuid) {
            return false;
        }
    }
}
