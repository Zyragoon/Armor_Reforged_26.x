package com.zyra.armor_reforged.datagen;

import com.zyra.armor_reforged.block.ModBlocks;
import com.zyra.armor_reforged.datagen.recipe.AlloySmelterRecipeBuilder;
import com.zyra.armor_reforged.item.ModItems;
import com.zyra.armor_reforged.recipe.custom.AlloySmelterRecipe;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                List<ItemLike> STEEL_SMELTABLES = List.of(ModItems.STEEL_AXE, ModItems.STEEL_CHESTPLATE, ModItems.STEEL_HOE, ModItems.STEEL_PICKAXE,
                        ModItems.STEEL_BOOTS, ModItems.STEEL_HELMET, ModItems.STEEL_LEGGINGS, ModItems.STEEL_SHOVEL, ModItems.STEEL_SPEAR, ModItems.STEEL_SWORD);

                List<ItemLike> OCEANIC = List.of(Items.HEART_OF_THE_SEA);

                oreSmelting(STEEL_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.STEEL_NUGGET, 0.25f,200, "steel");
                oreBlasting(STEEL_SMELTABLES, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.STEEL_NUGGET, 0.25f,100, "steel");


                oreSmelting(OCEANIC, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.OCEANIC_ESSENCE, 0.5f,200,"oceanic");
                oreBlasting(OCEANIC, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.OCEANIC_ESSENCE, 0.5f,100,"oceanic");

                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.STEEL_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_BLOCK);
                nineBlockStorageRecipes(RecipeCategory.MISC, ModItems.OCEANIC_INGOT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.OCEANIC_BLOCK);



                shapeless(RecipeCategory.MISC, ModItems.STEEL_INGOT, 9)
                        .requires(ModBlocks.STEEL_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.STEEL_BLOCK), has(ModBlocks.STEEL_BLOCK))
                        .group("steel")
                        .save(output,"steel_ingots_from_steel_block");

                shapeless(RecipeCategory.MISC, ModItems.STEEL_NUGGET, 9)
                        .requires(ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT), has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);


                shaped(RecipeCategory.MISC,ModItems.STEEL_INGOT,1)
                        .pattern("NNN")
                        .pattern("NNN")
                        .pattern("NNN")
                        .define('N', ModItems.STEEL_NUGGET)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT), has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output, "steel_nuggets_to_steel_ingot");


                shaped(RecipeCategory.COMBAT,ModItems.STEEL_SWORD)
                        .pattern("I")
                        .pattern("I")
                        .pattern("S")
                        .define('I',ModItems.STEEL_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.STEEL_PICKAXE)
                        .pattern("III")
                        .pattern(" S ")
                        .pattern(" S ")
                        .define('I',ModItems.STEEL_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.STEEL_SHOVEL)
                        .pattern("I")
                        .pattern("S")
                        .pattern("S")
                        .define('I',ModItems.STEEL_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.STEEL_AXE)
                        .pattern("II")
                        .pattern("SI")
                        .pattern("S ")
                        .define('I',ModItems.STEEL_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.TOOLS,ModItems.STEEL_HOE)
                        .pattern("II")
                        .pattern("S ")
                        .pattern("S ")
                        .define('I',ModItems.STEEL_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.STEEL_SPEAR)
                        .pattern("  I")
                        .pattern(" S ")
                        .pattern("S  ")
                        .define('I',ModItems.STEEL_INGOT)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.STEEL_HELMET)
                        .pattern("III")
                        .pattern("I I")
                        .define('I',ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.STEEL_CHESTPLATE)
                        .pattern("I I")
                        .pattern("III")
                        .pattern("III")
                        .define('I',ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.STEEL_LEGGINGS)
                        .pattern("III")
                        .pattern("I I")
                        .pattern("I I")
                        .define('I',ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.COMBAT,ModItems.STEEL_BOOTS)
                        .pattern("I I")
                        .pattern("I I")
                        .define('I',ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(ModItems.STEEL_INGOT),has(ModItems.STEEL_INGOT))
                        .group("steel")
                        .save(output);

                shaped(RecipeCategory.MISC,ModItems.IRON_PLATE)
                        .pattern("I")
                        .pattern("I")
                        .define('I',Items.IRON_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT),has(Items.IRON_INGOT))
                        .group("iron")
                        .save(output);


                shaped(RecipeCategory.MISC,ModBlocks.ALLOY_SMELTER)
                        .pattern("III")
                        .pattern("IFI")
                        .pattern("BBB")
                        .define('I',ModItems.IRON_PLATE)
                        .define('F', Blocks.FURNACE)
                        .define('B',Blocks.BRICKS)
                        .unlockedBy(getHasName(ModItems.IRON_PLATE),has(ModItems.IRON_PLATE))
                        .unlockedBy(getHasName(Blocks.FURNACE), has(Blocks.FURNACE))
                        .group("blocks")
                        .save(output,"alloy_smelter");




                shaped(RecipeCategory.MISC,ModItems.OCEANIC_SMITHING_TEMPLATE,2)
                        .pattern("DSD")
                        .pattern("DND")
                        .pattern("DDD")
                        .define('D',Items.DIAMOND)
                        .define('N',Items.NAUTILUS_SHELL)
                        .define('S',ModItems.OCEANIC_SMITHING_TEMPLATE)
                        .unlockedBy(getHasName(ModItems.OCEANIC_SMITHING_TEMPLATE),has(ModItems.OCEANIC_SMITHING_TEMPLATE))
                        .group("misc")
                        .save(output);



                shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.RHODONITE_CRYSTAL_BLOCK)
                        .pattern("RR")
                        .pattern("RR")
                        .define('R',ModItems.RHODONITE_CHUNK)
                        .unlockedBy(getHasName(ModItems.RHODONITE_CHUNK),has(ModItems.RHODONITE_CHUNK))
                        .group("building_blocks")
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS,ModBlocks.JADE_CRYSTAL_BLOCK)
                        .pattern("JJ")
                        .pattern("JJ")
                        .define('J',ModItems.JADE_CHUNK)
                        .unlockedBy(getHasName(ModItems.JADE_CHUNK),has(ModItems.JADE_CHUNK))
                        .group("building_blocks")
                        .save(output);



                SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.OCEANIC_SMITHING_TEMPLATE),
                                Ingredient.of(Items.DIAMOND_HELMET),
                                Ingredient.of(ModItems.OCEANIC_INGOT),
                                RecipeCategory.MISC,
                                ModItems.OCEANIC_HELMET)
                                .unlocks("has_oceanic_template", has(ModItems.OCEANIC_SMITHING_TEMPLATE))
                                .save(output, "oceanic_helmet");

                SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.OCEANIC_SMITHING_TEMPLATE),
                                Ingredient.of(Items.DIAMOND_CHESTPLATE),
                                Ingredient.of(ModItems.OCEANIC_INGOT),
                                RecipeCategory.MISC,
                                ModItems.OCEANIC_CHESTPLATE)
                        .unlocks("has_oceanic_template", has(ModItems.OCEANIC_SMITHING_TEMPLATE))
                        .save(output, "oceanic_chestplate");

                SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.OCEANIC_SMITHING_TEMPLATE),
                                Ingredient.of(Items.DIAMOND_LEGGINGS),
                                Ingredient.of(ModItems.OCEANIC_INGOT),
                                RecipeCategory.MISC,
                                ModItems.OCEANIC_LEGGINGS)
                        .unlocks("has_oceanic_template", has(ModItems.OCEANIC_SMITHING_TEMPLATE))
                        .save(output, "oceanic_leggings");

                SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModItems.OCEANIC_SMITHING_TEMPLATE),
                                Ingredient.of(Items.DIAMOND_BOOTS),
                                Ingredient.of(ModItems.OCEANIC_INGOT),
                                RecipeCategory.MISC,
                                ModItems.OCEANIC_BOOTS)
                        .unlocks("has_oceanic_template", has(ModItems.OCEANIC_SMITHING_TEMPLATE))
                        .save(output, "oceanic_boots");




                AlloySmelterRecipeBuilder.alloySmelterRecipe(RecipeCategory.MISC, Ingredient.of(Items.IRON_INGOT), Ingredient.of(Items.COAL), ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output, "armor_reforged:steel_ingot_from_alloying");


                AlloySmelterRecipeBuilder.alloySmelterRecipe(RecipeCategory.MISC, Ingredient.of(Items.COAL), Ingredient.of(Items.IRON_INGOT), ModItems.STEEL_INGOT)
                        .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                        .save(output, "armor_reforged:steel_ingot_from_alloying_reversed");

                AlloySmelterRecipeBuilder.alloySmelterRecipe(RecipeCategory.MISC, Ingredient.of(ModItems.OCEANIC_ESSENCE), Ingredient.of(ModItems.STEEL_INGOT), ModItems.OCEANIC_INGOT)
                        .unlockedBy(getHasName(ModItems.OCEANIC_ESSENCE), has(ModItems.OCEANIC_ESSENCE))
                        .save(output, "armor_reforged:oceanic_ingot_from_alloying");

                AlloySmelterRecipeBuilder.alloySmelterRecipe(RecipeCategory.MISC, Ingredient.of(ModItems.STEEL_INGOT), Ingredient.of(ModItems.OCEANIC_ESSENCE), ModItems.OCEANIC_INGOT)
                        .unlockedBy(getHasName(ModItems.OCEANIC_ESSENCE), has(ModItems.OCEANIC_ESSENCE))
                        .save(output, "armor_reforged:oceanic_ingot_from_alloying_reversed");


                shapeless(RecipeCategory.MISC, ModItems.FLAWED_RHODONITE)
                        .requires(ModItems.RHODONITE_CHUNK, 9)
                        .unlockedBy(
                                getHasName(ModItems.RHODONITE_CHUNK),
                                has(ModItems.RHODONITE_CHUNK)
                        )
                        .group("gemstone_refinement")
                        .save(output, "flawed_rhodonite_from_chunks");


                shapeless(RecipeCategory.MISC, ModItems.FINE_RHODONITE)
                        .requires(ModItems.FLAWED_RHODONITE, 9)
                        .unlockedBy(getHasName(ModItems.FLAWED_RHODONITE), has(ModItems.FLAWED_RHODONITE))
                        .group("gemstone_refinement")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.FLAWLESS_RHODONITE)
                        .requires(ModItems.FINE_RHODONITE, 9)
                        .unlockedBy(getHasName(ModItems.FINE_RHODONITE), has(ModItems.FINE_RHODONITE))
                        .group("gemstone_refinement")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.PERFECT_RHODONITE)
                        .requires(ModItems.FLAWLESS_RHODONITE, 9)
                        .unlockedBy(getHasName(ModItems.FLAWLESS_RHODONITE), has(ModItems.FLAWLESS_RHODONITE))
                        .group("gemstone_refinement")
                        .save(output);



                shapeless(RecipeCategory.MISC, ModItems.FLAWED_JADE)
                        .requires(ModItems.JADE_CHUNK, 9)
                        .unlockedBy(
                                getHasName(ModItems.JADE_CHUNK),
                                has(ModItems.JADE_CHUNK)
                        )
                        .group("gemstone_refinement")
                        .save(output, "flawed_jade_from_chunks");

                shapeless(RecipeCategory.MISC, ModItems.FINE_JADE)
                        .requires(ModItems.FLAWED_JADE, 9)
                        .unlockedBy(getHasName(ModItems.FLAWED_JADE), has(ModItems.FLAWED_JADE))
                        .group("gemstone_refinement")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.FLAWLESS_JADE)
                        .requires(ModItems.FINE_JADE, 9)
                        .unlockedBy(getHasName(ModItems.FINE_JADE), has(ModItems.FINE_JADE))
                        .group("gemstone_refinement")
                        .save(output);

                shapeless(RecipeCategory.MISC, ModItems.PERFECT_JADE)
                        .requires(ModItems.FLAWLESS_JADE, 9)
                        .unlockedBy(getHasName(ModItems.FLAWLESS_JADE), has(ModItems.FLAWLESS_JADE))
                        .group("gemstone_refinement")
                        .save(output);






            }
        };
    }

    @Override
    public String getName() {
        return "Armor Reforged Recipes";
    }
}
