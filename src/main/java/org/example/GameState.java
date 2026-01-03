package org.example;

import java.util.ArrayList;

public class GameState
{
    private String event;
    private ArrayList<PlayerData> players;
    private int playerId;

    public GameState()
    {
        event = "gameState";
        players = new ArrayList<PlayerData>();
    }

    public String getEvent() { return event; }
    public ArrayList<PlayerData> getPlayers() { return players; }

    public void addPlayer(Player player)
    {
        PlayerData playerData = new PlayerData(player);
        playerData.setId(++playerId);
        players.add(playerData);
    }

    public void update()
    {
        for (PlayerData data : players)
            data.update();
    }
}
