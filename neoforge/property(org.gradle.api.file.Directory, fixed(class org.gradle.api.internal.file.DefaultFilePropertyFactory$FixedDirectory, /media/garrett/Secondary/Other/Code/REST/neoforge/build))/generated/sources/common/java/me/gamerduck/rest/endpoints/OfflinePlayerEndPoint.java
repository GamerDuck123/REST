package me.gamerduck.rest.endpoints;

import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;

import java.util.UUID;

import static fi.iki.elonen.NanoHTTPD.newFixedLengthResponse;

/**
 * These endpoints will be under the path of /player/offline/{uuid}/{endpointPath}
 */
public abstract class OfflinePlayerEndPoint extends EndPoint<UUID> {

    @Override
    public String startPath() {
        return "/player/offline/";
    }

    @Override
    public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session) {

        String uuidStr = session.getUri().split("/")[2];
        if (uuidStr == null) {
            return newFixedLengthResponse(NanoHTTPD.Response.Status.NOT_FOUND, "application/json",
                    "{\"error\":\"Player not found\"}");
        } else {
            UUID uuid = UUID.fromString(uuidStr);
            return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json",
                    jsonResponse(uuid));
        }

    }
}
