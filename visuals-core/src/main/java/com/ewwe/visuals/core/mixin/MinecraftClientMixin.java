
package com.ewwe.visuals.core.mixin;

import com.ewwe.visuals.core.screen.EWWEVisualsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(net.minecraft.client.MinecraftClient.class)
public class MinecraftClientMixin {

    @ModifyVariable(
        method = "setScreen",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Screen ewwe$replaceTitleScreen(Screen screen) {
        if (screen instanceof TitleScreen) {
            return new EWWEVisualsScreen();
        }

        return screen;
    }
}
