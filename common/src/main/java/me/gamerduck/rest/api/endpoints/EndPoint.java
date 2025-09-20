package me.gamerduck.rest.api.endpoints;

import fi.iki.elonen.NanoHTTPD;

public abstract class EndPoint<T> {

    public abstract String author();
    public abstract String path();

    abstract public String jsonResponse(T obj);
    public abstract String startPath();
    abstract public NanoHTTPD.Response handleResponse(NanoHTTPD.IHTTPSession session);
}
