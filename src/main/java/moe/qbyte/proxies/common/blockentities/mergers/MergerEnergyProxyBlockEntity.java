package moe.qbyte.proxies.common.blockentities.mergers;

import moe.qbyte.proxies.api.mergers.MergerEnergyStorage;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;

public class MergerEnergyProxyBlockEntity extends MergerCapabilityProxyBlockEntity {
    public MergerEnergyProxyBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.addMergerFunction(Capabilities.EnergyStorage.BLOCK, MergerEnergyStorage::new);
    }
}
