package com.ewwe.visuals.core.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class VisualsMenuScreen extends Screen {

    private final Screen parent;

    public VisualsMenuScreen(Screen parent) {
        super(Text.literal("EWWE Visuals Modules"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int center = width / 2;
        int y = 65;

        String[] modules = {
            "HUD",
            "Crosshair",
            "Particles",
            "Animations",
            "Performance",
            "World",
            "Inventory",
            "Keystrokes",
            "Cosmetics",
            "Configs"
        };

        for (String module : modules) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal(module),
                button -> button.setMessage(
                    Text.literal(module + " - coming soon")
                )
            ).dimensions(center - 100, y, 200, 22).build());

            y += 25;
        }

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Back"),
            button -> client.setScreen(parent)
        ).dimensions(center - 100, height - 35, 200, 25).build());
    }

    @Override
    public void render(DrawContext context,
                       int mouseX, int mouseY, float delta) {

        context.fill(0, 0, width, height, 0xFF10051F);

        context.drawCenteredTextWithShadow(
            textRenderer,
            "EWWE VISUALS MODULES",
            width / 2,
            25,
            0xFFB44AFF
        );

        super.render(context, mouseX, mouseY, delta);
    }
}
