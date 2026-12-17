package dev.playeresp;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

/**
 * Client-only mod. /esp toggles a glow outline on every other player.
 * The glowing flag is set locally on the client, so it shows through walls
 * but nothing is sent to the server.
 */
public class PlayerEspClient implements ClientModInitializer {

    private static boolean enabled = false;
    // True while we have glow switched on, so we know to switch it off once.
    private static boolean applied = false;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(ClientCommandManager.literal("esp").executes(ctx -> {
                    enabled = !enabled;
                    ctx.getSource().sendFeedback(
                            Component.literal("Player ESP: " + (enabled ? "ON" : "OFF")));
                    return Command.SINGLE_SUCCESS;
                })));

        ClientTickEvents.END_CLIENT_TICK.register(PlayerEspClient::onTick);
    }

    private static void onTick(Minecraft client) {
        if (client.level == null || client.player == null) {
            applied = false;
            return;
        }

        if (enabled) {
            for (Player other : client.level.players()) {
                if (other == client.player) continue;
                other.setGlowingTag(true);
            }
            applied = true;
        } else if (applied) {
            for (Player other : client.level.players()) {
                if (other == client.player) continue;
                other.setGlowingTag(false);
            }
            applied = false;
        }
    }
}
