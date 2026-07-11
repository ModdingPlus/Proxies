package moe.qbyte.proxies.api;

import moe.qbyte.proxies.configuration.ServerConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.BlockCapability;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * A block entity that transparently forwards capability lookups to a target block.
 *
 * <p>Ported from the 1.16 LazyOptional based design: resolution still walks a chain of
 * {@link CapabilityPointer}s, but handlers are plain nullable objects now and cache
 * invalidation goes through NeoForge's position-based capability listeners instead of
 * LazyOptional invalidation. Consumers are expected to cache resolved handlers with
 * {@code BlockCapabilityCache}; {@link #listenToChainNodes(Collection)} makes sure any
 * change along the resolved chain wakes those caches up in a single flat step.</p>
 */
@ParametersAreNonnullByDefault
public interface CapabilityProxy {
    /** Pointers should be static instances shared across calls wherever possible. **/
    <T> CapabilityPointer<T> getProxyCapabilityPointer(BlockCapability<T, Direction> capability, @Nullable Direction accessedSide, @Nullable Direction actualSide, int chainIndex);

    @Nullable
    default <T> T getProxyCapabilityHandler(final BlockCapability<T, Direction> capability, @Nullable final Direction accessedSide, @Nullable final Direction actualSide, int maxChainLength){
        final List<CapabilityPointer<T>> pointers = new ArrayList<>();
        CapabilityPointer<T> currentPointer = this.getProxyCapabilityPointer(capability, accessedSide, actualSide, 0);

        T returnHandler = null;

        int chainIndex=0;
        //TODO: remove banned targets from default implementation
        List<? extends String> bannedTargets = ServerConfiguration.CONFIGURATION.banned_proxy_targets.get();

        // go along a chain of proxies
        while(chainIndex++ < maxChainLength) {
            // stop if there is a loop or the pointer is empty
            if (!currentPointer.isPresent())
                break;

            pointers.add(currentPointer);

            Level level = currentPointer.getLevel();
            BlockPos targetPos = currentPointer.getBlockPos();

            // never force-load chunks while resolving; NeoForge invalidates at the border
            // position when the chunk loads, which re-arms the consumers' caches
            if (level == null || !level.isLoaded(targetPos))
                break;

            BlockEntity blockEntity = level.getBlockEntity(targetPos);

            if (blockEntity != null
                    && bannedTargets.contains(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntity.getType()).toString()))
                break;

            if (blockEntity instanceof CapabilityProxy capabilityProxy) {
                if (capabilityProxy.canResolve(capability, currentPointer.getAccessedSide(), currentPointer.getActualSide(), chainIndex)) {
                    // if the proxy can resolve by itself, don't traverse further but resolve using proxy
                    T handler = capabilityProxy.resolve(capability, currentPointer.getAccessedSide(), currentPointer.getActualSide(), chainIndex);
                    if (handler != null) {
                        // wrap the handler so proxies along the chain can add things such as filters
                        returnHandler = wrapHandler(pointers, handler);
                    }
                    break;
                } else {
                    currentPointer = capabilityProxy.getProxyCapabilityPointer(capability, currentPointer.getAccessedSide(), currentPointer.getActualSide(), chainIndex);
                }
            } else {
                // plain target: query the level directly; unlike the old tile-entity-only
                // lookup this also finds capabilities blocks expose without a block entity
                T handler = level.getCapability(capability, targetPos, currentPointer.getAccessedSide());
                if (handler != null) {
                    returnHandler = wrapHandler(pointers, handler);
                }
                break;
            }
        }

        // watch every node of the walked chain so any change along it invalidates
        // this proxy's position in one flat step (no hop-by-hop cascade)
        this.listenToChainNodes(pointers);

        return returnHandler;
    }

    default boolean canResolve(final BlockCapability<?, Direction> capability, @Nullable final Direction accessedSide, @Nullable final Direction actualSide, int chainIndex){
        return false;
    }

    /** Used for advanced routing for things like mergers. */
    @Nullable
    default <T> T resolve(final BlockCapability<T, Direction> capability, @Nullable final Direction accessedSide, @Nullable final Direction actualSide, int chainIndex){
        return null;
    }

    /**
     * Register one-shot invalidation listeners at every chain node position so that a
     * change anywhere along the chain re-broadcasts at this proxy's own position,
     * waking the consumers' {@code BlockCapabilityCache}s. Replaces the old
     * addCachedCapabilityHandlers mechanism (which pushed the wrapped LazyOptional
     * into every node for direct invalidation).
     */
    void listenToChainNodes(Collection<? extends CapabilityPointer<?>> pointers);

    void addInvalidationListener(BlockCapability<?, ?> capability, Runnable listener);

    static <T> T wrapHandler(final List<CapabilityPointer<T>> pointers, T handler){
        // iterate the chain in reverse so the entry proxy's wrapper ends up outermost,
        // same order as the old stack-popping implementation
        for (int i = pointers.size() - 1; i >= 0; i--) {
            // wrap handler with wrapper provided by proxy (filters, etc)
            handler = pointers.get(i).wrap(handler);
        }
        return handler;
    }
}
