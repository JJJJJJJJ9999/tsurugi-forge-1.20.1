package net.tsurugi.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.tsurugi.TsurugiMod;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = TsurugiMod.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientModEvents {
    public static final KeyMapping BOOST = new KeyMapping("key.tsurugi.boost",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, "key.categories.tsurugi");
    public static final KeyMapping TOGGLE = new KeyMapping("key.tsurugi.toggle",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_V, "key.categories.tsurugi");

    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent e) {
        e.register(BOOST);
        e.register(TOGGLE);
    }
}
