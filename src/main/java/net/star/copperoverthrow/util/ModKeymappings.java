package net.star.copperoverthrow.util;

import net.minecraft.client.KeyMapping;
import net.neoforged.jarjar.nio.util.Lazy;
import org.lwjgl.glfw.GLFW;

public class ModKeymappings {
    private static final KeyMapping KEY_MAPPING_R = new KeyMapping(
            "key.copperoverthrow.r",
            GLFW.GLFW_KEY_R,
            KeyMapping.CATEGORY_MISC);
    public static final Lazy<KeyMapping> PRESS_R = Lazy.of(() -> KEY_MAPPING_R);

    public static void register(){

    }
}
