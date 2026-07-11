package moe.qbyte.proxies.data.loot;

import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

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
      this.add(ModBlocks.FILTERED_ITEM_PROXY.get(), this::createFilterKeepingTable);
      this.dropSelf(ModBlocks.MERGER_ITEM_PROXY.get());

      this.dropSelf(ModBlocks.FLUID_PROXY.get());
      this.dropSelf(ModBlocks.SIDED_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.NULLSIDED_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.JUNCTION_FLUID_PROXY.get());
      this.dropSelf(ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
      this.add(ModBlocks.FILTERED_FLUID_PROXY.get(), this::createFilterKeepingTable);
      this.dropSelf(ModBlocks.MERGER_FLUID_PROXY.get());

      // NOTE: the 1.16 version accidentally overwrote ITEM_PROXY's table here and
      // never generated one for ENERGY_PROXY; fixed in the port
      this.dropSelf(ModBlocks.ENERGY_PROXY.get());
      this.dropSelf(ModBlocks.JUNCTION_ENERGY_PROXY.get());
      this.dropSelf(ModBlocks.MERGER_ENERGY_PROXY.get());
   }

   /**
    * Drop the block with its block entity components so filtered proxies keep
    * their filter contents and settings (replaces the old BlockEntityTag NBT
    * copying, which no longer exists; see the shulker box loot table).
    */
   protected LootTable.Builder createFilterKeepingTable(Block block) {
      return LootTable.lootTable().withPool(LootPool.lootPool()
              .setRolls(ConstantValue.exactly(1.0F))
              .add(LootItem.lootTableItem(block)
                      .apply(CopyComponentsFunction.copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY))));
   }

   @Override
   protected Iterable<Block> getKnownBlocks() {
      return ModBlocks.BLOCKS.getEntries().stream().map(entry -> (Block) entry.get()).toList();
   }
}
