package org.example;

import com.bulletphysics.collision.shapes.BoxShape;
import com.bulletphysics.dynamics.RigidBody;
import com.bulletphysics.linearmath.DefaultMotionState;

import javax.vecmath.Vector3f;
import java.io.IOException;

public class Player
{
    private ConnectionWebsocket websocket;
    private RigidBody body;

    public Player(ConnectionWebsocket websocket)
    {
        this.websocket = websocket;
        body = new RigidBody(1, new DefaultMotionState(),
                new BoxShape(new Vector3f(0.5f, 0.5f, 0.5f)));
    }

    public RigidBody getBody() { return body; }

    public void handleInput()
    {

    }

    public void sendTo(String message)
    {
        try
        {
            websocket.session.getBasicRemote().sendText(message);
        }
        catch (Exception e) {
            System.out.println("Message send exception: " + e);
        }
    }

    public void sendTo(Object message)
    {
        try
        {
            websocket.session.getBasicRemote().sendObject(message);
        }
        catch (Exception e) {
            System.out.println("Message send exception: " + e);
        }
    }
}
