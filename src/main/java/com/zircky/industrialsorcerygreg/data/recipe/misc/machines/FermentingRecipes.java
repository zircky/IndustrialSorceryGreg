package com.zircky.industrialsorcerygreg.data.recipe.misc.machines;

import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.common.data.GTMaterials.FermentedBiomass;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.DepletedGrowthMedium;
import static com.zircky.industrialsorcerygreg.common.data.ISGRecipeTypes.FERMENTING_RECIPES;

public class FermentingRecipes {

  public static void init(Consumer<FinishedRecipe> provider) {
    // Migrated from misc/test recipes.
    FERMENTING_RECIPES.recipeBuilder("depleted_growth_medium_to_fermented_biomass")
        .inputFluids(DepletedGrowthMedium.getFluid(1000))
        .outputFluids(FermentedBiomass.getFluid(1000))
        .EUt(30)
        .duration(100)
        .save(provider);
  }
}
