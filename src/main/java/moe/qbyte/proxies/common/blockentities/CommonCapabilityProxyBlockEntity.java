package moe.qbyte.proxies.common.blockentities;

import moe.qbyte.proxies.api.CapabilityProxyBlockEntity;
import moe.qbyte.proxies.configuration.ServerConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.BlockCapability;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public abstract class CommonCapabilityProxyBlockEntity extends CapabilityProxyBlockEntity {
    public CommonCapabilityProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state, BlockCapability<?, ?>... supportedCapabilities) {
        super(type, pos, state, supportedCapabilities);
    }

    @Override
    public int getMaxProxyChainLength(BlockCapability<?, ?> cap, @Nullable Direction accessedSide, @Nullable Direction actualSide) {
        return ServerConfiguration.CONFIGURATION.chain_length_limit.get();
    }
}
