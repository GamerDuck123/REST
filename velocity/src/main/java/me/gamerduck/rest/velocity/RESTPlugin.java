package me.gamerduck.rest.velocity;

import com.google.inject.Inject;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import me.gamerduck.rest.REST;
import me.gamerduck.rest.velocity.endpoints.ProxyServerEndPoint;

import java.io.IOException;
import java.util.logging.Logger;

@Plugin(id = "rest", name = "REST", version = "0.0.1",
        url = "https://example.org", description = "I did it!", authors = {"GamerDuck123"})
public class RESTPlugin {

    private static REST restServer;
    private final ProxyServer pserver;
    private final Logger logger;

    @Inject
    public RESTPlugin(ProxyServer server, Logger logger) {
        this.pserver = server;
        this.logger = logger;

        try {
            // Start REST server on port 8080
            restServer = new REST(8080, pserver); // replace null with MinecraftServer instance if available
        } catch (IOException e) {
            e.printStackTrace();
//            Bukkit.getLogger().info("Failed to start REST server", e);
            return;
        }

        // Register a test endpoint
        restServer.registerEndPoint(new ProxyServerEndPoint() {
            @Override
            public String jsonResponse(ProxyServer server) {
                return String.format("{\"count\":\"%s\"}", server.getPlayerCount());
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

        logger.info("REST server started on port 8080");
    }
}
