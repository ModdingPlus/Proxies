package moe.qbyte.proxies.data.loot;

import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {

   public ModBlockLootTables(HolderLookup.Provider registries) {
      super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
   }

   @Override
   protected void generate() {
      this.dropSelf(ModBlocks.ITEM_PROXY.get());
      this.dropSelf(ModBlocks.SIDED_ITEM_PROXY.get());
      this.dropSelf(ModBlocks.NULLSIDED_ITEM_PROXY.get());
      this.dropSelf(ModBlocks.JUNCTION_ITEM_PROXY.get());
      this.dropSelf(ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get());
      this.dropSelf(ModBlocks.FILTERED_ITEM_PROXY.get());
      this.dropSelf(ModBlocks.MERGER_ITEM_PROXY.get());

      this.dropSelf(ModBlocks.FLUID_PROXY.get());
      this.dropSelf(ModBlocks.SIDED_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.NULLSIDED_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.JUNCTION_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.FILTERED_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.MERGER_FLUID_PROXY.get());

      // NOTE: the 1.16 version accidentally overwrote ITEM_PROXY's table here and
      // never generated one for ENERGY_PROXY; fixed in the port
      this.dropSelf(ModBlocks.ENERGY_PROXY.get());
      this.dropSelf(ModBlocks.JUNCTION_ENERGY_PROXY.get());
      this.dropSelf(ModBlocks.MERGER_ENERGY_PROXY.get());
   }

   // Filtered proxies deliberately drop plain: the filter is ephemeral
   // config that is lost when the block is broken.

   @Override
   protected Iterable<Block> getKnownBlocks() {
      return ModBlocks.BLOCKS.getEntries().stream().map(entry -> (Block) entry.get()).toList();
   }
}
