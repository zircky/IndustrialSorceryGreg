package com.zircky.industrialsorcerygreg.data.recipe.integration.botania;

import appeng.core.definitions.AEItems;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;
import com.zircky.industrialsorcerygreg.common.data.ISGRecipeTypes;
import com.zircky.industrialsorcerygreg.data.recipe.RecipeAddition;
import com.zircky.industrialsorcerygreg.data.recipe.builder.botania.ManaInfusionRecipeBuilder;
import com.zircky.industrialsorcerygreg.data.recipe.builder.botania.RunicAltarRecipeBuilder;
import com.zircky.industrialsorcerygreg.data.recipe.builder.botania.TerrestrialAgglomerationRecipeBuilder;
import com.zircky.industrialsorcerygreg.utils.RLUtils;
import io.github.lounode.extrabotany.common.item.ExtraBotanyItems;
import mythicbotany.register.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import vazkii.botania.common.block.BotaniaBlock;
import vazkii.botania.common.block.BotaniaBlocks;
import vazkii.botania.common.item.BotaniaItems;
import vazkii.botania.common.lib.BotaniaTags;

import java.util.function.Consumer;

import static com.gregtechceu.gtceu.GTCEu.isDev;
import static com.gregtechceu.gtceu.api.GTValues.ULV;
import static com.gregtechceu.gtceu.api.GTValues.VA;
import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.*;
import static com.gregtechceu.gtceu.common.data.GTMaterials.BlackSteel;
import static com.gregtechceu.gtceu.common.data.GTMaterials.Diamond;
import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.CUTTER_RECIPES;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.*;

public class BotaniaRecipe {

