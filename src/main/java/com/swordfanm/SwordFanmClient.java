package com.swordfanm;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SwordFanmClient implements ClientModInitializer {
    public static KeyBinding LIGHTNING;
    public static KeyBinding EXCAVATE;
    public static KeyBinding SHIELD;

    @Override
    public void onInitializeClient() {
        LIGHTNING = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.swordfanm.lightning", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_M,
            KeyBinding.Category.MISC
        ));
        EXCAVATE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.swordfanm.excavate", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V,
            KeyBinding.Category.MISC
        ));
        SHIELD = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.swordfanm.shield", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_B,
            KeyBinding.Category.MISC
        ));
    }
}
