package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlockTags;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
   public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
      super(output, lookupProvider, Proxies.MODID, existingFileHelper);
   }

   @Override
   protected void addTags(HolderLookup.Provider provider) {
      this.tag(ModBlockTags.PROXIES).add(
              ModBlocks.ITEM_PROXY.get(), ModBlocks.SIDED_ITEM_PROXY.get(), ModBlocks.NULLSIDED_ITEM_PROXY.get(), ModBlocks.JUNCTION_ITEM_PROXY.get(), ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get(), ModBlocks.FILTERED_ITEM_PROXY.get(), ModBlocks.MERGER_ITEM_PROXY.get(),
              ModBlocks.FLUID_PROXY.get(), ModBlocks.SIDED_FLUID_PROXY.get(), ModBlocks.NULLSIDED_FLUID_PROXY.get(), ModBlocks.JUNCTION_FLUID_PROXY.get(), ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get(), ModBlocks.FILTERED_FLUID_PROXY.get(), ModBlocks.MERGER_FLUID_PROXY.get(),
              ModBlocks.ENERGY_PROXY.get(), ModBlocks.JUNCTION_ENERGY_PROXY.get(), ModBlocks.MERGER_ENERGY_PROXY.get());

      this.tag(ModBlockTags.ITEM_PROXIES).add(ModBlocks.ITEM_PROXY.get(), ModBlocks.SIDED_ITEM_PROXY.get(), ModBlocks.NULLSIDED_ITEM_PROXY.get(), ModBlocks.JUNCTION_ITEM_PROXY.get(), ModBlocks.FILTERED_ITEM_PROXY.get(), ModBlocks.MERGER_ITEM_PROXY.get());
      this.tag(ModBlockTags.FLUID_PROXIES).add(ModBlocks.FLUID_PROXY.get(), ModBlocks.SIDED_FLUID_PROXY.get(), ModBlocks.NULLSIDED_FLUID_PROXY.get(), ModBlocks.JUNCTION_FLUID_PROXY.get(), ModBlocks.FILTERED_FLUID_PROXY.get(), ModBlocks.MERGER_FLUID_PROXY.get());
      this.tag(ModBlockTags.ENERGY_PROXIES).add(ModBlocks.ENERGY_PROXY.get(), ModBlocks.JUNCTION_ENERGY_PROXY.get(), ModBlocks.MERGER_ENERGY_PROXY.get());

      this.tag(ModBlockTags.REGULAR_PROXIES).add(ModBlocks.ITEM_PROXY.get(), ModBlocks.FLUID_PROXY.get(), ModBlocks.ENERGY_PROXY.get());
      // NOTE: the 1.16 version tagged the regular FLUID_PROXY here instead of the sided one; fixed in the port
      this.tag(ModBlockTags.SIDED_PROXIES).add(
              ModBlocks.SIDED_ITEM_PROXY.get(), ModBlocks.SIDED_FLUID_PROXY.get(),
              ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get(), ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
      this.tag(ModBlockTags.NULLSIDED_PROXIES).add(ModBlocks.NULLSIDED_ITEM_PROXY.get(), ModBlocks.NULLSIDED_FLUID_PROXY.get());
      this.tag(ModBlockTags.JUNCTION_PROXIES).add(
              ModBlocks.JUNCTION_ITEM_PROXY.get(), ModBlocks.JUNCTION_FLUID_PROXY.get(), ModBlocks.JUNCTION_ENERGY_PROXY.get(),
              ModBlocks.SIDED_JUNCTION_ITEM_PROXY.get(), ModBlocks.SIDED_JUNCTION_FLUID_PROXY.get());
      this.tag(ModBlockTags.FILTERED_PROXIES).add(ModBlocks.FILTERED_ITEM_PROXY.get(), ModBlocks.FILTERED_FLUID_PROXY.get());
      this.tag(ModBlockTags.MERGER_PROXIES).add(ModBlocks.MERGER_ITEM_PROXY.get(), ModBlocks.MERGER_FLUID_PROXY.get(), ModBlocks.MERGER_ENERGY_PROXY.get());
   }
}
