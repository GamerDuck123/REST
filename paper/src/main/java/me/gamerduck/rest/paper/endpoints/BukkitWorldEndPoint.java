package me.gamerduck.rest.paper.endpoints;

import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;
import net.minecraft.world.level.Level;
import org.bukkit.Bukkit;
import org.bukkit.World;

import static fi.iki.elonen.NanoHTTPD.newFixedLengthResponse;

/**
 * These endpoints will be under the path of /worlds/{worldName}/{endpointPath}
 */
public abstract class BukkitWorldEndPoint extends EndPoint<World> {
    @Override
    public String startPath() {
        return "/worlds/";
    }

    @Override
    public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session) {
        String levelName = session.getUri().split("/")[2];
        World world = Bukkit.getWorld(levelName);

        if (world == null) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "application/json",
                    "{\"error\":\"World not found\"}");
        } else {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json",
                    jsonResponse(world));
        }
    }
}
