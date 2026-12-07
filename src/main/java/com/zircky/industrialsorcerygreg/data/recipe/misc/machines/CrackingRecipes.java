package com.zircky.industrialsorcerygreg.data.recipe.misc.machines;

import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.common.data.GTMaterials.*;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.Dimethylformamide;
import static com.zircky.industrialsorcerygreg.common.data.ISGRecipeTypes.CRACKING_RECIPES;

public class CrackingRecipes {

  public static void init(Consumer<FinishedRecipe> provider) {
    // Migrated from misc/test recipes.
    CRACKING_RECIPES.recipeBuilder("hydrogen_dimethylformamide_to_formaldehyde_dimethylamine").duration(40).EUt(120)
        .inputFluids(Hydrogen.getFluid(250))
        .inputFluids(Dimethylformamide.getFluid(750))
        .outputFluids(Formaldehyde.getFluid(120))
        .outputFluids(Dimethylamine.getFluid(160))
        .save(provider);
  }
}
