package com.zircky.industrialsorcerygreg.data.recipe.misc.machines;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import net.minecraft.data.recipes.FinishedRecipe;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.dust;
import static com.gregtechceu.gtceu.common.data.GTMaterials.Acetone;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.DryGrapheneGel;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.GrapheneGelSuspension;
import static com.zircky.industrialsorcerygreg.common.data.ISGRecipeTypes.AUTOCLAVE_RECIPES;

public class AutoclaveRecipes {

  public static void init(Consumer<FinishedRecipe> provider) {
    // Migrated from misc/test recipes.
    AUTOCLAVE_RECIPES.recipeBuilder("graphene_gel_suspension_acetone_to_dry_graphene_gel").duration(260).EUt(480)
        .inputDust(GrapheneGelSuspension)
        .inputFluids(Acetone.getFluid(100))
        .outputItems(ChemicalHelper.get(dust, DryGrapheneGel))
        .save(provider);

    // TODO migrated disabled: unresolved old test symbol `STERILIZED_PETRI_DISH`.
    // AUTOCLAVE_RECIPES.recipeBuilder("petri_dish_ethanol100_to_sterilized_petri_dish")
    // .inputItems(PETRI_DISH.asStack())
    // .inputFluids(Ethanol100.getFluid(100))
    // .outputItems(STERILIZED_PETRI_DISH.asStack())
    // .EUt(7680)
    // .duration(25)
    // .save(provider);
    //
  }
}
