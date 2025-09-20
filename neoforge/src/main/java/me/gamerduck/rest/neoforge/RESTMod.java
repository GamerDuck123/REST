package me.gamerduck.rest.neoforge;

import com.mojang.logging.LogUtils;
import me.gamerduck.rest.REST;
import me.gamerduck.rest.endpoints.LevelEndPoint;
import me.gamerduck.rest.endpoints.OnlinePlayerEndPoint;
import me.gamerduck.rest.endpoints.ServerEndPoint;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import org.slf4j.Logger;

import java.io.File;
import java.io.IOException;
import java.util.stream.Collectors;

@Mod(RESTMod.MODID)
public class RESTMod {
    public static final String MODID = "rest";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static REST server;
    public RESTMod() {
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerLoad(ServerStartedEvent event) {

        try {
            // Start REST server on port 8080
            server = new REST(8080, event.getServer()); // replace null with MinecraftServer instance if available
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
    }
}
