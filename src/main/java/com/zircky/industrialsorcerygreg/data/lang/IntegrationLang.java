package com.zircky.industrialsorcerygreg.data.lang;

import com.tterrag.registrate.providers.RegistrateLangProvider;
import com.zircky.industrialsorcerygreg.ISGCore;

public class IntegrationLang {

  public static void init(RegistrateLangProvider provider) {
    initRecipeViewerLang(provider);
  }

  private static void initRecipeViewerLang(RegistrateLangProvider provider) {
    provider.add(ISGCore.MODID + ".emi.multiblock.select_tier",
        "Structure tier: %s (click: next, right-click: previous)");
    provider.add(ISGCore.MODID + ".emi.category.material_tree", "Material Tree");
    provider.add(ISGCore.MODID + ".emi.category.naquadah_production_lines", "Naquadah Production Lines");
  }
}
