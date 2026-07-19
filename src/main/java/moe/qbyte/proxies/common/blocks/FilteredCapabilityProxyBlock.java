package moe.qbyte.proxies.common.blocks;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blockentities.filters.FilteredCapabilityProxyBlockEntity;
import moe.qbyte.proxies.common.menus.FilteredCapabilityProxyMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import java.util.function.BiFunction;

public class FilteredCapabilityProxyBlock extends CapabilityProxyBlock {

    protected FilteredCapabilityProxyBlock(Properties properties, BiFunction<BlockPos, BlockState, BlockEntity> blockEntityFactory) {
        super(properties, blockEntityFactory);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof FilteredCapabilityProxyBlockEntity) {
                MenuProvider containerProvider = new MenuProvider() {
                    @Override
                    public Component getDisplayName() {
                        return Component.translatable("screen." + Proxies.MODID + "." + BuiltInRegistries.BLOCK.getKey(FilteredCapabilityProxyBlock.this).getPath());
                    }

                    @Override
                    public AbstractContainerMenu createMenu(int i, Inventory playerInventory, Player playerEntity) {
                        return new FilteredCapabilityProxyMenu(i, level, pos, playerInventory, playerEntity);
                    }
                };
                player.openMenu(containerProvider, blockEntity.getBlockPos());
            } else {
                throw new IllegalStateException("Named container provider is missing!");
            }
        }
        return InteractionResult.SUCCESS;
    }
}
