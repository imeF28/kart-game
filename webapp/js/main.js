import * as THREE from "https://cdnjs.cloudflare.com/ajax/libs/three.js/0.180.0/three.module.js";
import Renderer from "./Renderer.js";

class Main
{
    static renderer;

    static main()
    {
        const socket = new WebSocket("ws://localhost/test");
        socket.addEventListener("open", () => {
            socket.send(JSON.stringify({
                event: "test",
                message: "hey"
            }));
        });

        socket.addEventListener("message", message => {
            const data = JSON.parse(message.data);
            switch (data.event)
            {
            case "test":
                console.log(data.message);
                break;
            default:
                console.error("Unhandled event: " + event);
                break;
            }
            // console.log(data);
        });



        this.renderer = new Renderer();

        this.update();
    }

    static update()
    {
        this.renderer.render();
        requestAnimationFrame(() => this.update);
    }
}

Main.main();
