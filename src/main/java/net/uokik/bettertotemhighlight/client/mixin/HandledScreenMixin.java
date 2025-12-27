package net.uokik.bettertotemhighlight.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.uokik.bettertotemhighlight.client.config.TotemConfigManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin<T extends ScreenHandler> {
    @Shadow
    protected int x;
    @Shadow
    protected int y;

    @Inject(
            method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;)V",
            at = @At("HEAD")
    )
    private void bth$highlightTotemSlot(DrawContext ctx, Slot slot, CallbackInfo ci) {
        if (slot == null || !slot.hasStack()) return;
        if (!slot.getStack().isOf(Items.TOTEM_OF_UNDYING)) return;

        int c = TotemConfigManager.get().highlightColor;

        int sx = slot.x;
        int sy = slot.y;

        ctx.fill(sx, sy, sx + 16, sy + 16, c);
    }
}