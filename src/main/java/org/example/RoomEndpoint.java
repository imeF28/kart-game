package org.example;

import jakarta.websocket.*;
import jakarta.websocket.server.*;

@ServerEndpoint("/echo")
public class RoomEndpoint
{
    @OnOpen
    public void onOpen(Session session)
    {
        System.out.println("Hello");
    }

}
