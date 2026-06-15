package com.clemdefrance.mixins;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngame.class)
public abstract class MixinGuiIngame {
    @Shadow @Final private Minecraft mc;

    @Inject(method = "renderPlayerStats", at = @At("HEAD"), cancellable = true)
    private void onRenderStats(ScaledResolution res, CallbackInfo ci) {
        ci.cancel();
        drawCustomBars(res);
    }


    private void drawCustomBars(ScaledResolution res) {
        int width = res.getScaledWidth();
        int heigt = res.getScaledHeight();

        int x = 10;
        int y = heigt / 2 - 64;

        float health = mc.player.getHealth();
        float maxHealth = mc.player.getMaxHealth();

    }
}
