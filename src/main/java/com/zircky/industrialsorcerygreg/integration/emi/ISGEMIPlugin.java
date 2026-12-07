package com.zircky.industrialsorcerygreg.integration.emi;

import com.gregtechceu.gtceu.config.ConfigHolder;
import com.gregtechceu.gtceu.integration.recipeviewer.emi.GTOreProcessingEmiCategory;
import com.gregtechceu.gtceu.integration.recipeviewer.emi.MultiblockInfoEmiCategory;
import com.zircky.industrialsorcerygreg.api.machine.multiblock.TieredMultiblockRegistry;
import com.zircky.industrialsorcerygreg.integration.emi.materialtree.ISGFormResolver;
import com.zircky.industrialsorcerygreg.integration.emi.materialtree.ISGMaterialAccess;
import com.zircky.industrialsorcerygreg.integration.emi.materialtree.MaterialTreeCategory;
import com.zircky.industrialsorcerygreg.integration.emi.materialtree.MaterialTreeRecipeFactory;
import com.zircky.industrialsorcerygreg.integration.emi.multiblock.TieredMultiblockInfoRecipe;
import com.zircky.industrialsorcerygreg.integration.emi.oreprocessing.ISGOreProcessingEmiCategory;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiInitRegistry;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.jemi.JemiCategory;
import mezz.jei.library.plugins.jei.tags.TagInfoRecipeCategory;

@EmiEntrypoint
public class ISGEMIPlugin implements EmiPlugin {

  @Override
  public void register(final EmiRegistry registry) {
    TieredMultiblockRegistry.getStructures().forEach((definition, structure) -> {
      if (!definition.isRenderXEIPreview()) return;
      registry.removeRecipes(recipe -> recipe instanceof MultiblockInfoEmiCategory.MultiblockInfoEmiWrapper &&
          definition.getId().withPrefix("/multi_info/").equals(recipe.getId()));
      registry.addRecipe(new TieredMultiblockInfoRecipe(definition, structure));
    });
    // JEMI 1.1.24 passes null recipe slots to extras required by JEI tag pages.
    registry.removeRecipes(recipe -> recipe.getCategory() instanceof JemiCategory jemiCategory &&
        jemiCategory.category instanceof TagInfoRecipeCategory<?, ?>);

    final MaterialTreeCategory category = new MaterialTreeCategory();

    registry.addCategory(category);
    registry.addWorkstation(category, category.icon());

    registry.removeRecipes(recipe -> recipe.getCategory() == GTOreProcessingEmiCategory.CATEGORY);

    if (!ConfigHolder.INSTANCE.compat.hideOreProcessingDiagrams)
      registry.addCategory(ISGOreProcessingEmiCategory.CATEGORY);

    if (!ConfigHolder.INSTANCE.compat.hideOreProcessingDiagrams)
      ISGOreProcessingEmiCategory.registerDisplays(registry);

    if (!ConfigHolder.INSTANCE.compat.hideOreProcessingDiagrams)
      ISGOreProcessingEmiCategory.registerWorkStations(registry);

    final MaterialTreeRecipeFactory factory = new MaterialTreeRecipeFactory(
        category,
        new ISGMaterialAccess(),
        new ISGFormResolver());

    factory.createAll().forEach(registry::addRecipe);
  }

  @Override
  public void initialize(EmiInitRegistry registry) {
    EmiPlugin.super.initialize(registry);
  }
}
