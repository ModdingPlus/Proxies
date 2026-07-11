package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlockTags;
import moe.qbyte.proxies.common.items.ModItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

   public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagsProvider.TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
      super(output, lookupProvider, blockTags, Proxies.MODID, existingFileHelper);
   }

   @Override
   protected void addTags(HolderLookup.Provider provider) {
      this.copy(ModBlockTags.PROXIES, ModItemTags.PROXIES);

      this.copy(ModBlockTags.ITEM_PROXIES, ModItemTags.ITEM_PROXIES);
      this.copy(ModBlockTags.FLUID_PROXIES, ModItemTags.FLUID_PROXIES);
      this.copy(ModBlockTags.ENERGY_PROXIES, ModItemTags.ENERGY_PROXIES);

      this.copy(ModBlockTags.REGULAR_PROXIES, ModItemTags.REGULAR_PROXIES);
      this.copy(ModBlockTags.SIDED_PROXIES, ModItemTags.SIDED_PROXIES);
      this.copy(ModBlockTags.NULLSIDED_PROXIES, ModItemTags.NULLSIDED_PROXIES);
      this.copy(ModBlockTags.JUNCTION_PROXIES, ModItemTags.JUNCTION_PROXIES);
      this.copy(ModBlockTags.FILTERED_PROXIES, ModItemTags.FILTERED_PROXIES);
      this.copy(ModBlockTags.MERGER_PROXIES, ModItemTags.MERGER_PROXIES);
   }
}
