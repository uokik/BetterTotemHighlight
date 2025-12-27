package net.uokik.bettertotemhighlight.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.uokik.bettertotemhighlight.client.config.TotemConfigManager;
import net.uokik.bettertotemhighlight.client.gui.TotemConfigScreen;
import org.lwjgl.glfw.GLFW;

public class MainClient implements ClientModInitializer {

    private static KeyBinding openConfigKey;

    @Override
    public void onInitializeClient() {
        TotemConfigManager.load();

        openConfigKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.bettertotemhighlight.open_config",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_H,
                        "category.bettertotemhighlight"
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openConfigKey.wasPressed()) {
                MinecraftClient mc = MinecraftClient.getInstance();
                mc.setScreen(TotemConfigScreen.create(mc.currentScreen));
            }
        });
    }
}
