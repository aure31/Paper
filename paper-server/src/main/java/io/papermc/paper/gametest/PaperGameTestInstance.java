package io.papermc.paper.gametest;

import io.papermc.paper.adventure.PaperAdventure;
import io.papermc.paper.registry.HolderableBase;
import net.kyori.adventure.key.Key;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import org.bukkit.Rotation;
import org.bukkit.craftbukkit.CraftRegistry;
import org.checkerframework.checker.index.qual.NonNegative;
import org.checkerframework.checker.index.qual.Positive;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public class PaperGameTestInstance extends HolderableBase<net.minecraft.gametest.framework.GameTestInstance, GameTestInstance> implements GameTestInstance {

    public static Holder<net.minecraft.gametest.framework.GameTestInstance> bukkitToMinecraftHolder(final GameTestInstance bukkit) {
        return CraftRegistry.bukkitToMinecraftHolder(bukkit);
    }

    public static GameTestInstance minecraftHolderToBukkit(final Holder<net.minecraft.gametest.framework.GameTestInstance> minecraft) {
        return CraftRegistry.minecraftHolderToBukkit(minecraft, Registries.TEST_INSTANCE);
    }

    public PaperGameTestInstance(final Holder<net.minecraft.gametest.framework.GameTestInstance> holder) {
        super(holder);
    }

    private static Rotation toBukkitRotation(final net.minecraft.world.level.block.Rotation rotation) {
        return switch (rotation) {
            case NONE -> Rotation.NONE;
            case CLOCKWISE_90 -> Rotation.CLOCKWISE_90;
            case CLOCKWISE_180 -> Rotation.CLOCKWISE_180;
            case COUNTERCLOCKWISE_90 -> Rotation.COUNTER_CLOCKWISE_90;
        };
    }

    @Override
    public Type type() {
        return this.getHandle() instanceof FunctionGameTestInstance ? Type.FUNCTION : Type.BLOCK_BASED;
    }

    @Override
    public GameTestEnvironment environment() {
        return PaperGameTestEnvironment.minecraftHolderToBukkit(this.getHandle().batch());
    }

    @Override
    public Key structure() {
        return PaperAdventure.asAdventure(this.getHandle().structure());
    }

    @Override
    public @Positive int maxTicks() {
        return this.getHandle().maxTicks();
    }

    @Override
    public @NonNegative int setupTicks() {
        return this.getHandle().setupTicks();
    }

    @Override
    public boolean required() {
        return this.getHandle().required();
    }

    @Override
    public Rotation rotation() {
        return toBukkitRotation(this.getHandle().rotation());
    }

    @Override
    public boolean manualOnly() {
        return this.getHandle().manualOnly();
    }

    @Override
    public @Positive int maxAttempts() {
        return this.getHandle().maxAttempts();
    }

    @Override
    public @Positive int requiredSuccesses() {
        return this.getHandle().requiredSuccesses();
    }

    @Override
    public boolean skyAccess() {
        return this.getHandle().skyAccess();
    }

    @Override
    public @NonNegative int padding() {
        return this.getHandle().padding();
    }

    @Override
    public @Nullable Key function() {
        // NMS FunctionGameTestInstance does not expose the function key.
        return null;
    }
}
