package hider.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import hider.Hider;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.LayeredDrawer;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = InGameHud.class, priority = 100)
public class InGameHudMixin {
    @Shadow @Final private LayeredDrawer layeredDrawer;

    // Draw only the vanilla layers and skip HUD code that mods append to render()
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void hider$vanillaOnly(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (!Hider.hidden) return;
        RenderSystem.enableDepthTest();
        layeredDrawer.render(context, tickCounter);
        RenderSystem.disableDepthTest();
        ci.cancel();
    }
}
