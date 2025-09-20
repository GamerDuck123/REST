package me.gamerduck.rest.endpoints;

import net.minecraft.world.level.Level;

/**
 * These endpoints will be under the path of /level/{name}
 */
public abstract class WorldEndPoint extends Endpoint {

    abstract public String jsonResponse(Level server);

}
