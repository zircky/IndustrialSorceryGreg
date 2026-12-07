package com.zircky.industrialsorcerygreg.common.data;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.*;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKey;
import com.gregtechceu.gtceu.api.fluids.store.FluidStorageKeys;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.zircky.industrialsorcerygreg.api.data.material.ISGMaterialFlags;

import static com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags.*;
import static com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey.BLAST;
import static com.gregtechceu.gtceu.common.data.GTMaterials.*;
import static com.zircky.industrialsorcerygreg.api.data.material.ISGMaterialFlags.*;
import static com.zircky.industrialsorcerygreg.common.data.ISGMaterials.*;

public class ISGModifyMaterials {

  public static void init() {
    GTMaterials.Hafnium.addFlags(GENERATE_PLATE, GENERATE_FOIL, GENERATE_DENSE, GENERATE_ROD, GENERATE_LONG_ROD, GENERATE_BOLT_SCREW, GENERATE_RING, GENERATE_ROUND, GENERATE_SPRING, GENERATE_SPRING_SMALL, GENERATE_GEAR, GENERATE_SMALL_GEAR, GENERATE_ROTOR, GENERATE_FRAME, GENERATE_FINE_WIRE);
    GTMaterials.Zirconium.addFlags(GENERATE_PLATE, GENERATE_FOIL, GENERATE_DENSE, GENERATE_ROD, GENERATE_LONG_ROD, GENERATE_BOLT_SCREW, GENERATE_RING, GENERATE_ROUND, GENERATE_SPRING, GENERATE_SPRING_SMALL, GENERATE_GEAR, GENERATE_SMALL_GEAR, GENERATE_ROTOR, GENERATE_FRAME, GENERATE_FINE_WIRE);
    GTMaterials.Strontium.addFlags(GENERATE_PLATE, GENERATE_FOIL, GENERATE_DENSE, GENERATE_ROD, GENERATE_LONG_ROD, GENERATE_BOLT_SCREW, GENERATE_RING, GENERATE_ROUND, GENERATE_SPRING, GENERATE_SPRING_SMALL, GENERATE_GEAR, GENERATE_SMALL_GEAR, GENERATE_ROTOR, GENERATE_FRAME, GENERATE_FINE_WIRE);

    GTMaterials.Platinum.addFlags(NO_SMELTING, NO_ORE_SMELTING, GENERATE_MILLED, GENERATE_CATALYST);
    GTMaterials.Platinum.setProperty(BLAST, new BlastProperty(1810, BlastProperty.GasTier.MID, 480, 820, 120, 110));

    Iron.addFlags(GENERATE_FINE_WIRE, GENERATE_NANITES, GENERATE_DOUBLE_INGOT, GENERATE_TRIPLE_INGOT, GENERATE_QUADRUPLE_INGOT, GENERATE_QUINTUPLE_INGOT, GENERATE_TRIPLE_PLATE, GENERATE_QUADRUPLE_PLATE, GENERATE_QUINTUPLE_PLATE);
    GTMaterials.Aluminium.addFlags(GENERATE_DOUBLE_INGOT, GENERATE_TRIPLE_INGOT, GENERATE_QUADRUPLE_INGOT, GENERATE_QUINTUPLE_INGOT, GENERATE_TRIPLE_PLATE, GENERATE_QUADRUPLE_PLATE, GENERATE_QUINTUPLE_PLATE, GENERATE_FOIL);
    GTMaterials.Steel.addFlags(GENERATE_DOUBLE_INGOT, GENERATE_TRIPLE_INGOT, GENERATE_QUADRUPLE_INGOT, GENERATE_QUINTUPLE_INGOT, GENERATE_TRIPLE_PLATE, GENERATE_QUADRUPLE_PLATE, GENERATE_QUINTUPLE_PLATE, GENERATE_SUPERDENSE, ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.Silver.addFlags(GENERATE_NANITES, GENERATE_DOUBLE_INGOT, GENERATE_TRIPLE_INGOT, GENERATE_QUADRUPLE_INGOT, GENERATE_QUINTUPLE_INGOT, GENERATE_TRIPLE_PLATE, GENERATE_QUADRUPLE_PLATE, GENERATE_QUINTUPLE_PLATE, GENERATE_SUPERDENSE);
    GTMaterials.Diamond.addFlags(GENERATE_DOUBLE_PLATE, GENERATE_TRIPLE_PLATE, GENERATE_QUADRUPLE_PLATE, GENERATE_QUINTUPLE_PLATE, GENERATE_SUPERDENSE);
    GTMaterials.Tantalum.addFlags(GENERATE_ROD);

    GTMaterials.TitaniumTungstenCarbide.addFlags(GENERATE_DENSE, GENERATE_ROD, GENERATE_LONG_ROD, GENERATE_BOLT_SCREW, GENERATE_DOUBLE_INGOT, GENERATE_TRIPLE_INGOT, GENERATE_QUADRUPLE_INGOT, GENERATE_QUINTUPLE_INGOT, GENERATE_TRIPLE_PLATE, GENERATE_QUADRUPLE_PLATE, GENERATE_QUINTUPLE_PLATE, GENERATE_SUPERDENSE);

    GTMaterials.CertusQuartz.addFlags(GENERATE_BOLT_SCREW, GENERATE_DOUBLE_PLATE);
    NetherQuartz.addFlags(GENERATE_BOLT_SCREW);
    GTMaterials.Darmstadtium.addFlags(GENERATE_CATALYST, GENERATE_GEAR);
    GTMaterials.Ruthenium.addFlags(GENERATE_PLATE);
    GTMaterials.Trinium.addFlags(GENERATE_PLATE);
    GTMaterials.BlackSteel.addFlags(GENERATE_FOIL);
    GTMaterials.Cupronickel.addFlags(GENERATE_NANITES, GENERATE_FOIL);
    GTMaterials.RutheniumTriniumAmericiumNeutronate.addFlags(GENERATE_FOIL);
    GTMaterials.VanadiumGallium.addFlags(GENERATE_ROD);
    // GTMaterials.Polybenzimidazole.addFlags(GENERATE_PLATE); // ?
    GTMaterials.Thallium.addFlags(GENERATE_FOIL);
    GTMaterials.Barium.addFlags(GENERATE_FOIL);
    GTMaterials.Copper.addFlags(GENERATE_NANITES, GENERATE_FOIL);
    GTMaterials.Calcium.addFlags(GENERATE_FOIL);
    GTMaterials.Electrum.addFlags(GENERATE_FOIL);
    // GTMaterials.NeodymiumMagnetic.addFlags(GENERATE_LONG_ROD);
    GTMaterials.YttriumBariumCuprate.addFlags(GENERATE_LONG_ROD);
    GTMaterials.RhodiumPlatedPalladium.addFlags(GENERATE_GEAR);

    GTMaterials.Neutronium.addFlags(ISGMaterialFlags.GENERATE_NANITES, GENERATE_DENSE, GENERATE_FOIL, GENERATE_RING, GENERATE_CURVED_PLATE);
    GTMaterials.Carbon.addFlags(GENERATE_NANITES);
    GTMaterials.Glowstone.addFlags(GENERATE_NANITES);
    GTMaterials.Gold.addFlags(GENERATE_NANITES);
    GTMaterials.Osmium.addFlags(GENERATE_NANITES);
    GTMaterials.Iridium.addFlags(GENERATE_NANITES);
    GTMaterials.Rhenium.addFlags(GENERATE_NANITES, GENERATE_PLATE, GENERATE_FINE_WIRE);

    GTMaterials.Neutronium.setProperty(PropertyKey.WIRE, new WireProperties(GTValues.V[GTValues.UIV], 2, 64));

    GTMaterials.Steel.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.StainlessSteel.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.Titanium.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.TungstenSteel.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.HSSS.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.Osmiridium.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.Tritanium.addFlags(ISGMaterialFlags.GENERATE_COMPONENT);
    GTMaterials.Naquadria.addFlags(GENERATE_FRAME);
    GTMaterials.Naquadah.addFlags(GENERATE_FRAME);
    GTMaterials.DamascusSteel.addFlags(GENERATE_FRAME);
    GTMaterials.Rutile.addFlags(GENERATE_PLATE);

    GTMaterials.Ruby.addFlags(DECOMPOSITION_BY_ELECTROLYZING, DISABLE_DECOMPOSITION);
    GTMaterials.RubySlurry.addFlags(DECOMPOSITION_BY_CENTRIFUGING);
    GTMaterials.Chromite.addFlags(DECOMPOSITION_BY_ELECTROLYZING, DISABLE_DECOMPOSITION);
    PlatinumRaw.addFlags(DISABLE_DECOMPOSITION);

    singularity(Iron, Gold, Lapis, Redstone, NetherQuartz, Copper, Tin, Lead, Silver, Nickel, Enderium, Clay, Coal, Emerald, Diamond, Water,
        Aluminium, Brass, Bronze, Charcoal, Electrum, Invar, Magnesium, Osmium, Olivine, Ruby, Sapphire, Steel, Titanium, Tungsten, Uranium238, Zinc,
        TricalciumPhosphate, Palladium, DamascusSteel, BlackSteel, Mercury, Iridium, NetherStar,
        Platinum, Naquadria, Plutonium239, Europium, RoseGold, Draconium, AwakenedDraconium,
        /* ConductiveIron, ElectricalSteel, MeteoricIron, Desh, FluxedElectrum, ShadowSteel, EnergeticAlloy, DarkSteel,
        PulsatingIron, RedstoneAlloy, Manyullyn, VibrantAlloy, UnstableIngot, Obzinite */
        Electrotine, Soularium, Netherite, Cobalt, EnderPearl, Rubber, StyreneButadieneRubber, SiliconeRubber, PolyphenyleneSulfide, PolyvinylChloride);

    superdenses(RhodiumPlatedPalladium, Ruridit, MetastableOganesson, AstralTitanium, Hypogen, ChromaticGlass, CelestialTungsten, Duralumin,
        Aluminium, Titanium, Iron, Copper, Tin, Samarium, Europium, Tungsten, Osmium, Iridium, Platinum, Gold, Lead, Americium, Neutronium, Netherite,
        Invar, Electrum, WroughtIron, Steel, StainlessSteel, RedAlloy, Cupronickel, TungstenSteel, Osmiridium, Adamantium, Naquadah, NaquadahAlloy,
        Naquadria, Duranium, Tritanium, AnnealedCopper, VanadiumGallium, YttriumBariumCuprate, NiobiumTitanium, Polybenzimidazole,
        PolyphenyleneSulfide, StyreneButadieneRubber, PolyvinylChloride, Silicon, Rubber);


    ingots(Potassium, Hafnium, Zirconium, Strontium, Scandium, Rhenium, Radium, Protactinium, Francium, Germanium, Californium, Einsteinium, Fermium,
    Mendelevium, Curium, Actinium, Technetium, Thallium, Astatine, Rutherfordium, Dubnium, Seaborgium, Bohrium, Tennessine, Livermorium, Moscovium,
    Nihonium, Roentgenium, Meitnerium, Neptunium, Polonium, Copernicium, Barium, Ferrosilite, Electrotine);

    dusts(Tellurium, Selenium, Dysprosium, Erbium, Praseodymium, Holmium, Thulium, Rubidium, Gadolinium, Terbium, Ytterbium, Promethium, Berkelium);
  }

  public static void initFluidStorage() {
    liguids(Scandium, Radium, Calcium, Hafnium, PotassiumHydroxide, AmmoniumChloride, RutheniumTetroxide, Neptunium, Dubnium, Seaborgium, Meitnerium, Tennessine,
        Livermorium, Moscovium, Nihonium, Roentgenium, Polonium, Copernicium, Rutherfordium, Astatine, Sodium, Rubidium, Caesium, Francium, Praseodymium, Ytterbium,
        Mendelevium, Einsteinium, Protactinium, Germanium, Californium, Fermium, Curium, Technetium, Thallium, Bohrium, Helium3);

    plasma(Potassium, Neon, Hydrogen, Helium3);
  }

  private static void ingots(Material... material) {
    for (int i = 0; i < material.length; i++) {
      addIngot(material[i]);
    }
  }

  private static void addIngot(Material material) {
    material.setProperty(PropertyKey.INGOT, new IngotProperty());
  }

  private static void dusts(Material... material) {
    for (int i = 0; i < material.length; i++) {
      addDust(material[i]);
    }
  }

  private static void addDust(Material material) {
    material.setProperty(PropertyKey.DUST, new DustProperty());
  }

  private static void liguids(Material... material) {
    for (int i = 0; i < material.length; i++) {
      addLiquid(material[i]);
    }
  }

  private static void addLiquid(Material material) {
    addFluid(material, FluidStorageKeys.LIQUID);
  }

  private static void plasma(Material... material) {
    for (int i = 0; i < material.length; i++) {
      addPlasma(material[i]);
    }
  }

  private static void addPlasma(Material material) {
    addFluid(material, FluidStorageKeys.PLASMA);
  }

  private static void addGas(Material material) {
    addFluid(material, FluidStorageKeys.GAS);
  }

  private static void addFluid(Material material, FluidStorageKey key) {
    FluidProperty property;
    if (material.hasProperty(PropertyKey.FLUID)) {
      property = material.getProperty(PropertyKey.FLUID);
      if (property.get(key) != null || property.getQueuedBuilder(key) != null) {
        return;
      }
      property.enqueueRegistration(key, new FluidBuilder());
    } else {
      material.setProperty(PropertyKey.FLUID, new FluidProperty(key, new FluidBuilder()));
    }
  }

  private static void singularity(Material... material) {
    for (int i = 0; i < material.length; i++) {
      material[i].addFlags(GENERATE_SINGULARITY);
    }
  }

  private static void superdenses(Material... material) {
    for (int i = 0; i < material.length; i++) {
      material[i].addFlags(GENERATE_SUPERDENSE);
    }
  }


  public static void addOre(Material material) {
    material.setProperty(PropertyKey.ORE, new OreProperty());
  }
}
