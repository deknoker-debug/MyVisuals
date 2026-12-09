package com.example.myclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGUIScreen extends Screen {
    protected ClickGUIScreen() {
        super(Text.literal("ClickGUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Фон
        this.renderBackground(context, mouseX, mouseY, delta);

        int x = this.width / 2 - 60, y = 40;
        String[] buttons = {"KillAura", "FullBright", "Sprint", "Speed"};
        for (String name : buttons) {
            boolean hover = mouseX >= x && mouseX <= x + 120 && mouseY >= y && mouseY <= y + 20;
            context.fill(x, y, x + 120, y + 20, hover ? 0xFF3B82F6 : 0xCC1E1E2E);
            context.drawBorder(x, y, 120, 20, 0xFF89B4FA);
            context.drawText(client.textRenderer, name, x + 8, y + 6, 0xFFFFFFFF, false);
            y += 24;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() { return false; }
}
