package org.example;

import com.bulletphysics.collision.broadphase.BroadphaseInterface;
import com.bulletphysics.collision.broadphase.DbvtBroadphase;
import com.bulletphysics.collision.dispatch.CollisionDispatcher;
import com.bulletphysics.collision.dispatch.DefaultCollisionConfiguration;
import com.bulletphysics.collision.shapes.BoxShape;
import com.bulletphysics.collision.shapes.SphereShape;
import com.bulletphysics.dynamics.DiscreteDynamicsWorld;
import com.bulletphysics.dynamics.RigidBody;
import com.bulletphysics.dynamics.constraintsolver.SequentialImpulseConstraintSolver;
import com.bulletphysics.linearmath.DefaultMotionState;
import com.bulletphysics.linearmath.Transform;

import javax.vecmath.Vector3f;
import java.util.ArrayList;

public class Room extends Thread
{
    private DiscreteDynamicsWorld world;
    private final ArrayList<Player> players;
    private volatile boolean running;
    private long steps;
    private GameState gameState;

    public Room()
    {
        players = new ArrayList<>();

        // Physics
        world = setupWorld();

        RigidBody rb = new RigidBody(0, new DefaultMotionState(),
                new BoxShape(new Vector3f(10f, 0.5f, 10f)));
        world.addRigidBody(rb);


        gameState = new GameState();
        steps = 0;
    }

    private DiscreteDynamicsWorld setupWorld()
    {
        BroadphaseInterface broadphase = new DbvtBroadphase();
        DefaultCollisionConfiguration collisionConfig = new DefaultCollisionConfiguration();
        CollisionDispatcher dispatcher = new CollisionDispatcher(collisionConfig);
        SequentialImpulseConstraintSolver solver = new SequentialImpulseConstraintSolver();
        DiscreteDynamicsWorld w = new DiscreteDynamicsWorld(
                dispatcher,
                broadphase,
                solver,
                collisionConfig
        );

        w.setGravity(new Vector3f(0, -10, 0));



        return w;
    }

    public Player addPlayer(ConnectionWebsocket websocket)
    {
        Player player = new Player(websocket);
        players.add(player);
        gameState.addPlayer(player);

        world.addRigidBody(player.getBody());

        // START
        if (players.size() == 3)
        {
            System.out.println("start");
            running = true;
            init();
            start();
        }

        System.out.println("Joined");

        return player;
    }

    private void init()
    {

    }

    private void update()
    {
        for (Player player : players)
        {
            player.handleInput();
            if (steps % 4 == 0)
            {
                gameState.update();
                player.sendTo(gameState);

                Transform t = new Transform();
                player.getBody().getMotionState().getWorldTransform(t);
                System.out.println(t.origin.y);
            }
        }
        world.stepSimulation(1.0f/60);
        steps++;
    }

    private void broadcast(String message)
    {
        for (Player player : players)
            player.sendTo(message);
    }

    private void broadcast(Object message)
    {
        for (Player player : players)
            player.sendTo(message);
    }

    private void reset()
    {
        world = setupWorld();

        // TBD
    }

    @Override
    public void run()
    {
        while (running)
        {
            update();

            try
            {
                Thread.sleep(1000/60);
            }
            catch (Exception e)
            {
                running = false;
                System.out.println("Error: " + e);
            }

        }
    }
}
