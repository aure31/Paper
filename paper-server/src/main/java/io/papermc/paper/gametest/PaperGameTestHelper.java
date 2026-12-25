package io.papermc.paper.gametest;

import io.papermc.paper.adventure.PaperAdventure;
import io.papermc.paper.math.BlockPosition;
import net.kyori.adventure.text.Component;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import org.bukkit.Location;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockType;
import org.bukkit.block.data.BlockData;
import org.bukkit.craftbukkit.block.CraftBlockType;
import org.bukkit.craftbukkit.block.data.CraftBlockData;
import org.bukkit.craftbukkit.util.CraftLocation;
import org.bukkit.craftbukkit.util.CraftVector;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;
import org.jspecify.annotations.NullMarked;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

@NullMarked
public class PaperGameTestHelper implements io.papermc.paper.gametest.GameTestHelper {
    private final GameTestHelper handle;
    private final World world;
    private final Server server;
    private final Location origin;
    private final Map<Logger, Set<String>> logRecords = new HashMap<>();

    public PaperGameTestHelper(final GameTestHelper handle) {
        this.handle = handle;
        this.world = handle.getLevel().getWorld();
        this.origin = CraftLocation.toBukkit(handle.absolutePos(new BlockPos(0, 0, 0)), this.world);
        this.server = handle.getLevel().getCraftServer();
    }

    @Override
    public World world() {
        return this.world;
    }

    @Override
    public Server server() {
        return this.server;
    }

    @Override
    public Location origin() {
        return this.origin.clone();
    }

    @Override
    public void succeed() {
        this.handle.succeed();
    }

    @Override
    public Block getRelativeBlockAt(final int x, final int y, final int z) {
        return this.world.getBlockAt(this.absoluteLocation(x, y, z));
    }

    @Override
    public void runBeforeTestEnd(final Runnable runnable) {
        this.handle.runBeforeTestEnd(runnable);
    }

    @Override
    public void runAfterDelay(final long delay, final Runnable runnable) {
        this.handle.runAfterDelay(delay, runnable);
    }

    @Override
    public long getTick() {
        return this.handle.getTick();
    }

    @Override
    public Location absoluteLocation(final Vector relative) {
        return this.origin.clone().add(relative);
    }

    @Override
    public Location absoluteLocation(final double x, final double y, final double z) {
        return this.origin.clone().add(x, y, z);
    }

    @Override
    public Location relativeLocation(final Location absolute) {
        return absolute.clone().subtract(this.origin);
    }

    @Override
    public Location relativeLocation(final Vector absolute) {
        return absolute.clone().subtract(this.origin.toVector());
    }

    @Override
    public void hookLogger(final Logger logger) {
        final Set<String> messages = new HashSet<>();
        this.logRecords.put(logger, messages);
        final Handler handler = new Handler() {
            @Override
            public void publish(final LogRecord record) {
                messages.add(record.getMessage());
            }

            @Override
            public void flush() {
            }

            @Override
            public void close() throws SecurityException {
            }
        };
        logger.addHandler(handler);
        this.handle.runBeforeTestEnd(() -> this.clearHookLogger(logger, handler));
    }

    private void clearHookLogger(final Logger logger, final Handler handler) {
        this.logRecords.remove(logger);
        logger.removeHandler(handler);
    }

    @Override
    public void fail(final String message) {
        throw this.handle.assertionException(message);
    }

    @Override
    public void assertTrue(final boolean condition, final Component errorMessage) {
        if (!condition) {
            throw this.assertionException(errorMessage);
        }
    }

    @Override
    public void assertTrue(final boolean condition, final String errorMessage) {
        this.assertTrue(condition, Component.text(errorMessage));
    }

    @Override
    public RuntimeException assertionException(final String message) {
        return new GameTestAssertException(net.minecraft.network.chat.Component.literal(message), (int) this.handle.getTick());
    }

    @Override
    public RuntimeException assertionException(final Component message) {
        return new GameTestAssertException(PaperAdventure.asVanilla(message), (int) this.handle.getTick());
    }

    @Override
    public void assertBlockData(final Vector blockPosition, final BlockData expected) {
        final BlockData got = this.origin.clone().add(blockPosition).getBlock().getBlockData();
        if (!expected.matches(got)) {
            throw this.assertionException(blockPosition, "test.error.state_not_equal", ((CraftBlockData) got).getState(), ((CraftBlockData) expected).getState());
        }
    }

    private GameTestAssertException assertionException(final Vector blockPos, final String descriptionId, final Object... values) {
        return this.handle.assertionException(CraftLocation.toBlockPos(this.origin.clone().add(blockPos)), descriptionId, values);
    }

    @Override
    public <T extends BlockData> void assertBlockData(
        final Vector blockPosition,
        final Class<T> type,
        final Predicate<T> test,
        final Component errorMessage
    ) {
        final BlockData data = this.origin.clone().add(blockPosition).getBlock().getBlockData();
        if (!type.isInstance(data)) {
            throw this.assertionException(blockPosition, "test.error.block_property_missing", type.getName(), data.getClass().getName());
        }
        @SuppressWarnings("unchecked")
        final T typed = (T) data;
        if (!test.test(typed)) {
            throw this.assertionException(errorMessage);
        }
    }

    @Override
    public <T extends BlockData, G> void assertBlockProperty(
        final Vector blockPosition,
        final Class<T> type,
        final Function<T, G> getter,
        final G expected
    ) {
        final BlockData data = this.origin.clone().add(blockPosition).getBlock().getBlockData();
        if (!type.isInstance(data)) {
            throw this.assertionException(blockPosition, "test.error.block_property_missing", type.getName(), data.getClass().getName());
        }
        @SuppressWarnings("unchecked")
        final G actual = getter.apply((T) data);
        if (!java.util.Objects.equals(actual, expected)) {
            throw this.assertionException(blockPosition, "test.error.block_property_mismatch", type.getName(), expected, actual);
        }
    }

    @Override
    public void assertBlockType(final Vector pos, final BlockType expected) {
        this.handle.assertBlockPresent(CraftBlockType.bukkitToMinecraftNew(expected), CraftVector.toBlockPos(pos));
    }

    @Override
    public void assertLocation(final Entity entity, final Vector expected) {
        final Vector vector = entity.getLocation().toVector();
        if (!vector.equals(expected)) {
            throw this.assertionException("Expected " + vector + " location to be " + expected);
        }
    }

    @Override
    public void assertBlockPosition(final Entity entity, final BlockPosition expected) {
        final Block block = entity.getLocation().toBlock();
        final BlockPosition actual = BlockPosition.block(block.getX() - this.origin.getBlockX(), block.getY() - this.origin.getBlockY(), block.getZ() - this.origin.getBlockZ());
        if (actual.blockX() != expected.blockX() || actual.blockY() != expected.blockY() || actual.blockZ() != expected.blockZ()) {
            throw this.assertionException("Expected " + entity.getType().getKey() + " to be at " + expected.blockX() + " " + expected.blockY() + " " + expected.blockZ() + ": found " + actual.blockX() + " " + actual.blockY() + " " + actual.blockZ());
        }
    }

    @Override
    public void assertLogsContain(final Logger logger, final String message) {
        final Set<String> records = this.logRecords.get(logger);
        if (records == null) {
            throw this.assertionException("The specified logger hasn't been registered");
        }
        if (!records.contains(message)) {
            throw this.assertionException("Expected \"" + message + "\" to be logged");
        }
    }
}
