package moe.qbyte.proxies.data;

import moe.qbyte.proxies.Proxies;
import moe.qbyte.proxies.common.blocks.ModBlocks;
import moe.qbyte.proxies.common.items.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {

   protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
      super(registries, output);
   }

   private static String group(net.neoforged.neoforge.registries.DeferredHolder<Block, Block> block) {
      return BuiltInRegistries.BLOCK.getKey(block.get()).toString();
   }

   @Override
   protected void buildRecipes() {
      RecipeOutput output = this.output;
      //ITEM
      this.shaped(RecipeCategory.REDSTONE, ModItems.ITEM_PROXY.get(), 3).define('#', ItemTags.PLANKS).define('F', ItemTags.FENCES).define('H', Items.HOPPER).pattern("#F#").pattern("FHF").pattern("#F#").group(group(ModBlocks.ITEM_PROXY)).unlockedBy("has_hopper", has(Items.HOPPER)).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.SIDED_ITEM_PROXY.get()).requires(ModItems.ITEM_PROXY.get()).group(group(ModBlocks.SIDED_ITEM_PROXY)).unlockedBy("has_proxy", has(ModItems.ITEM_PROXY.get())).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.ITEM_PROXY.get()).requires(ModItems.SIDED_ITEM_PROXY.get()).group(group(ModBlocks.ITEM_PROXY)).unlockedBy("has_proxy", has(ModItems.ITEM_PROXY.get())).save(output, Proxies.MODID + ":sided_item_proxy_to_regular");

      this.shapeless(RecipeCategory.REDSTONE, ModItems.NULLSIDED_ITEM_PROXY.get()).requires(ModItems.SIDED_ITEM_PROXY.get()).requires(Tags.Items.ENDER_PEARLS).group(group(ModBlocks.NULLSIDED_ITEM_PROXY)).unlockedBy("has_sided_proxy", has(ModItems.SIDED_ITEM_PROXY.get())).save(output);

      this.shaped(RecipeCategory.REDSTONE, ModItems.JUNCTION_ITEM_PROXY.get(), 6).define('#', ItemTags.PLANKS).define('H', Items.HOPPER).pattern("#H#").pattern("H H").pattern("#H#").group(group(ModBlocks.JUNCTION_ITEM_PROXY)).unlockedBy("has_hopper", has(Items.HOPPER)).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.SIDED_JUNCTION_ITEM_PROXY.get()).requires(ModItems.JUNCTION_ITEM_PROXY.get()).group(group(ModBlocks.SIDED_JUNCTION_ITEM_PROXY)).unlockedBy("has_junction", has(ModItems.JUNCTION_ITEM_PROXY.get())).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.JUNCTION_ITEM_PROXY.get()).requires(ModItems.SIDED_JUNCTION_ITEM_PROXY.get()).group(group(ModBlocks.JUNCTION_ITEM_PROXY)).unlockedBy("has_junction", has(ModItems.JUNCTION_ITEM_PROXY.get())).save(output, Proxies.MODID + ":sided_junction_item_proxy_to_regular");

      this.shapeless(RecipeCategory.REDSTONE, ModItems.FILTERED_ITEM_PROXY.get()).requires(ModItems.ITEM_PROXY.get()).requires(Items.COMPARATOR).group(group(ModBlocks.FILTERED_ITEM_PROXY)).unlockedBy("has_proxy", has(ModItems.ITEM_PROXY.get())).save(output);

      this.shaped(RecipeCategory.REDSTONE, ModItems.MERGER_ITEM_PROXY.get(), 3).define('#', ItemTags.PLANKS).define('F', ItemTags.FENCES).define('H', Items.HOPPER).pattern("#F#").pattern("H H").pattern("#F#").group(group(ModBlocks.MERGER_ITEM_PROXY)).unlockedBy("has_hopper", has(Items.HOPPER)).save(output);

      //FLUID
      this.shaped(RecipeCategory.REDSTONE, ModItems.FLUID_PROXY.get(), 3).define('#', ItemTags.PLANKS).define('F', ItemTags.FENCES).define('B', Items.BUCKET).pattern("#F#").pattern("FBF").pattern("#F#").group(group(ModBlocks.FLUID_PROXY)).unlockedBy("has_bucket", has(Items.BUCKET)).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.SIDED_FLUID_PROXY.get()).requires(ModItems.FLUID_PROXY.get()).group(group(ModBlocks.SIDED_FLUID_PROXY)).unlockedBy("has_proxy", has(ModItems.FLUID_PROXY.get())).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.FLUID_PROXY.get()).requires(ModItems.SIDED_FLUID_PROXY.get()).group(group(ModBlocks.FLUID_PROXY)).unlockedBy("has_proxy", has(ModItems.FLUID_PROXY.get())).save(output, Proxies.MODID + ":sided_fluid_proxy_to_regular");

      this.shapeless(RecipeCategory.REDSTONE, ModItems.NULLSIDED_FLUID_PROXY.get()).requires(ModItems.SIDED_FLUID_PROXY.get()).requires(Tags.Items.ENDER_PEARLS).group(group(ModBlocks.NULLSIDED_FLUID_PROXY)).unlockedBy("has_sided_proxy", has(ModItems.SIDED_FLUID_PROXY.get())).save(output);

      this.shaped(RecipeCategory.REDSTONE, ModItems.JUNCTION_FLUID_PROXY.get(), 6).define('#', ItemTags.PLANKS).define('B', Items.BUCKET).pattern("#B#").pattern("B B").pattern("#B#").group(group(ModBlocks.JUNCTION_FLUID_PROXY)).unlockedBy("has_bucket", has(Items.BUCKET)).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.SIDED_JUNCTION_FLUID_PROXY.get()).requires(ModItems.JUNCTION_FLUID_PROXY.get()).group(group(ModBlocks.SIDED_JUNCTION_FLUID_PROXY)).unlockedBy("has_junction", has(ModItems.JUNCTION_FLUID_PROXY.get())).save(output);
      this.shapeless(RecipeCategory.REDSTONE, ModItems.JUNCTION_FLUID_PROXY.get()).requires(ModItems.SIDED_JUNCTION_FLUID_PROXY.get()).group(group(ModBlocks.JUNCTION_FLUID_PROXY)).unlockedBy("has_junction", has(ModItems.JUNCTION_FLUID_PROXY.get())).save(output, Proxies.MODID + ":sided_junction_fluid_proxy_to_regular");

      this.shapeless(RecipeCategory.REDSTONE, ModItems.FILTERED_FLUID_PROXY.get()).requires(ModItems.FLUID_PROXY.get()).requires(Items.COMPARATOR).group(group(ModBlocks.FILTERED_FLUID_PROXY)).unlockedBy("has_proxy", has(ModItems.FLUID_PROXY.get())).save(output);

      this.shaped(RecipeCategory.REDSTONE, ModItems.MERGER_FLUID_PROXY.get(), 3).define('#', ItemTags.PLANKS).define('F', ItemTags.FENCES).define('B', Items.BUCKET).pattern("#F#").pattern("B B").pattern("#F#").group(group(ModBlocks.MERGER_FLUID_PROXY)).unlockedBy("has_bucket", has(Items.BUCKET)).save(output);

      //ENERGY
      this.shaped(RecipeCategory.REDSTONE, ModItems.ENERGY_PROXY.get(), 3).define('#', ItemTags.PLANKS).define('F', ItemTags.FENCES).define('G', Tags.Items.INGOTS_GOLD).pattern("#F#").pattern("FGF").pattern("#F#").group(group(ModBlocks.ENERGY_PROXY)).unlockedBy("has_gold", has(Tags.Items.INGOTS_GOLD)).save(output);

      this.shaped(RecipeCategory.REDSTONE, ModItems.JUNCTION_ENERGY_PROXY.get(), 6).define('#', ItemTags.PLANKS).define('G', Tags.Items.INGOTS_GOLD).pattern("#G#").pattern("G G").pattern("#G#").group(group(ModBlocks.JUNCTION_ENERGY_PROXY)).unlockedBy("has_gold", has(Tags.Items.INGOTS_GOLD)).save(output);

      this.shaped(RecipeCategory.REDSTONE, ModItems.MERGER_ENERGY_PROXY.get(), 3).define('#', ItemTags.PLANKS).define('F', ItemTags.FENCES).define('G', Tags.Items.INGOTS_GOLD).pattern("#F#").pattern("G G").pattern("#F#").group(group(ModBlocks.MERGER_ENERGY_PROXY)).unlockedBy("has_gold", has(Tags.Items.INGOTS_GOLD)).save(output);
   }

   /** RecipeProvider instances are per-run now; the Runner is what gets registered. */
   public static class Runner extends RecipeProvider.Runner {
      public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
         super(packOutput, registries);
      }

      @Override
      protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
         return new ModRecipeProvider(registries, output);
      }

      @Override
      public String getName() {
         return "Recipes - " + Proxies.MODID;
      }
   }
}
