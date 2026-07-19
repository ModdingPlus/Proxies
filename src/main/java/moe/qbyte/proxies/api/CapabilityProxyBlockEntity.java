package moe.qbyte.proxies.api;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;
import net.neoforged.neoforge.capabilities.ICapabilityInvalidationListener;

import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public abstract class CapabilityProxyBlockEntity extends BlockEntity implements CapabilityProxy {
    final protected Set<BlockCapability<?, ?>> supportedCapabilities;

    // NeoForge only holds capability listeners weakly, so the strong references live
    // here; dropping them (plus their one-shot self-removal) is what "unsubscribes"
    final private List<ICapabilityInvalidationListener> chainListeners = new ArrayList<>();
    final private Set<BlockPos> listenedNodes = new HashSet<>();
    final private List<Runnable> invalidationListeners = new ArrayList<>();
    private boolean invalidating = false;

    public CapabilityProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, BlockCapability<?, ?>... supportedCapabilities) {
        super(type, pos, state);
        this.supportedCapabilities = Arrays.stream(supportedCapabilities).collect(Collectors.toSet());
    }

    /**
     * Entry point for the capability providers registered for proxy block entity types;
     * the equivalent of the old TileEntity#getCapability override.
     */
    @Nullable
    public <T> T getProxiedCapability(BlockCapability<T, Direction> capability, @Nullable Direction side) {
        if (this.canResolve(capability, side, side, 0))
            return this.resolve(capability, side, side, 0);
        if (this.supportedCapabilities.contains(capability))
            return this.getProxyCapabilityHandler(capability, side, side, this.getMaxProxyChainLength(capability, side, side));
        return null;
    }

    @Override
    public void listenToChainNodes(Collection<? extends CapabilityPointer<?>> pointers) {
        for (CapabilityPointer<?> pointer : pointers) {
            if (pointer.isPresent())
                this.listenToNodePosition(pointer.getBlockPos());
        }
    }

    protected void listenToNodePosition(BlockPos nodePos) {
        if (!(this.getLevel() instanceof ServerLevel serverLevel))
            return;
        BlockPos immutablePos = nodePos.immutable();
        // never self-listen; re-broadcasting at our own position would recurse
        if (immutablePos.equals(this.getBlockPos()))
            return;
        if (!this.listenedNodes.add(immutablePos))
            return;
        ICapabilityInvalidationListener listener = () -> {
            // one-shot: drop all bookkeeping, wake everything caching against this
            // proxy, and self-remove; the next lookup re-registers fresh listeners
            this.invalidateCachedHandlers();
            return false;
        };
        this.chainListeners.add(listener);
        serverLevel.registerCapabilityListener(immutablePos, listener);
    }

    @Override
    public void addInvalidationListener(BlockCapability<?, ?> capability, Runnable listener) {
        this.invalidationListeners.add(listener);
    }

    public void invalidateCachedHandlers() {
        if (this.invalidating)
            return;
        this.invalidating = true;
        try {
            this.listenedNodes.clear();
            this.chainListeners.clear();

            List<Runnable> listeners = new ArrayList<>(this.invalidationListeners);
            this.invalidationListeners.clear();
            listeners.forEach(Runnable::run);

            if (this.getLevel() != null)
                this.getLevel().invalidateCapabilities(this.getBlockPos());
        } finally {
            this.invalidating = false;
        }
    }

    @Override
    public void setRemoved() {
        // NeoForge broadcasts the invalidation at our position itself on removal;
        // just drop the bookkeeping so stale one-shot listeners die off
        this.listenedNodes.clear();
        this.chainListeners.clear();
        this.invalidationListeners.clear();
        super.setRemoved();
    }

    public abstract int getMaxProxyChainLength(BlockCapability<?, ?> cap, @Nullable Direction accessedSide, @Nullable Direction actualSide);
}
