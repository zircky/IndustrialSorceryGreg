package com.zircky.industrialsorcerygreg.integration.jei;

import com.sammy.malum.compability.jei.JEIHandler;
import com.sammy.malum.data.block.MalumBlockStates;
import com.zircky.industrialsorcerygreg.ISGCore;
import com.zircky.industrialsorcerygreg.integration.ftbquests.QuestRecipeViewer;
import dev.emi.emi.jemi.JemiPlugin;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.runtime.IJeiRuntime;
import mezz.jei.library.plugins.jei.JeiInternalPlugin;
import mythicbotany.jei.MythicJei;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import wayoftime.bloodmagic.compat.jei.BloodMagicJEIPlugin;

import java.util.List;

public final class GTJEIPlugin implements IModPlugin {

  public static void addJEIPlugin(List<IModPlugin> list) {
    list.add(new GTJEIPlugin());
    list.add(new mezz.jei.library.plugins.vanilla.VanillaPlugin());
    list.add(new JeiInternalPlugin());
    list.add(new JemiPlugin());
    list.add(new MythicJei());
    list.add(new de.mari_023.ae2wtlib.reijei.JEIPlugin());
    list.add(new BloodMagicJEIPlugin());
    list.add(new JEIHandler());
  }

  @Override
  public @NotNull ResourceLocation getPluginUid() {
    return ISGCore.id("jei_plugin");
  }

  @Override
  public void onRuntimeAvailable(@NotNull IJeiRuntime runtime) {
    QuestRecipeViewer.setJeiRuntime(runtime);
  }

  @Override
  public void onRuntimeUnavailable() {
    QuestRecipeViewer.setJeiRuntime(null);
  }
}
