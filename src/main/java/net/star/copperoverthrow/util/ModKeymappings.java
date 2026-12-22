package net.star.copperoverthrow.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.jarjar.nio.util.Lazy;
import net.neoforged.neoforge.client.settings.IKeyConflictContext;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.client.settings.KeyModifier;
import net.star.copperoverthrow.item.ModItems;
import org.lwjgl.glfw.GLFW;

public class ModKeymappings {
    public static final Lazy<KeyMapping> PRESS_R = Lazy.of(() -> new KeyMapping(
            "key.copperoverthrow.r",
            ModKeyConflictContext.COPY_HAND_ACTIVE,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            KeyMapping.CATEGORY_MISC
    ));

    public static final Lazy<KeyMapping> PRESS_SHIFT_R = Lazy.of(() -> new KeyMapping(
            "key.copperoverthrow.r_45",
            ModKeyConflictContext.COPY_HAND_ACTIVE,
            KeyModifier.SHIFT,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            KeyMapping.CATEGORY_MISC
    ));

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

enum ModKeyConflictContext implements IKeyConflictContext {
    COPY_HAND_ACTIVE {
        @Override
        public boolean isActive() {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.screen != null) {
                return false;
            }
            return mc.player.getMainHandItem().is(ModItems.COPPER_COPY_HAND)
                    || mc.player.getOffhandItem().is(ModItems.COPPER_COPY_HAND);
        }

        @Override
        public boolean conflicts(IKeyConflictContext other) {
            return this == other;
        }
    }
}

