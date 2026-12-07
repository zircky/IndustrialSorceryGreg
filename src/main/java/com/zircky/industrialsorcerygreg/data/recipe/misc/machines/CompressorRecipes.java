package com.zircky.industrialsorcerygreg.data.recipe.misc.machines;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.dust;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.BCEPellet;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.DehydratedLignite;
import static com.zircky.industrialsorcerygreg.common.data.ISGRecipeTypes.COMPRESSOR_RECIPES;

public class CompressorRecipes {

  public static void init(Consumer<FinishedRecipe> provider) {
    // Migrated from misc/test recipes.
    COMPRESSOR_RECIPES.recipeBuilder("dehydrated_lignite_to_bce_pellet").duration(40).EUt(30)
        .inputDust(DehydratedLignite, 3)
        .outputItems(ChemicalHelper.get(dust, BCEPellet)) // Todo make BCE pellet equivalent to coal as furnace
        // fuel
        .save(provider);
  }
}
