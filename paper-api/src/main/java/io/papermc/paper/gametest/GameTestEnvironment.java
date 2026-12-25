package io.papermc.paper.gametest;

import io.papermc.paper.registry.RegistryElement;
import io.papermc.paper.registry.data.gametest.environment.GameTestEnvironmentRegistryEntry;
import org.bukkit.Keyed;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;

/**
 * Represents a game test environment.
 */
@NullMarked
@ApiStatus.NonExtendable
public interface GameTestEnvironment extends RegistryElement.Modifiable<GameTestEnvironment, GameTestEnvironmentRegistryEntry, GameTestEnvironmentRegistryEntry.Builder>, Keyed {
}
