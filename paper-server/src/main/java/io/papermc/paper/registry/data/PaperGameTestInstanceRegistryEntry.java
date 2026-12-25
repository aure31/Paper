package io.papermc.paper.registry.data;

import io.papermc.paper.adventure.PaperAdventure;
import io.papermc.paper.gametest.GameTestEnvironment;
import io.papermc.paper.gametest.GameTestInstance;
import org.bukkit.craftbukkit.CraftRegistry;
import io.papermc.paper.registry.PaperRegistryBuilder;
import io.papermc.paper.registry.data.gametest.GameTestInstanceRegistryEntry;
import io.papermc.paper.registry.data.util.Conversions;
import java.util.OptionalInt;
import net.kyori.adventure.key.Key;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.BlockBasedTestInstance;
import net.minecraft.gametest.framework.FunctionGameTestInstance;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.gametest.framework.TestEnvironmentDefinition;
import net.minecraft.resources.ResourceKey;
import org.bukkit.Rotation;
import org.checkerframework.checker.index.qual.NonNegative;
import org.checkerframework.checker.index.qual.Positive;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import static io.papermc.paper.registry.data.util.Checks.asArgument;
import static io.papermc.paper.registry.data.util.Checks.asConfigured;

@NullMarked
public class PaperGameTestInstanceRegistryEntry implements GameTestInstanceRegistryEntry {

    protected final Conversions conversions;
    protected @Nullable GameTestInstance.Type type;
    protected @Nullable Holder<TestEnvironmentDefinition<?>> environment;
    protected @Nullable Key structure;
    protected OptionalInt maxTicks = OptionalInt.empty();
    protected OptionalInt setupTicks = OptionalInt.empty();
    protected @Nullable Boolean required;
    protected @Nullable Rotation rotation;
    protected @Nullable Boolean manualOnly;
    protected OptionalInt maxAttempts = OptionalInt.empty();
    protected OptionalInt requiredSuccesses = OptionalInt.empty();
    protected @Nullable Boolean skyAccess;
    protected OptionalInt padding = OptionalInt.empty();
    protected @Nullable Key function;

    public PaperGameTestInstanceRegistryEntry(
        final Conversions conversions,
        final net.minecraft.gametest.framework.@Nullable GameTestInstance internal
    ) {
    private static Rotation toBukkitRotation(final net.minecraft.world.level.block.Rotation rotation) {
        return switch (rotation) {
            case NONE -> Rotation.NONE;
            case CLOCKWISE_90 -> Rotation.CLOCKWISE_90;
            case CLOCKWISE_180 -> Rotation.CLOCKWISE_180;
            case COUNTERCLOCKWISE_90 -> Rotation.COUNTER_CLOCKWISE_90;
        };
    }

    private static net.minecraft.world.level.block.Rotation toMinecraftRotation(final Rotation rotation) {
        return switch (rotation) {
            case NONE -> net.minecraft.world.level.block.Rotation.NONE;
            case CLOCKWISE_90, CLOCKWISE_45 -> net.minecraft.world.level.block.Rotation.CLOCKWISE_90;
            case CLOCKWISE_180, CLOCKWISE_135 -> net.minecraft.world.level.block.Rotation.CLOCKWISE_180;
            case COUNTER_CLOCKWISE_90, COUNTER_CLOCKWISE_45 -> net.minecraft.world.level.block.Rotation.COUNTERCLOCKWISE_90;
            case FLIPPED, FLIPPED_45, COUNTER_CLOCKWISE_135 -> net.minecraft.world.level.block.Rotation.CLOCKWISE_180;
        };
    }

        this.conversions = conversions;
        if (internal == null) {
            return;
        }
        this.type = internal instanceof FunctionGameTestInstance ? GameTestInstance.Type.FUNCTION : GameTestInstance.Type.BLOCK_BASED;
        this.environment = internal.batch();
        this.structure = PaperAdventure.asAdventure(internal.structure());
        this.maxTicks = OptionalInt.of(internal.maxTicks());
        this.setupTicks = OptionalInt.of(internal.setupTicks());
        this.required = internal.required();
        this.rotation = toBukkitRotation(internal.rotation());
        this.manualOnly = internal.manualOnly();
        this.maxAttempts = OptionalInt.of(internal.maxAttempts());
        this.requiredSuccesses = OptionalInt.of(internal.requiredSuccesses());
        this.skyAccess = internal.skyAccess();
        this.padding = OptionalInt.of(internal.padding());
        if (internal instanceof FunctionGameTestInstance) {
            // Function key is private in NMS; keep null for now (builder can still set it for new instances).
            this.function = null;
        }
    }

    @Override
    public GameTestInstance.Type type() {
        return asConfigured(this.type, "type");
    }

