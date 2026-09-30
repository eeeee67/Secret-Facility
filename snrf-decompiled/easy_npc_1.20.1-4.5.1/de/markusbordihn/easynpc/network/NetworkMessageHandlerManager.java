/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package de.markusbordihn.easynpc.network;

import de.markusbordihn.easynpc.network.ClientNetworkMessageHandlerInterface;
import de.markusbordihn.easynpc.network.ServerNetworkMessageHandlerInterface;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NetworkMessageHandlerManager {
    private static final Logger log = LogManager.getLogger((String)"Easy NPC");
    private static ServerNetworkMessageHandlerInterface serverNetworkMessageHandlerInterface;
    private static ClientNetworkMessageHandlerInterface clientNetworkMessageHandlerInterface;

    private NetworkMessageHandlerManager() {
    }

    public static void registerServerHandler(ServerNetworkMessageHandlerInterface networkMessageHandler) {
        log.info("{} Server Network Message Handler ...", (Object)"\ud83d\udde3 Register Easy NPC");
        serverNetworkMessageHandlerInterface = networkMessageHandler;
    }

    public static ServerNetworkMessageHandlerInterface getServerHandler() {
        return serverNetworkMessageHandlerInterface;
    }

    public static void registerClientHandler(ClientNetworkMessageHandlerInterface clientNetworkMessageHandlerInterface) {
        log.info("{} Client Network Message Handler ...", (Object)"\ud83d\udde3 Register Easy NPC");
        NetworkMessageHandlerManager.clientNetworkMessageHandlerInterface = clientNetworkMessageHandlerInterface;
    }

    public static ClientNetworkMessageHandlerInterface getClientHandler() {
        return clientNetworkMessageHandlerInterface;
    }
}

