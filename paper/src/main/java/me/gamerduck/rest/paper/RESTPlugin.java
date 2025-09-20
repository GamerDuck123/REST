package me.gamerduck.rest.paper;

import me.gamerduck.rest.REST;
import me.gamerduck.rest.paper.endpoints.BukkitWorldEndPoint;
import me.gamerduck.rest.paper.endpoints.OfflinePlayerEndPoint;
import me.gamerduck.rest.paper.endpoints.OnlinePlayerEndPoint;
import me.gamerduck.rest.paper.endpoints.ServerEndPoint;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Server;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.IOException;
import java.util.stream.Collectors;

public class RESTPlugin extends JavaPlugin {

    private static REST server;

    @Override
    public void onEnable() {
        try {
            server = new REST(8080, getServer()); // replace null with MinecraftServer instance if available
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        // Register a test endpoint
        server.registerEndPoint(new ServerEndPoint() {
            @Override
            public String jsonResponse(Server server) {
                return String.format("{\"count\":\"%s\"}", server.getOnlinePlayers().size());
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
            public String jsonResponse(Server server) {
                return String.format("{\"online\":\"%s\"}", server.getOnlinePlayers().stream().map(Player::getName).collect(Collectors.joining()));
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
            public String author() {
                return "RESTMod";
            }

            @Override
            public String path() {
                return "gamemode"; // empty path for testing
            }

            @Override
            public String jsonResponse(Player player) {
                return String.format("{\"gamemode\":\"%s\"}", player.getGameMode().toString());
            }
        });


        server.registerEndPoint(new OfflinePlayerEndPoint() {

            @Override
            public String author() {
                return "RESTMod";
            }

            @Override
            public String path() {
                return "gamemode"; // empty path for testing
            }

            @Override
            public String jsonResponse(OfflinePlayer player) {
                return String.format("{\"username\":\"%s\"}", player.getName());
            }
        });


        server.registerEndPoint(new BukkitWorldEndPoint() {
            @Override
            public String jsonResponse(World world) {
                return String.format("{\"difficulty\":\"%s\"}", world.getDifficulty().toString());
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

        Bukkit.getLogger().info("REST server started on port 8080");
    }
}
