package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.items.ModItemTags;
import moe.qbyte.proxies.common.items.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

   public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
      super(output, lookupProvider, Proxies.MODID);
   }

   @Override
   protected void addTags(HolderLookup.Provider provider) {
      // the block-to-item tag copy helper is gone; the item tags mirror the
      // block tags via the parallel ModItems entries instead
      this.tag(ModItemTags.PROXIES).add(
              ModItems.ITEM_PROXY.get(), ModItems.SIDED_ITEM_PROXY.get(), ModItems.NULLSIDED_ITEM_PROXY.get(), ModItems.JUNCTION_ITEM_PROXY.get(), ModItems.SIDED_JUNCTION_ITEM_PROXY.get(), ModItems.FILTERED_ITEM_PROXY.get(), ModItems.MERGER_ITEM_PROXY.get(),
              ModItems.FLUID_PROXY.get(), ModItems.SIDED_FLUID_PROXY.get(), ModItems.NULLSIDED_FLUID_PROXY.get(), ModItems.JUNCTION_FLUID_PROXY.get(), ModItems.SIDED_JUNCTION_FLUID_PROXY.get(), ModItems.FILTERED_FLUID_PROXY.get(), ModItems.MERGER_FLUID_PROXY.get(),
              ModItems.ENERGY_PROXY.get(), ModItems.JUNCTION_ENERGY_PROXY.get(), ModItems.MERGER_ENERGY_PROXY.get());

      this.tag(ModItemTags.ITEM_PROXIES).add(ModItems.ITEM_PROXY.get(), ModItems.SIDED_ITEM_PROXY.get(), ModItems.NULLSIDED_ITEM_PROXY.get(), ModItems.JUNCTION_ITEM_PROXY.get(), ModItems.FILTERED_ITEM_PROXY.get(), ModItems.MERGER_ITEM_PROXY.get());
      this.tag(ModItemTags.FLUID_PROXIES).add(ModItems.FLUID_PROXY.get(), ModItems.SIDED_FLUID_PROXY.get(), ModItems.NULLSIDED_FLUID_PROXY.get(), ModItems.JUNCTION_FLUID_PROXY.get(), ModItems.FILTERED_FLUID_PROXY.get(), ModItems.MERGER_FLUID_PROXY.get());
      this.tag(ModItemTags.ENERGY_PROXIES).add(ModItems.ENERGY_PROXY.get(), ModItems.JUNCTION_ENERGY_PROXY.get(), ModItems.MERGER_ENERGY_PROXY.get());

      this.tag(ModItemTags.REGULAR_PROXIES).add(ModItems.ITEM_PROXY.get(), ModItems.FLUID_PROXY.get(), ModItems.ENERGY_PROXY.get());
      this.tag(ModItemTags.SIDED_PROXIES).add(
              ModItems.SIDED_ITEM_PROXY.get(), ModItems.SIDED_FLUID_PROXY.get(),
              ModItems.SIDED_JUNCTION_ITEM_PROXY.get(), ModItems.SIDED_JUNCTION_FLUID_PROXY.get());
      this.tag(ModItemTags.NULLSIDED_PROXIES).add(ModItems.NULLSIDED_ITEM_PROXY.get(), ModItems.NULLSIDED_FLUID_PROXY.get());
      this.tag(ModItemTags.JUNCTION_PROXIES).add(
              ModItems.JUNCTION_ITEM_PROXY.get(), ModItems.JUNCTION_FLUID_PROXY.get(), ModItems.JUNCTION_ENERGY_PROXY.get(),
              ModItems.SIDED_JUNCTION_ITEM_PROXY.get(), ModItems.SIDED_JUNCTION_FLUID_PROXY.get());
      this.tag(ModItemTags.FILTERED_PROXIES).add(ModItems.FILTERED_ITEM_PROXY.get(), ModItems.FILTERED_FLUID_PROXY.get());
      this.tag(ModItemTags.MERGER_PROXIES).add(ModItems.MERGER_ITEM_PROXY.get(), ModItems.MERGER_FLUID_PROXY.get(), ModItems.MERGER_ENERGY_PROXY.get());
   }
}
