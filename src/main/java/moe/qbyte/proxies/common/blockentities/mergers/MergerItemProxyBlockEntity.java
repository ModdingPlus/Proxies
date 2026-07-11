package moe.qbyte.proxies.common.blockentities.mergers;

import moe.qbyte.proxies.api.mergers.MergerItemHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;

public class MergerItemProxyBlockEntity extends MergerCapabilityProxyBlockEntity {
    public MergerItemProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.addMergerFunction(Capabilities.ItemHandler.BLOCK, MergerItemHandler::new);
    }
}
