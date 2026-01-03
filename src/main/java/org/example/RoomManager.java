package org.example;

import java.util.ArrayList;

public class RoomManager
{
    private static final RoomManager instance = new RoomManager();

    private final ArrayList<Room> rooms;

    private RoomManager()
    {
        rooms = new ArrayList<Room>();
    }

    public static RoomManager getInstance()
    {
        return instance;
    }

    public void addRoom(Room room)
    {
        rooms.add(room);
    }

    public Room addRoom()
    {
        Room room = new Room();
        rooms.add(room);
        return room;
    }

    public ArrayList<Room> getRooms()
    {
        return rooms;
    }

    public Room getRandomRoom()
    {
        if (rooms.size() > 0)
        {
            int idx = (int) (Math.random() * rooms.size());

            return rooms.get(idx);
        }
        else
            return addRoom();
    }

    public void removeRoom(Room room)
    {
        rooms.remove(room);
    }
}
