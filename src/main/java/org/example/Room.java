package org.example;

import org.ode4j.ode.DBody;
import org.ode4j.ode.DWorld;
import org.ode4j.ode.OdeHelper;

public class Room
{
    public Room()
    {
        DWorld world = OdeHelper.createWorld();
        world.setGravity(0, -10, 0);

        DBody body = OdeHelper.createBody(world);
        System.out.println(body.getPosition());

        world.quickStep(3);

        System.out.println(body.getPosition());

        world.quickStep(3000);

        System.out.println(body.getPosition());
    }
}
