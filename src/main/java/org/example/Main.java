package org.example;

import jakarta.websocket.server.ServerContainer;
import org.eclipse.jetty.ee11.servlet.DefaultServlet;
import org.eclipse.jetty.ee11.servlet.ServletContextHandler;
import org.eclipse.jetty.ee11.webapp.WebAppContext;
import org.eclipse.jetty.ee11.websocket.jakarta.server.config.JakartaWebSocketServletContainerInitializer;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.handler.ContextHandlerCollection;

public class Main
{
    public static void main(String[] args) throws Exception
    {
        Server server = new Server(80);

        ContextHandlerCollection handlers = new ContextHandlerCollection();
        server.setHandler(handlers);

        ServletContextHandler context = new ServletContextHandler();
        handlers.addHandler(context);

        // Static
        context.setBaseResourceAsString("webapp");
        context.addServlet(DefaultServlet.class, "/");
        // context.addServlet(MyServlet.class, "/");

        JakartaWebSocketServletContainerInitializer.configure(context, null);
        context.addServlet(WebsocketInitializer.class, "/test");
        System.out.println(context.getServletContext());

        // Static files
//        WebAppContext webApp = new WebAppContext();
//        webApp.setContextPath("/");
//        webApp.setWar("/webapp");
//        handlers.addHandler(webApp);



        new Room();

        System.out.println("Server starting");
        server.start();
        server.join();
    }
}