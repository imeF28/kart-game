package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.websocket.DeploymentException;
import jakarta.websocket.server.ServerContainer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class WebsocketInitializer extends HttpServlet
{
    private static final Logger log = LoggerFactory.getLogger(WebsocketInitializer.class);

    public void init() throws ServletException
    {
        try
        {
            // Retrieve the ServerContainer from the ServletContext attributes.
            System.out.println(getServletContext());
            ServerContainer container = (ServerContainer)getServletContext().getAttribute(ServerContainer.class.getName());

            // Configure the ServerContainer.
            container.setDefaultMaxTextMessageBufferSize(128 * 1024);
            container.setDefaultMaxSessionIdleTimeout(5 * 60 * 1000);

            // Simple registration of your WebSocket endpoints.
            container.addEndpoint(ConnectionWebsocket.class);

        }
        catch (DeploymentException x)
        {
            log.error("e: ", x);
            // throw new ServletException(x);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
    {
        response.setContentType("text/html");
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().println("Websocket Endpoint");
    }
}
