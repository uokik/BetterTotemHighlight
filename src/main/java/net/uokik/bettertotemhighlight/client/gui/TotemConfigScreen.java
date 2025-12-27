package net.uokik.bettertotemhighlight.client.gui;

import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.ColorControllerBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.uokik.bettertotemhighlight.client.config.TotemConfigManager;

import java.awt.Color;

public final class TotemConfigScreen {
    public static Screen create(Screen parent) {
        return YetAnotherConfigLib.createBuilder()
                .title(Text.literal("Better Totem Highlight"))
                .category(ConfigCategory.createBuilder()
                        .name(Text.literal("General"))
                        .group(OptionGroup.createBuilder()
                                .name(Text.literal("Highlight"))
                                .option(Option.<Color>createBuilder()
                                        .name(Text.literal("Totem highlight color"))
                                        .binding(
                                                new Color(0x80FF0000, true),
                                                () -> new Color(TotemConfigManager.get().highlightColor, true),
                                                c -> TotemConfigManager.get().highlightColor = c.getRGB()
                                        )
                                        .controller(opt -> ColorControllerBuilder.create(opt).allowAlpha(true))
                                        .build())
                                .build())
                        .build())
                .save(TotemConfigManager::save)
                .build()
                .generateScreen(parent);
    }
}