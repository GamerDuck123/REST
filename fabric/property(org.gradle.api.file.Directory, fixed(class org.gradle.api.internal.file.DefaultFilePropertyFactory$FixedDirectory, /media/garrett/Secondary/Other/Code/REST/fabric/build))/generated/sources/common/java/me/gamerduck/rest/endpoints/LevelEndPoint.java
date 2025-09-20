package me.gamerduck.rest.endpoints;

import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ServerLevelData;

import java.util.Optional;

import static fi.iki.elonen.NanoHTTPD.newFixedLengthResponse;
import static me.gamerduck.rest.REST.serverInstance;

/**
 * These endpoints will be under the path of /level/{levelName}/{endpointPath}
 */
public abstract class LevelEndPoint extends EndPoint<Level> {

    @Override
    public String startPath() {
        return "/level/";
    }

    @Override
    public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session) {
        String levelName = session.getUri().split("/")[1];
        Optional<Level> level = getLevelByName(levelName);

        if (level.isEmpty()) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "application/json",
                    "{\"error\":\"World not found\"}");
        } else {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json",
                    jsonResponse(level.get()));
        }
    }

    private Optional<Level> getLevelByName(String name) {
        for (Level level : ((MinecraftServer) serverInstance).getAllLevels()) {
            if (((ServerLevelData) level.getLevelData()).getLevelName().equalsIgnoreCase(name)) {
                return Optional.of(level);
            }
        }
        return Optional.empty();
    }
}
