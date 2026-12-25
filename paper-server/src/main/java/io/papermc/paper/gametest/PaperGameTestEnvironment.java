package io.papermc.paper.gametest;

import io.papermc.paper.registry.HolderableBase;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import org.bukkit.craftbukkit.CraftRegistry;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class PaperGameTestEnvironment extends HolderableBase<TestEnvironmentDefinition<?>, GameTestEnvironment> implements GameTestEnvironment {

    public static Holder<TestEnvironmentDefinition<?>> bukkitToMinecraftHolder(final GameTestEnvironment bukkit) {
        return CraftRegistry.bukkitToMinecraftHolder(bukkit);
    }

    public static GameTestEnvironment minecraftHolderToBukkit(final Holder<TestEnvironmentDefinition<?>> minecraft) {
        return CraftRegistry.minecraftHolderToBukkit(minecraft, Registries.TEST_ENVIRONMENT);
    }

    public PaperGameTestEnvironment(final Holder<TestEnvironmentDefinition<?>> holder) {
        super(holder);
    }
}
