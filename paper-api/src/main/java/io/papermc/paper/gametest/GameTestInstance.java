package io.papermc.paper.gametest;

import io.papermc.paper.registry.RegistryElement;
import io.papermc.paper.registry.data.gametest.GameTestInstanceRegistryEntry;
import net.kyori.adventure.key.Key;
import org.bukkit.Keyed;
import org.bukkit.Rotation;
import org.checkerframework.checker.index.qual.NonNegative;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

/**
 * Represents a game test instance.
 */
@NullMarked
@ApiStatus.NonExtendable
public interface GameTestInstance extends RegistryElement.Modifiable<GameTestInstance, GameTestInstanceRegistryEntry, GameTestInstanceRegistryEntry.Builder>, Keyed {

    /**
     * The type of game test instance.
     */
    enum Type {
        BLOCK_BASED,
        FUNCTION
    }

    Type type();

    GameTestEnvironment environment();

    /**
     * The structure template identifier used by this test.
     *
     * @return the structure key
     */
    Key structure();

    @Positive
    int maxTicks();

    @NonNegative
    int setupTicks();

    boolean required();

    Rotation rotation();

    boolean manualOnly();

    @Positive
    int maxAttempts();

    @Positive
    int requiredSuccesses();

    boolean skyAccess();

    @NonNegative
    int padding();

    /**
     * The test function key for function-based tests.
     *
     * @return the function key, or null for block-based tests
     */
    @Nullable Key function();
}
