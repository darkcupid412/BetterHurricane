package org.geysermc.hurricane.core;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class BedrockPlayerResolverTest {
    @Test
    void usesFloodgateWhenPresent() {
        try (MockedStatic<BedrockPlayerResolver> mocked = Mockito.mockStatic(BedrockPlayerResolver.class)) {
            mocked.when(() -> BedrockPlayerResolver.isAvailable(BedrockPlayerResolver.FLOODGATE_API)).thenReturn(true);
            mocked.when(() -> BedrockPlayerResolver.isAvailable(BedrockPlayerResolver.GEYSER_API)).thenReturn(true);

            assertInstanceOf(BedrockPlayerResolver.FloodgateProvider.class, BedrockPlayerResolver.detect());
        }
    }

    @Test
    void usesGeyserWhenFloodgateIsAbsent() {
        try (MockedStatic<BedrockPlayerResolver> mocked = Mockito.mockStatic(BedrockPlayerResolver.class)) {
            mocked.when(() -> BedrockPlayerResolver.isAvailable(BedrockPlayerResolver.FLOODGATE_API)).thenReturn(false);
            mocked.when(() -> BedrockPlayerResolver.isAvailable(BedrockPlayerResolver.GEYSER_API)).thenReturn(true);

            assertInstanceOf(BedrockPlayerResolver.GeyserProvider.class, BedrockPlayerResolver.detect());
        }
    }

    @Test
    void rejectsPlayersWhenBothProvidersAreAbsent() {
        try (MockedStatic<BedrockPlayerResolver> mocked = Mockito.mockStatic(BedrockPlayerResolver.class)) {
            mocked.when(() -> BedrockPlayerResolver.isAvailable(BedrockPlayerResolver.FLOODGATE_API)).thenReturn(false);
            mocked.when(() -> BedrockPlayerResolver.isAvailable(BedrockPlayerResolver.GEYSER_API)).thenReturn(false);

            assertInstanceOf(BedrockPlayerResolver.NoopProvider.class, BedrockPlayerResolver.detect());
        }
    }
}
