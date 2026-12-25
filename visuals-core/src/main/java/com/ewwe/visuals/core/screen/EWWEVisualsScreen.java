
package com.ewwe.visuals.core.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class EWWEVisualsScreen extends Screen {

    public EWWEVisualsScreen() {
        super(Text.literal("EWWE Visuals"));
    }

    @Override
    protected void init() {
        int center = width / 2;
        int y = height / 2 - 65;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Singleplayer"),
            b -> client.setScreen(new SelectWorldScreen(this))
        ).dimensions(center - 110, y, 220, 28).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Multiplayer"),
            b -> client.setScreen(new MultiplayerScreen(this))
        ).dimensions(center - 110, y + 35, 220, 28).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Settings"),
            b -> client.setScreen(new OptionsScreen(this, client.options))
        ).dimensions(center - 110, y + 70, 220, 28).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Visuals"),
            b -> client.setScreen(new VisualsMenuScreen(this))
        ).dimensions(center - 110, y + 105, 220, 28).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Quit"),
            b -> client.stop()
        ).dimensions(center - 110, y + 140, 220, 28).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0xFF10051F);
        super.render(context, mouseX, mouseY, delta);
    }
}
