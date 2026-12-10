package com.example.myclient.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class HudManager {
    public void render(DrawContext ctx) {
        var client = MinecraftClient.getInstance();
        if (client.options.hudHidden || client.player == null) return;

        int y = 4;
        // Ватермарка
        ctx.fill(2, y, 62, y + 12, 0x88000000);
        ctx.drawText(client.textRenderer, "MyClient", 6, y + 2, 0x89B4FA, true);
        y += 14;

        // FPS
        String fps = "FPS: " + client.getCurrentFps();
        ctx.fill(2, y, 10 + client.textRenderer.getWidth(fps), y + 12, 0x88000000);
        ctx.drawText(client.textRenderer, fps, 6, y + 2, 0xFFFFFF, true);
        y += 14;

        // Координаты
        String pos = String.format("XYZ: %.0f / %.0f / %.0f",
                client.player.getX(), client.player.getY(), client.player.getZ());
        ctx.fill(2, y, 10 + client.textRenderer.getWidth(pos), y + 12, 0x88000000);
        ctx.drawText(client.textRenderer, pos, 6, y + 2, 0xFFFFFF, true);
    }
}