  public static void init(Consumer<FinishedRecipe> provider) {
    ManaInfusionRecipe(provider, "manasteel", Ingredient.of(ChemicalHelper.getItem(ingot, BlackSteel)),
        new ItemStack(ChemicalHelper.getItem(ingot, Manasteel)), 3000, null, null);
    ManaInfusionRecipe(provider, "manasteel_block", Ingredient.of(ChemicalHelper.getItem(block, BlackSteel)),
        new ItemStack(ChemicalHelper.getItem(block, Manasteel)), 27000, null, null);
    ManaInfusionRecipe(provider, "mana_pearl", Ingredient.of(new ItemStack(AEItems.FLUIX_PEARL)),
        new ItemStack(BotaniaItems.manaPearl), 6000, null, null);
    // ManaInfusionRecipe(provider, "mana_string", Ingredient.of(ItemsRegistry.MAGE_FIBER.asItem()), new
    // ItemStack(BotaniaItems.manaString), 1250, null, null);

    if (isDev()) {
      ManaInfusionRecipe(provider, "mana_diamond_gem_exquisite", Ingredient.of(ChemicalHelper.getItem(gemExquisite, Diamond)),
          new ItemStack(ChemicalHelper.getItem(gemExquisite, ManaDiamond)), 160000, null, null);
      ManaInfusionRecipe(provider, "mana_diamond_gem_flawless", Ingredient.of(ChemicalHelper.getItem(gemFlawless, Diamond)),
          new ItemStack(ChemicalHelper.getItem(gemFlawless, ManaDiamond)), 80000, null, null);
      ManaInfusionRecipe(provider, "mana_diamond_gem", Ingredient.of(ChemicalHelper.getItem(gem, Diamond)),
          new ItemStack(ChemicalHelper.getItem(gem, ManaDiamond)), 40000, null, null);
      ManaInfusionRecipe(provider, "mana_diamond_gem_flawed", Ingredient.of(ChemicalHelper.getItem(gemFlawed, Diamond)),
          new ItemStack(ChemicalHelper.getItem(gemFlawed, ManaDiamond)), 20000, null, null);
    }
    if (com.gregtechceu.gtceu.config.ConfigHolder.INSTANCE.recipes.generateLowQualityGems) {
      ManaInfusionRecipe(provider, "mana_diamond_gem_chipped", Ingredient.of(ChemicalHelper.getItem(gemChipped, Diamond)),
          new ItemStack(ChemicalHelper.getItem(gemChipped, ManaDiamond)), 10000, null, null);
    }


    RunicAltarRecipe(provider, "runerock_block", 1000000, new ItemStack(ChemicalHelper.getItem(ingot, Runerock), 1),
        false,
        new Ingredient[]{Ingredient.of(BotaniaItems.runeEarth), Ingredient.of(BotaniaItems.runeAir),
            Ingredient.of(BotaniaItems.runeFire), Ingredient.of(BotaniaItems.runeWater),
            Ingredient.of(BotaniaItems.runeSpring), Ingredient.of(BotaniaItems.runeSummer),
            Ingredient.of(BotaniaItems.runeAutumn), Ingredient.of(BotaniaItems.runeWinter),
            Ingredient.of(BotaniaItems.runeMana), Ingredient.of(BotaniaItems.runeLust),
            Ingredient.of(BotaniaItems.runeGluttony), Ingredient.of(BotaniaItems.runeGreed),
            Ingredient.of(BotaniaItems.runeSloth), Ingredient.of(BotaniaItems.runeWrath),
            Ingredient.of(BotaniaItems.runeEnvy), Ingredient.of(BotaniaItems.runePride)});
    RunicAltarRecipe(provider, "runerock_block_plas", 1000000,
        new ItemStack(ChemicalHelper.getItem(ingot, Runerock), 4), false,
        new Ingredient[]{Ingredient.of(ModItems.asgardRune), Ingredient.of(ModItems.vanaheimRune),
            Ingredient.of(ModItems.alfheimRune), Ingredient.of(ModItems.midgardRune),
            Ingredient.of(ModItems.joetunheimRune), Ingredient.of(ModItems.muspelheimRune),
            Ingredient.of(ModItems.niflheimRune), Ingredient.of(ModItems.nidavellirRune),
            Ingredient.of(ModItems.helheimRune)});

    TAgglomerationRecipe(provider, "gaiasteel_ingot", 2500000, new ItemStack(ChemicalHelper.getItem(ingot, Gaiasteel), 3),
        new Ingredient[]{Ingredient.of(ModItems.asgardRune), Ingredient.of(ModItems.vanaheimRune),
            Ingredient.of(ModItems.alfheimRune), Ingredient.of(ChemicalHelper.getItem(ingot, Alfsteel)),
            Ingredient.of(ChemicalHelper.getItem(ingot, Runerock)), Ingredient.of(ModItems.midgardRune),
            Ingredient.of(ModItems.joetunheimRune), Ingredient.of(ModItems.muspelheimRune),
            Ingredient.of(ChemicalHelper.getItem(ingot, Alfsteel)), Ingredient.of(ChemicalHelper.getItem(ingot, Runerock)),
            Ingredient.of(ModItems.niflheimRune), Ingredient.of(ModItems.nidavellirRune),
            Ingredient.of(ModItems.helheimRune), Ingredient.of(ChemicalHelper.getItem(ingot, Alfsteel)),
            Ingredient.of(ChemicalHelper.getItem(ingot, Runerock))});
    TAgglomerationRecipe(provider, "gaia_ingot", 5000000, new ItemStack(ChemicalHelper.getItem(ingot, Gaia), 2),
        new Ingredient[]{Ingredient.of(ChemicalHelper.getItem(ingot, Gaiasteel)), Ingredient.of(BotaniaItems.lifeEssence), Ingredient.of(ChemicalHelper.getItem(ingot, Gaiasteel)), Ingredient.of(BotaniaItems.lifeEssence)});

    TAgglomerationRecipe(provider, "alfsteel_ingot", 1500000, new ItemStack(ChemicalHelper.getItem(ingot, Alfsteel)),
        new Ingredient[]{Ingredient.of(BotaniaItems.elementium), Ingredient.of(BotaniaItems.pixieDust), Ingredient.of(BotaniaItems.dragonstone)});

    VanillaRecipeHelper.addShapedRecipe(provider, "manasteel_shears", new ItemStack(BotaniaItems.manasteelShears), "PSP", "hRf", "TdT",
        'P', new MaterialEntry(TagPrefix.plate, Manasteel),
        'S', new MaterialEntry(TagPrefix.screw, Manasteel),
        'R', new MaterialEntry(TagPrefix.ring, Manasteel),
        'T', BotaniaItems.livingwoodTwig);

    VanillaRecipeHelper.addShapedRecipe(provider, "elementium_shears", new ItemStack(BotaniaItems.elementiumShears), "PSP", "hRf", "TdT",
        'P', new MaterialEntry(TagPrefix.plate, Elementium),
        'S', new MaterialEntry(TagPrefix.screw, Elementium),
        'R', new MaterialEntry(TagPrefix.ring, Elementium),
        'T', BotaniaItems.dreamwoodTwig);


    RecipeAddition.createShovelRecipe(provider, "manasteel_shovel", new ItemStack(BotaniaItems.manasteelShovel), Manasteel, new ItemStack(BotaniaItems.livingwoodTwig));
    RecipeAddition.createPickaxeRecipe(provider, "manasteel_pickaxe", new ItemStack(BotaniaItems.manasteelPick), Manasteel, new ItemStack(BotaniaItems.livingwoodTwig));
    RecipeAddition.createAxeRecipe(provider, "manasteel_axe", new ItemStack(BotaniaItems.manasteelAxe), Manasteel, new ItemStack(BotaniaItems.livingwoodTwig));
    RecipeAddition.createSwordRecipe(provider, "manasteel_sword", new ItemStack(BotaniaItems.manasteelSword), Manasteel, new ItemStack(BotaniaItems.livingwoodTwig));
    RecipeAddition.createHoeRecipe(provider, "manasteel_hoe", new ItemStack(BotaniaItems.manasteelHoe), Manasteel, new ItemStack(BotaniaItems.livingwoodTwig));

    RecipeAddition.createHelmetRecipe(provider, "manasteel_helmet", new ItemStack(BotaniaItems.manasteelHelm), Manasteel);
    RecipeAddition.createChestplateRecipe(provider, "manasteel_chestplate", new ItemStack(BotaniaItems.manasteelChest), Manasteel);
    RecipeAddition.createLeggingsRecipe(provider, "manasteel_leggings", new ItemStack(BotaniaItems.manasteelLegs), Manasteel);
    RecipeAddition.createBootsRecipe(provider, "manasteel_boots", new ItemStack(BotaniaItems.manasteelBoots), Manasteel);

    RecipeAddition.createSwordRecipe(provider, "terra_sword", new ItemStack(BotaniaItems.terraSword), Terrasteel, new ItemStack(BotaniaItems.livingwoodTwig));
    RecipeAddition.createAxeRecipe(provider, "terra_axe", new ItemStack(BotaniaItems.terraAxe), Terrasteel, new ItemStack(BotaniaItems.livingwoodTwig));

    VanillaRecipeHelper.addShapedRecipe(provider, true, "terrasteel_helmet",
        new ItemStack(BotaniaItems.terrasteelHelm),
        "LRL", "PHP", "PhP",
        'P', new MaterialEntry(TagPrefix.plate, Terrasteel),
        'H', new ItemStack(BotaniaItems.manasteelHelm),
        'L', new MaterialEntry(TagPrefix.rod, Livingwood),
        'R', new ItemStack(BotaniaItems.runeSpring));

    VanillaRecipeHelper.addShapedRecipe(provider, true, "terrasteel_chestplate",
        new ItemStack(BotaniaItems.terrasteelChest),
        "LRL", "PHP", "PhP",
        'P', new MaterialEntry(TagPrefix.plate, Terrasteel),
        'H', new ItemStack(BotaniaItems.manasteelChest),
        'L', new MaterialEntry(TagPrefix.rod, Livingwood),
        'R', new ItemStack(BotaniaItems.runeSummer));

    VanillaRecipeHelper.addShapedRecipe(provider, true, "terrasteel_leggings",
        new ItemStack(BotaniaItems.terrasteelLegs),
        "LRL", "PHP", "PhP",
        'P', new MaterialEntry(TagPrefix.plate, Terrasteel),
        'H', new ItemStack(BotaniaItems.terrasteelLegs),
        'L', new MaterialEntry(TagPrefix.rod, Livingwood),
        'R', new ItemStack(BotaniaItems.runeAutumn));

    VanillaRecipeHelper.addShapedRecipe(provider, true, "terrasteel_boots",
        new ItemStack(BotaniaItems.terrasteelBoots),
        "LRL", "PHP", "PhP",
        'P', new MaterialEntry(TagPrefix.plate, Terrasteel),
        'H', new ItemStack(BotaniaItems.manasteelBoots),
        'L', new MaterialEntry(TagPrefix.rod, Livingwood),
        'R', new ItemStack(BotaniaItems.runeWinter));

    VanillaRecipeHelper.addShapedRecipe(provider, "livingwood_planks_slab_saw", new ItemStack(BotaniaBlocks.livingwoodSlab, 2),
        "sS", 'S', BotaniaBlocks.livingwood);


    CUTTER_RECIPES.recipeBuilder("livingwood_planks_slab")
        .inputItems(BotaniaBlocks.livingwood)
        .outputItems(new ItemStack(BotaniaBlocks.livingwoodSlab, 2))
        .duration(200).EUt(VA[ULV])
        .addMaterialInfo(true)
        .save(provider);

    VanillaRecipeHelper.addShapedRecipe(provider, "dreamwood_planks_slab_saw", new ItemStack(BotaniaBlocks.dreamwoodSlab, 2),
        "sS", 'S', BotaniaBlocks.dreamwood);

    CUTTER_RECIPES.recipeBuilder("dreamwood_planks_slab")
        .inputItems(BotaniaBlocks.dreamwood)
        .outputItems(new ItemStack(BotaniaBlocks.dreamwoodSlab, 2))
        .duration(200).EUt(VA[ULV])
        .addMaterialInfo(true)
        .save(provider);

    recipeSlabs(provider, "botania/livingrock", new ItemStack(BotaniaBlocks.livingrockSlab, 2), new ItemStack(BotaniaBlocks.livingrock));
    recipeSlabs(provider, "botania/polished_livingrock", new ItemStack(BotaniaBlocks.livingrockPolishedSlab, 2), new ItemStack(BotaniaBlocks.livingrockPolished));
    recipeSlabs(provider, "botania/livingrock_bricks", new ItemStack(BotaniaBlocks.livingrockBrickSlab, 2), new ItemStack(BotaniaBlocks.livingrockBrick));
    recipeSlabs(provider, "botania/mossy_livingrock_bricks", new ItemStack(BotaniaBlocks.livingrockBrickMossySlab, 2), new ItemStack(BotaniaBlocks.livingrockBrickMossy));
    recipeSlabs(provider, "botania/stripped_livingwood", new ItemStack(BotaniaBlocks.livingwoodStrippedSlab, 2), new ItemStack(BotaniaBlocks.livingwoodStripped));
    recipeSlabs(provider, "botania/livingwood", new ItemStack(BotaniaBlocks.livingwoodSlab, 2), new ItemStack(BotaniaBlocks.livingwood));
    recipeSlabs(provider, "botania/stripped_dreamwood", new ItemStack(BotaniaBlocks.dreamwoodStrippedSlab, 2), new ItemStack(BotaniaBlocks.dreamwoodStripped));
    recipeSlabs(provider, "botania/dreamwood", new ItemStack(BotaniaBlocks.dreamwoodSlab, 2), new ItemStack(BotaniaBlocks.dreamwood));
    recipeSlabs(provider, "botania/corporea", new ItemStack(BotaniaBlocks.corporeaSlab, 2), new ItemStack(BotaniaBlocks.corporeaBlock));
    recipeSlabs(provider, "botania/corporea_brick", new ItemStack(BotaniaBlocks.corporeaBrickSlab, 2), new ItemStack(BotaniaBlocks.corporeaBrick));
    recipeSlabs(provider, "botania/shimmerrock", new ItemStack(BotaniaBlocks.shimmerrockSlab, 2), new ItemStack(BotaniaBlocks.shimmerrock));
    recipeSlabs(provider, "botania/shimmerwood_planks", new ItemStack(BotaniaBlocks.shimmerwoodPlankSlab, 2), new ItemStack(BotaniaBlocks.shimmerwoodPlanks));
    recipeSlabs(provider, "botania/dark_quartz", new ItemStack(BotaniaBlocks.darkQuartzSlab, 2), new ItemStack(BotaniaBlocks.darkQuartz));
    recipeSlabs(provider, "botania/mana_quartz", new ItemStack(BotaniaBlocks.manaQuartzSlab, 2), new ItemStack(BotaniaBlocks.manaQuartz));
    recipeSlabs(provider, "botania/blaze_quartz", new ItemStack(BotaniaBlocks.blazeQuartzSlab, 2), new ItemStack(BotaniaBlocks.blazeQuartz));
    recipeSlabs(provider, "botania/lavender_quartz", new ItemStack(BotaniaBlocks.lavenderQuartzSlab, 2), new ItemStack(BotaniaBlocks.lavenderQuartz));
    recipeSlabs(provider, "botania/red_quartz", new ItemStack(BotaniaBlocks.redQuartzSlab, 2), new ItemStack(BotaniaBlocks.redQuartz));
    recipeSlabs(provider, "botania/elf_quartz", new ItemStack(BotaniaBlocks.elfQuartzSlab, 2), new ItemStack(BotaniaBlocks.elfQuartz));
    recipeSlabs(provider, "botania/sunny_quartz", new ItemStack(BotaniaBlocks.sunnyQuartzSlab, 2), new ItemStack(BotaniaBlocks.sunnyQuartz));
    recipeSlabs(provider, "botania/metamorphic_forest_stone", new ItemStack(BotaniaBlocks.biomeStoneForestSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneForest));
    recipeSlabs(provider, "botania/metamorphic_forest_bricks", new ItemStack(BotaniaBlocks.biomeBrickForestSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickForest));
    recipeSlabs(provider, "botania/metamorphic_forest_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneForestSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneForest));
    recipeSlabs(provider, "botania/metamorphic_plains_stone", new ItemStack(BotaniaBlocks.biomeStonePlainsSlab, 2), new ItemStack(BotaniaBlocks.biomeStonePlains));
    recipeSlabs(provider, "botania/metamorphic_plains_bricks", new ItemStack(BotaniaBlocks.biomeBrickPlainsSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickPlains));
    recipeSlabs(provider, "botania/metamorphic_plains_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestonePlainsSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestonePlains));
    recipeSlabs(provider, "botania/metamorphic_mountain_stone", new ItemStack(BotaniaBlocks.biomeStoneMountainSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneMountain));
    recipeSlabs(provider, "botania/metamorphic_mountain_bricks", new ItemStack(BotaniaBlocks.biomeBrickMountainSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickMountain));
    recipeSlabs(provider, "botania/metamorphic_mountain_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneMountainSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneMountain));
    recipeSlabs(provider, "botania/metamorphic_fungal_stone", new ItemStack(BotaniaBlocks.biomeStoneFungalSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneFungal));
    recipeSlabs(provider, "botania/metamorphic_fungal_bricks", new ItemStack(BotaniaBlocks.biomeBrickFungalSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickFungal));
    recipeSlabs(provider, "botania/metamorphic_fungal_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneFungalSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneFungal));
    recipeSlabs(provider, "botania/metamorphic_swamp_stone", new ItemStack(BotaniaBlocks.biomeStoneSwampSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneSwamp));
    recipeSlabs(provider, "botania/metamorphic_swamp_bricks", new ItemStack(BotaniaBlocks.biomeBrickSwampSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickSwamp));
    recipeSlabs(provider, "botania/metamorphic_swamp_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneSwampSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneSwamp));
    recipeSlabs(provider, "botania/metamorphic_desert_stone", new ItemStack(BotaniaBlocks.biomeStoneDesertSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneDesert));
    recipeSlabs(provider, "botania/metamorphic_desert_bricks", new ItemStack(BotaniaBlocks.biomeBrickDesertSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickDesert));
    recipeSlabs(provider, "botania/metamorphic_desert_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneDesertSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneDesert));
    recipeSlabs(provider, "botania/metamorphic_taiga_stone", new ItemStack(BotaniaBlocks.biomeStoneTaigaSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneTaiga));
    recipeSlabs(provider, "botania/metamorphic_taiga_bricks", new ItemStack(BotaniaBlocks.biomeBrickTaigaSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickTaiga));
    recipeSlabs(provider, "botania/metamorphic_taiga_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneTaigaSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneTaiga));
    recipeSlabs(provider, "botania/metamorphic_mesa_stone", new ItemStack(BotaniaBlocks.biomeStoneMesaSlab, 2), new ItemStack(BotaniaBlocks.biomeStoneMesa));
    recipeSlabs(provider, "botania/metamorphic_mesa_bricks", new ItemStack(BotaniaBlocks.biomeBrickMesaSlab, 2), new ItemStack(BotaniaBlocks.biomeBrickMesa));
    recipeSlabs(provider, "botania/metamorphic_mesa_cobblestone", new ItemStack(BotaniaBlocks.biomeCobblestoneMesaSlab, 2), new ItemStack(BotaniaBlocks.biomeCobblestoneMesa));
    recipeSlabs(provider, "botania/white_pavement", new ItemStack(BotaniaBlocks.whitePavementSlab, 2), new ItemStack(BotaniaBlocks.whitePavement));
    recipeSlabs(provider, "botania/black_pavement", new ItemStack(BotaniaBlocks.blackPavementSlab, 2), new ItemStack(BotaniaBlocks.blackPavement));
    recipeSlabs(provider, "botania/blue_pavement", new ItemStack(BotaniaBlocks.bluePavementSlab, 2), new ItemStack(BotaniaBlocks.bluePavement));
    recipeSlabs(provider, "botania/yellow_pavement", new ItemStack(BotaniaBlocks.yellowPavementSlab, 2), new ItemStack(BotaniaBlocks.yellowPavement));
    recipeSlabs(provider, "botania/red_pavement", new ItemStack(BotaniaBlocks.redPavementSlab, 2), new ItemStack(BotaniaBlocks.redPavement));
    recipeSlabs(provider, "botania/green_pavement", new ItemStack(BotaniaBlocks.greenPavementSlab, 2), new ItemStack(BotaniaBlocks.greenPavement));

    RecipeAddition.createShovelRecipe(provider, "elementium_shovel", new ItemStack(BotaniaItems.elementiumShovel), Elementium, new ItemStack(BotaniaItems.dreamwoodTwig));
    RecipeAddition.createPickaxeRecipe(provider, "elementium_pickaxe", new ItemStack(BotaniaItems.elementiumPick), Elementium, new ItemStack(BotaniaItems.dreamwoodTwig));
    RecipeAddition.createAxeRecipe(provider, "elementium_axe", new ItemStack(BotaniaItems.elementiumAxe), Elementium, new ItemStack(BotaniaItems.dreamwoodTwig));
    RecipeAddition.createSwordRecipe(provider, "elementium_sword", new ItemStack(BotaniaItems.elementiumSword), Elementium, new ItemStack(BotaniaItems.dreamwoodTwig));
    RecipeAddition.createHoeRecipe(provider, "elementium_hoe", new ItemStack(BotaniaItems.elementiumHoe), Elementium, new ItemStack(BotaniaItems.dreamwoodTwig));

    RecipeAddition.createHelmetRecipe(provider, "elementium_helmet", new ItemStack(BotaniaItems.elementiumHelm), Elementium);
    RecipeAddition.createChestplateRecipe(provider, "elementium_chestplate", new ItemStack(BotaniaItems.elementiumChest), Elementium);
    RecipeAddition.createLeggingsRecipe(provider, "elementium_leggings", new ItemStack(BotaniaItems.elementiumLegs), Elementium);
    RecipeAddition.createBootsRecipe(provider, "elementium_boots", new ItemStack(BotaniaItems.elementiumBoots), Elementium);

    RecipeAddition.createHelmetRecipe(provider, "goblin_slayer_boots", new ItemStack(ExtraBotanyItems.goblinSlayerHelmet), Photonium);
    RecipeAddition.createChestplateRecipe(provider, "goblin_slayer_chestplate", new ItemStack(ExtraBotanyItems.goblinSlayerChestplate), Photonium);
    RecipeAddition.createLeggingsRecipe(provider, "goblin_slayer_leggings", new ItemStack(ExtraBotanyItems.goblinSlayerLeggings), Photonium);
    RecipeAddition.createBootsRecipe(provider, "goblin_slayer_boots", new ItemStack(ExtraBotanyItems.goblinSlayerBoots), Photonium);

    RecipeAddition.createHelmetRecipe(provider, "shadow_warrior_helmet", new ItemStack(ExtraBotanyItems.shadowWarriorHelmet), Shadowium);
    RecipeAddition.createChestplateRecipe(provider, "shadow_warrior_chestplate", new ItemStack(ExtraBotanyItems.shadowWarriorChestplate), Shadowium);
    RecipeAddition.createLeggingsRecipe(provider, "shadow_warrior_leggings", new ItemStack(ExtraBotanyItems.shadowWarriorLeggings), Shadowium);
    RecipeAddition.createBootsRecipe(provider, "shadow_warrior_boots", new ItemStack(ExtraBotanyItems.shadowWarriorBoots), Shadowium);

    for (DyeColor color : DyeColor.values()) {
      exractorPetal(provider, color);
    }

  }

  private static void ManaInfusionRecipe(
      Consumer<FinishedRecipe> provider,
      String id,
      Ingredient input,
      ItemStack output,
      int mana,
      Block customCatalyst,
      String group) {
    ManaInfusionRecipeBuilder.builder(id)
        .input(input)
        .output(output)
        .mana(mana)
        .group(group)
        .customCatalyst(customCatalyst)
        .save(provider);
  }

  private static void RunicAltarRecipe(
      Consumer<FinishedRecipe> provider,
      String id,
      int mana,
      ItemStack output,
      Boolean setHeadRecipe,
      Ingredient[] input) {
    var build = RunicAltarRecipeBuilder.builder(id);
    build
        .output(output)
        .mana(mana)
        .setHeadRecipe(setHeadRecipe);
    for (Ingredient ingredient : input) build.addIngredient(ingredient);
    build.save(provider);
  }

  private static void TAgglomerationRecipe(
      Consumer<FinishedRecipe> provider,
      String id,
      int mana,
      ItemStack output,
      Ingredient[] input) {
    var build = TerrestrialAgglomerationRecipeBuilder.builder(id);
    build
        .output(output)
        .mana(mana);
    for (Ingredient ingredient : input) build.addIngredient(ingredient);
    build.save(provider);
  }

  private static void exractorPetal(Consumer<FinishedRecipe> provider, DyeColor color) {
    String colorName = color.getName();
    ISGRecipeTypes.EXTRACTOR_RECIPES.recipeBuilder(colorName + "_mystical_flower_from_petal").duration(10).EUt(8)
        .inputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_mystical_flower"))))
        .outputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_petal"))), 2)
        .save(provider);

    ISGRecipeTypes.EXTRACTOR_RECIPES.recipeBuilder(colorName + "_bouble_flower_from_petal").duration(10).EUt(8)
        .inputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_double_flower"))))
        .outputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_petal"))), 4)
        .save(provider);

    ISGRecipeTypes.EXTRACTOR_RECIPES.recipeBuilder(colorName + "_petal_block_from_petal").duration(10).EUt(8)
        .inputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_petal_block"))))
        .outputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_petal"))), 4)
        .save(provider);

    ISGRecipeTypes.COMPRESSOR_RECIPES.recipeBuilder(colorName + "_petal_from_petal_block").duration(10).EUt(8)
        .inputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_petal"))), 9)
        .outputItems(new ItemStack(BuiltInRegistries.ITEM.get(RLUtils.botania(colorName + "_petal_block"))))
        .save(provider);

    ISGRecipeTypes.EXTRACTOR_RECIPES.recipeBuilder(colorName + "_petal_from_dye").duration(10).EUt(8)
        .inputItems(BotaniaTags.Items.getPetalTag(color))
        .outputItems(new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(colorName + "_dye"))))
        .save(provider);
  }


  private static void recipeSlabs(Consumer<FinishedRecipe> provider, String regName, ItemStack output, ItemStack input) {
    VanillaRecipeHelper.addShapedRecipe(provider, regName + "_slab_saw", output,
        "sS",
        'S', input);

    CUTTER_RECIPES.recipeBuilder(regName + "_slab")
        .inputItems(input)
        .outputItems(output)
        .duration(200).EUt(VA[ULV])
        .addMaterialInfo(true)
        .save(provider);
  }
  private static void recipeSlabs(Consumer<FinishedRecipe> provider, String regName, ItemStack output, MaterialEntry input) {
    VanillaRecipeHelper.addShapedRecipe(provider, regName + "_slab_saw", output,
        "sS",
        'S', input);

    CUTTER_RECIPES.recipeBuilder(regName + "_slab")
        .inputItems(input)
        .outputItems(output)
        .duration(200).EUt(VA[ULV])
        .addMaterialInfo(true)
        .save(provider);
  }
}