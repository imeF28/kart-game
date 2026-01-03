package org.example;

import com.bulletphysics.linearmath.Transform;

public class PlayerData
{
    private Transform transform;
    private Player player;
    private float[] position;
    private int id;

    public PlayerData(Player player)
    {
        this.player = player;
        transform = new Transform();
        position = new float[3];
        id = 0;
    }

    public int getId() { return id; }
    public float[] getPosition() { return position; }

    public void setId(int id) { this.id = id; }

    public void update()
    {
        player.getBody().getMotionState().getWorldTransform(transform);
        transform.origin.get(position);
    }
}
