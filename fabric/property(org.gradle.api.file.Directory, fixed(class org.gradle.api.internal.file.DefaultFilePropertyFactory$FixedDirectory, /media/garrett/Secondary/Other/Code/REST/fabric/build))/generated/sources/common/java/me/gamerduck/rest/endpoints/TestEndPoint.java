package me.gamerduck.rest.endpoints;

/**
 * These endpoints will be under the path of /test/{uuid}
 */
public abstract class TestEndPoint extends Endpoint {

    abstract public String jsonResponse(String id);

}
