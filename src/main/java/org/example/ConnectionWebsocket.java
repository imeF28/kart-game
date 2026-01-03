package org.example;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

import java.io.IOException;

@ServerEndpoint(
        value="/test",
        encoders={ GameStateEncoder.class },
        decoders={  }
)
public class ConnectionWebsocket
{
    Session session;
//    Player player;

    @OnOpen
    public void onOpen(Session session) throws IOException
    {
        this.session = session;

        System.out.println("Connection: " + session);

        Room room = RoomManager.getInstance().getRandomRoom();
        room.addPlayer(this);
    }

    @OnMessage
    public void onMessage(Session session, String message) throws IOException
    {
        session.getBasicRemote().sendText(message);
    }

    @OnClose
    public void onClose(Session session)
    {
        System.out.println(session + " Disconnected.");
    }
}
