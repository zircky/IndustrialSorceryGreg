package com.zircky.industrialsorcerygreg.mixin.gregtech.item;

import com.gregtechceu.gtceu.common.item.behavior.TerminalBehavior;
import com.mojang.serialization.DataResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Consumer;

@Mixin(value = TerminalBehavior.class, remap = false)
public abstract class TerminalBehaviorMixin {

  @Redirect(method = "loadControllerInfo", at = @At(value = "INVOKE",
      target = "Lcom/mojang/serialization/DataResult;getOrThrow(ZLjava/util/function/Consumer;)Ljava/lang/Object;"))
  private @Nullable Object isgcore$readControllerInfo(
      DataResult<TerminalBehavior.ControllerInfo> result, boolean allowPartial, Consumer<String> onError) {
    // Terminals can retain bindings to machines that were renamed or removed.
    return result.result().orElse(null);
  }
}
