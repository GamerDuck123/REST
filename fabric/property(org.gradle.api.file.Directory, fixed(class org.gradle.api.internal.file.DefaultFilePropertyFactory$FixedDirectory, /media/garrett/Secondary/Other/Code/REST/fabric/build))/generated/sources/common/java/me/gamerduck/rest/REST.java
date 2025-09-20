package me.gamerduck.rest;

import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;
import net.minecraft.server.MinecraftServer;

import java.io.IOException;
import java.util.HashSet;
import java.util.Optional;

public class REST extends NanoHTTPD {

    private final HashSet<EndPoint<?>> endpoints = new HashSet<>();
    public static Object serverInstance;

    public REST(int port, MinecraftServer server) throws IOException {
        super(port);
        serverInstance = server;
        start(SOCKET_READ_TIMEOUT, false);
        System.out.println("NanoHTTPD REST server started on port " + port);
    }
    // Proxies only
    public REST(int port, Object server) throws IOException {
        super(port);
        serverInstance = server;
        start(SOCKET_READ_TIMEOUT, false);
        System.out.println("NanoHTTPD REST server started on port " + port);
    }

    @Override
    public Response serve(IHTTPSession session) {
        String path = session.getUri();

        if (path.equals("/ping")) {
            return newFixedLengthResponse(Response.Status.OK, "application/json", "{\"status\":\"NanoHTTPD REST server Enabled\"}");
        }

        Optional<EndPoint<?>> endpoint = endpoints.stream().filter(ep -> path.startsWith(ep.startPath()) && path.endsWith(ep.path())).findFirst();
        if (endpoint.isPresent()) {
            return endpoint.get().handleResponse(session);
        } else {
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json",
                    "{\"error\":\"Not found.\"}");
        }
    }


    public void registerEndPoint(EndPoint<?> endpoint) {
        endpoints.add(endpoint);
    }
}
