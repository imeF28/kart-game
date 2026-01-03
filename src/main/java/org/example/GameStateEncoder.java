package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.websocket.Encoder;

public class GameStateEncoder implements Encoder.Text<GameState>
{
    public String encode(GameState gameState)
    {
        try
        {
            return new ObjectMapper().writeValueAsString(gameState);
        }
        catch (Exception e)
        {
            System.out.println("Failed to convert to JSON: " + e);
            return "";
        }
    }
}
