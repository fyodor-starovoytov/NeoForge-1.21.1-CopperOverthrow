package net.star.copperoverthrow.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.jarjar.nio.util.Lazy;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

public class ModKeymappings {
    public static final Lazy<KeyMapping> PRESS_R = Lazy.of(() -> new KeyMapping(
            "key.copperoverthrow.r",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            KeyMapping.CATEGORY_MISC
    ));


    //TODO custom conflict parameter
    public static final Lazy<KeyMapping> PRESS_CTRL_Z = Lazy.of(() -> new KeyMapping(
            "key.copperoverthrow.ctrl_z",
            KeyConflictContext.IN_GAME,
            KeyModifier.CONTROL,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_Z,
            KeyMapping.CATEGORY_MISC
    ));

    public static void register(){

    }
}
