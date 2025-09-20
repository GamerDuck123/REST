package me.gamerduck.rest.paper.endpoints;

import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;
import net.minecraft.server.MinecraftServer;
import org.bukkit.Server;

import static fi.iki.elonen.NanoHTTPD.newFixedLengthResponse;
import static me.gamerduck.rest.REST.serverInstance;

/**
 * These endpoints will be under the path of /server/{endpointPath}
 */
public abstract class ServerEndPoint extends EndPoint<Server> {

    @Override
    public String startPath() {
        return "/server/";
    }

    @Override
    public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session) {
        return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json",
                jsonResponse((Server) serverInstance));
    }
}
