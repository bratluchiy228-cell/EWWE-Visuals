
package com.ewwe.visuals.core.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class EWWEVisualsScreen extends Screen {

    private static final Identifier BACKGROUND =
        Identifier.of("ewwe_visuals",
            "textures/gui/main_menu.png");

    public EWWEVisualsScreen() {
        super(Text.literal("EWWE Visuals"));
    }

    @Override
    protected void init() {
        int center = width / 2;
        int startY = height / 2 - 20;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Singleplayer"),
            button -> client.setScreen(
                new SelectWorldScreen(this))
        ).dimensions(center - 110, startY, 220, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Multiplayer"),
            button -> client.setScreen(
                new MultiplayerScreen(this))
        ).dimensions(center - 110, startY + 32, 220, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Settings"),
            button -> client.setScreen(
                new OptionsScreen(this, client.options))
        ).dimensions(center - 110, startY + 64, 220, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Visuals"),
            button -> client.setScreen(
                new VisualsMenuScreen(this))
        ).dimensions(center - 110, startY + 96, 220, 25).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Quit"),
            button -> client.stop()
        ).dimensions(center - 110, startY + 128, 220, 25).build());
    }

    @Override
    public void render(DrawContext context,
                       int mouseX, int mouseY, float delta) {

        context.drawTexture(
            RenderLayer::getGuiTextured,
            BACKGROUND,
            0, 0,
            0.0f, 0.0f,
            width, height,
            1648, 912
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
