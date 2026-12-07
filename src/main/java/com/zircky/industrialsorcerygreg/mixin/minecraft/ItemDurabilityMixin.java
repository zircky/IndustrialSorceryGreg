package com.zircky.industrialsorcerygreg.mixin.minecraft;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.TieredItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemDurabilityMixin {

  @Inject(method = "getMaxDamage", at = @At("HEAD"), cancellable = true)
  private void setOneMaxDamage(CallbackInfoReturnable<Integer> cir) {
    if ((Object) this instanceof TieredItem) {
      cir.setReturnValue(1);
    }
  }
}
