package net.star.copperoverthrow.event;

import net.minecraft.client.gui.Gui;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.HandlerThread;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.star.copperoverthrow.CopperOverthrow;
import net.star.copperoverthrow.networking.ClientPayloadHandler;
import net.star.copperoverthrow.networking.packet.KeyData;
import net.star.copperoverthrow.compat.CuriosCompat;
import net.star.copperoverthrow.networking.packet.OpenMonocleMenuPayload;

@EventBusSubscriber(modid = CopperOverthrow.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event){
        final PayloadRegistrar registrar = event.registrar("1")
                .executesOn(HandlerThread.MAIN);

        registrar.playToServer(KeyData.TYPE, KeyData.STREAM_CODEC, ClientPayloadHandler::keyDataAction);
        registrar.playToServer(OpenMonocleMenuPayload.TYPE, OpenMonocleMenuPayload.STREAM_CODEC, OpenMonocleMenuPayload::handle);
    }

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        if (ModList.get().isLoaded("curios")) {
            CuriosCompat.registerCapabilities(event);
        }
    }
}