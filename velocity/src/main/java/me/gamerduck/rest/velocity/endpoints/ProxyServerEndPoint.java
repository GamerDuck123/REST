package me.gamerduck.rest.velocity.endpoints;

import com.velocitypowered.api.proxy.ProxyServer;
import fi.iki.elonen.NanoHTTPD;
import me.gamerduck.rest.api.endpoints.EndPoint;

import static fi.iki.elonen.NanoHTTPD.newFixedLengthResponse;
import static me.gamerduck.rest.REST.serverInstance;

public abstract class ProxyServerEndPoint extends EndPoint<ProxyServer> {

    @Override
    public String startPath() {
        return "/server/";
    }

    @Override
    public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session) {
        return newFixedLengthResponse(NanoHTTPD.Response.Status.OK, "application/json",
                jsonResponse((ProxyServer) serverInstance));
    }
}
