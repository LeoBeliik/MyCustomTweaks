package com.leobeliik.mycustomtweaks.mixins;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.violetmoon.botania.api.mana.BurstProperties;
import org.violetmoon.botania.common.item.lens.GravityLens;

@Mixin(GravityLens.class)
public class GravityLensMixin {

    @Inject(method = "Lorg/violetmoon/botania/common/item/lens/GravityLens;apply(Lnet/minecraft/world/item/ItemStack;Lorg/violetmoon/botania/api/mana/BurstProperties;)V",
            at = @At("TAIL"), remap = false)
    public void applyGravity(ItemStack stack, BurstProperties props, CallbackInfo ci) {
        props.gravity = 0.00325F;
        props.ticksBeforeManaLoss = (int)((float)props.ticksBeforeManaLoss * 1.25F);
    }
}
