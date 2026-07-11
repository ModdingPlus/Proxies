package moe.qbyte.proxies.common.blockentities;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import moe.qbyte.proxies.api.CapabilityPointer;
import moe.qbyte.proxies.api.SideMapping;
import moe.qbyte.proxies.common.blocks.CapabilityProxyBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@ParametersAreNonnullByDefault
public class GenericCapabilityProxyBlockEntity extends CommonCapabilityProxyBlockEntity {
    private final HashMap<BlockCapability<?, ?>, CapabilityPointer<?>> unsupportedPointers = new HashMap<>();
    private final Table<BlockCapability<?, ?>, Integer, CapabilityPointer<?>> pointers = HashBasedTable.create();
    private final SideMapping sideMapping;
    private final Map<BlockCapability<?, ?>, Function<?,?>> wrapperFunctions = Maps.newHashMap();

    public GenericCapabilityProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, SideMapping sideMapping, BlockCapability<?, ?>... supportedCapabilities) {
        super(type, pos, state, supportedCapabilities);
        this.sideMapping = sideMapping;
    }

    public <T> GenericCapabilityProxyBlockEntity addWrapperFunction(BlockCapability<T, Direction> capability, Function<T,T> wrapperFunction){
        this.supportedCapabilities.add(capability);
        this.wrapperFunctions.put(capability, wrapperFunction);
        return this;
    }
    @Nullable
    public <T> Function<T,T> getWrapperFunction(BlockCapability<T, Direction> capability){
        //noinspection unchecked
        return (Function<T, T>) this.wrapperFunctions.get(capability);
    }

    @Override
    public <T> CapabilityPointer<T> getProxyCapabilityPointer(BlockCapability<T, Direction> capability, @Nullable Direction accessedSide, @Nullable Direction actualSide, int chainIndex) {
        if (this.supportedCapabilities.contains(capability)) {
            SideMapping.MappedSide mappedSides = this.mapSide(accessedSide, actualSide);
            int cachingKey = mappedSides.getCachingKey();
            if(!this.pointers.contains(capability, cachingKey)) {
                if(mappedSides.getTraversalDirection()!=null) {
                    //noinspection ConstantConditions
                    this.pointers.put(
                            capability,
                            cachingKey,
                            CapabilityPointer.<T>of(
                                    this.getLevel(),
                                    this.getBlockPos().relative(mappedSides.getTraversalDirection()),
                                    mappedSides.getAccessDirection(),
                                    mappedSides.getTraversalDirection().getOpposite(),
                                    this.getWrapperFunction(capability)
                            )
                    );
                } else {
                    this.pointers.put(capability, cachingKey, CapabilityPointer.<T>empty());
                }
            }
            //noinspection unchecked
            return (CapabilityPointer<T>)this.pointers.get(capability, cachingKey);
        } else {
            if(!this.unsupportedPointers.containsKey(capability))
                this.unsupportedPointers.put(capability, CapabilityPointer.empty());
            //noinspection unchecked
            return (CapabilityPointer<T>)this.unsupportedPointers.get(capability);
        }
    }

    public SideMapping.MappedSide mapSide(@Nullable Direction accessedSide, @Nullable Direction actualSide){
        BlockState blockState = this.getBlockState();
        Direction facing = blockState.hasProperty(CapabilityProxyBlock.FACING) ? blockState.getValue(CapabilityProxyBlock.FACING) : null;
        return this.sideMapping.getMapping(facing, accessedSide, actualSide);
    }
}
