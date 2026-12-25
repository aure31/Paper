package io.papermc.paper.registry.data.gametest;

import io.papermc.paper.gametest.GameTestEnvironment;
import io.papermc.paper.gametest.GameTestInstance;
import io.papermc.paper.registry.RegistryBuilder;
import net.kyori.adventure.key.Key;
import org.bukkit.Rotation;
import org.checkerframework.checker.index.qual.NonNegative;
import org.checkerframework.checker.index.qual.Positive;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

/**
 * Data for a game test instance.
 */
@NullMarked
@ApiStatus.NonExtendable
public interface GameTestInstanceRegistryEntry {

    GameTestInstance.Type type();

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

    /**
     * Builder for a game test instance.
     */
    @ApiStatus.NonExtendable
    interface Builder extends GameTestInstanceRegistryEntry, RegistryBuilder<GameTestInstance> {

        @Contract(value = "_ -> this", mutates = "this")
        Builder type(GameTestInstance.Type type);

        @Contract(value = "_ -> this", mutates = "this")
        Builder environment(GameTestEnvironment environment);

        @Contract(value = "_ -> this", mutates = "this")
        Builder structure(Key structure);

        @Contract(value = "_ -> this", mutates = "this")
        Builder maxTicks(@Positive int maxTicks);

        @Contract(value = "_ -> this", mutates = "this")
        Builder setupTicks(@NonNegative int setupTicks);

        @Contract(value = "_ -> this", mutates = "this")
        Builder required(boolean required);

        @Contract(value = "_ -> this", mutates = "this")
        Builder rotation(Rotation rotation);

        @Contract(value = "_ -> this", mutates = "this")
        Builder manualOnly(boolean manualOnly);

        @Contract(value = "_ -> this", mutates = "this")
        Builder maxAttempts(@Positive int maxAttempts);

        @Contract(value = "_ -> this", mutates = "this")
        Builder requiredSuccesses(@Positive int requiredSuccesses);

        @Contract(value = "_ -> this", mutates = "this")
        Builder skyAccess(boolean skyAccess);

        @Contract(value = "_ -> this", mutates = "this")
        Builder padding(@NonNegative int padding);

        @Contract(value = "_ -> this", mutates = "this")
        Builder function(@Nullable Key function);
    }
}
