package moe.qbyte.proxies.common.blockentities.mergers;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.CombinedResourceHandler;

public class MergerFluidProxyBlockEntity extends MergerCapabilityProxyBlockEntity {
    public MergerFluidProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.addMergerFunction(Capabilities.Fluid.BLOCK, CombinedResourceHandler::new);
    }
}
