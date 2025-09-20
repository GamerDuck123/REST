package me.gamerduck.rest.paper.endpoints;

import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import static fi.iki.elonen.NanoHTTPD.newFixedLengthResponse;
import static me.gamerduck.rest.REST.serverInstance;

/**
 * These endpoints will be under the path of /player/online/{uuid}/{endpointPath}
 */
public abstract class OnlinePlayerEndPoint extends EndPoint<Player> {

    @Override
    public String startPath() {
        return "/player/online/";
    }

    @Override
    public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session) {
        String username = session.getUri().split("/")[2]; // /player/online/{username}/{endpointPath}
        Player player = Bukkit.getPlayer(username);

        if (player == null) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "application/json",
                    "{\"error\":\"Player not found\"}");
        } else {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json",
                    jsonResponse(player));
        }
    }
}