    @Override
    public GameTestEnvironment environment() {
        final Holder<TestEnvironmentDefinition<?>> holder = asConfigured(this.environment, "environment");
        return CraftRegistry.minecraftHolderToBukkit(holder, Registries.TEST_ENVIRONMENT);
    }

    @Override
    public Key structure() {
        return asConfigured(this.structure, "structure");
    }

    @Override
    public @Positive int maxTicks() {
        return asConfigured(this.maxTicks, "maxTicks");
    }

    @Override
    public @NonNegative int setupTicks() {
        return asConfigured(this.setupTicks, "setupTicks");
    }

    @Override
    public boolean required() {
        return asConfigured(this.required, "required");
    }

    @Override
    public Rotation rotation() {
        return asConfigured(this.rotation, "rotation");
    }

    @Override
    public boolean manualOnly() {
        return asConfigured(this.manualOnly, "manualOnly");
    }

    @Override
    public @Positive int maxAttempts() {
        return asConfigured(this.maxAttempts, "maxAttempts");
    }

    @Override
    public @Positive int requiredSuccesses() {
        return asConfigured(this.requiredSuccesses, "requiredSuccesses");
    }

    @Override
    public boolean skyAccess() {
        return asConfigured(this.skyAccess, "skyAccess");
    }

    @Override
    public @NonNegative int padding() {
        return asConfigured(this.padding, "padding");
    }

    @Override
    public @Nullable Key function() {
        return this.function;
    }

    public static final class PaperBuilder extends PaperGameTestInstanceRegistryEntry implements Builder, PaperRegistryBuilder<net.minecraft.gametest.framework.GameTestInstance, GameTestInstance> {

        public PaperBuilder(final Conversions conversions, final net.minecraft.gametest.framework.@Nullable GameTestInstance internal) {
            super(conversions, internal);
        }

        @Override
        public Builder type(final GameTestInstance.Type type) {
            this.type = asArgument(type, "type");
            return this;
        }

        @Override
        public Builder environment(final GameTestEnvironment environment) {
            this.environment = CraftRegistry.bukkitToMinecraftHolder(asArgument(environment, "environment"));
            return this;
        }

        @Override
        public Builder structure(final Key structure) {
            this.structure = asArgument(structure, "structure");
            return this;
        }

        @Override
        public Builder maxTicks(final @Positive int maxTicks) {
            this.maxTicks = OptionalInt.of(maxTicks);
            return this;
        }

        @Override
        public Builder setupTicks(final @NonNegative int setupTicks) {
            this.setupTicks = OptionalInt.of(setupTicks);
            return this;
        }

        @Override
        public Builder required(final boolean required) {
            this.required = required;
            return this;
        }

        @Override
        public Builder rotation(final Rotation rotation) {
            this.rotation = asArgument(rotation, "rotation");
            return this;
        }

        @Override
        public Builder manualOnly(final boolean manualOnly) {
            this.manualOnly = manualOnly;
            return this;
        }

        @Override
        public Builder maxAttempts(final @Positive int maxAttempts) {
            this.maxAttempts = OptionalInt.of(maxAttempts);
            return this;
        }

        @Override
        public Builder requiredSuccesses(final @Positive int requiredSuccesses) {
            this.requiredSuccesses = OptionalInt.of(requiredSuccesses);
            return this;
        }

        @Override
        public Builder skyAccess(final boolean skyAccess) {
            this.skyAccess = skyAccess;
            return this;
        }

        @Override
        public Builder padding(final @NonNegative int padding) {
            this.padding = OptionalInt.of(padding);
            return this;
        }

        @Override
        public Builder function(final @Nullable Key function) {
            this.function = function;
            return this;
        }

        @Override
        public net.minecraft.gametest.framework.GameTestInstance build() {
            final GameTestInstance.Type type = asConfigured(this.type, "type");
            final TestData<Holder<TestEnvironmentDefinition<?>>> data = new TestData<>(
                asConfigured(this.environment, "environment"),
                PaperAdventure.asVanilla(asConfigured(this.structure, "structure")),
                this.maxTicks(),
                this.setupTicks(),
                this.required(),
                toMinecraftRotation(this.rotation()),
                this.manualOnly(),
                this.maxAttempts(),
                this.requiredSuccesses(),
                this.skyAccess(),
                this.padding()
            );
            if (type == GameTestInstance.Type.FUNCTION) {
                final Key functionKey = asConfigured(this.function, "function");
                return new FunctionGameTestInstance(
                    ResourceKey.create(Registries.TEST_FUNCTION, PaperAdventure.asVanilla(functionKey)),
                    data
                );
            }
            return new BlockBasedTestInstance(data);
        }
    }
}
