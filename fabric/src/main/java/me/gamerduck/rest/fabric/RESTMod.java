package me.gamerduck.rest.fabric;

import me.gamerduck.rest.REST;
import me.gamerduck.rest.endpoints.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.stream.Collectors;

public class RESTMod implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("rest");

    private static REST server;

    @Override
    public void onInitialize() {
        ServerLifecycleEvents.SERVER_STARTED.register(minecraftServer -> {
            try {
                // Start REST server on port 8080
                server = new REST(8080, minecraftServer); // replace null with MinecraftServer instance if available
            } catch (IOException e) {
                LOGGER.error("Failed to start REST server", e);
                return;
            }

            // Register a test endpoint
            server.registerEndPoint(new ServerEndPoint() {
                @Override
                public String jsonResponse(MinecraftServer server) {
                    return String.format("{\"count\":\"%s\"}", server.getPlayerList().getPlayerCount());
                }

                @Override
                public String author() {
                    return "RESTMod";
                }

                @Override
                public String path() {
                    return "players/count"; // empty path for testing
                }
            });
            server.registerEndPoint(new ServerEndPoint() {
                @Override
                public String jsonResponse(MinecraftServer server) {
                    return String.format("{\"online\":\"%s\"}", server.getPlayerList().getPlayers().stream().map(p -> p.getName().getString()).collect(Collectors.joining()));
                }

                @Override
                public String author() {
                    return "RESTMod";
                }

                @Override
                public String path() {
                    return "players/list";
                }
            });

            server.registerEndPoint(new OnlinePlayerEndPoint() {
                @Override
                public String jsonResponse(ServerPlayer player) {
                    return String.format("{\"gamemode\":\"%s\"}", player.gameMode().getName());
                }

                @Override
                public String author() {
                    return "RESTMod";
                }

                @Override
                public String path() {
                    return "gamemode"; // empty path for testing
                }
            });

            server.registerEndPoint(new LevelEndPoint() {
                @Override
                public String jsonResponse(Level level) {
                    return String.format("{\"difficulty\":\"%s\"}", level.getDifficulty().getSerializedName());
                }

                @Override
                public String author() {
                    return "RESTMod";
                }

                @Override
                public String path() {
                    return "difficulty"; // empty path for testing
                }
            });

            LOGGER.info("REST server started on port 8080");
        });
    }
}
