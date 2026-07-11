package moe.qbyte.proxies.api;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.function.Function;

@ParametersAreNonnullByDefault
public class CapabilityPointer<T>{
    private static final CapabilityPointer<?> EMPTY = new CapabilityPointer<>();
    final private boolean isPresent;
    final private Level level;
    final private BlockPos blockPos;
    final private Direction accessedSide;
    final private Direction actualSide;
    final private Function<T,T> wrapper;

    private CapabilityPointer() {
        this.isPresent = false;
        this.level = null;
        this.blockPos = null;
        this.accessedSide = null;
        this.actualSide = null;
        this.wrapper = null;
    }

    private CapabilityPointer(Level level, BlockPos blockPos, @Nullable Direction side, Direction actualSide, @Nullable Function<T, T> wrapper) {
        this.isPresent = true;
        this.level = level;
        this.blockPos = blockPos;
        this.accessedSide = side;
        this.actualSide = actualSide;
        this.wrapper = wrapper;
    }

    public static <T> CapabilityPointer<T> empty(){
        //noinspection unchecked
        return EMPTY.cast();
    }

    public static <T> CapabilityPointer<T> of(Level level, BlockPos blockPos, @Nullable Direction side) {
        return new CapabilityPointer<>(level, blockPos, side, side, null);
    }
    public static <T> CapabilityPointer<T> of(Level level, BlockPos blockPos, @Nullable Direction side, Function<T,T> wrapper) {
        return new CapabilityPointer<>(level, blockPos, side, side, wrapper);
    }

    public static <T> CapabilityPointer<T> of(Level level, BlockPos blockPos, @Nullable Direction accessedSide, @Nullable Direction actualSide) {
        return new CapabilityPointer<>(level, blockPos, accessedSide, actualSide, null);
    }
    public static <T> CapabilityPointer<T> of(Level level, BlockPos blockPos, @Nullable Direction accessedSide, @Nullable Direction actualSide, @Nullable Function<T,T> wrapper) {
        return new CapabilityPointer<>(level, blockPos, accessedSide, actualSide, wrapper);
    }

    public Level getLevel() { return this.level; }
    public BlockPos getBlockPos() { return this.blockPos; }
    public Direction getAccessedSide() { return this.accessedSide; }
    public Direction getActualSide() { return this.actualSide; }
    public boolean isPresent() { return this.isPresent; }

    public <X> CapabilityPointer<X> cast()
    {
        //noinspection unchecked
        return (CapabilityPointer<X>)this;
    }

    public T wrap(T unwrapped) { return this.wrapper==null ? unwrapped : this.wrapper.apply(unwrapped); }

    @Nullable
    public BlockEntity getBlockEntity(){
        return this.getLevel().getBlockEntity(this.getBlockPos());
    }
}
