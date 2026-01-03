import * as THREE from "https://cdnjs.cloudflare.com/ajax/libs/three.js/0.180.0/three.module.js";
import Renderer from "./Renderer.js";
import SocketHandler from "./SocketHandler.js";
import PlayersHandler from "./PlayersHandler.js";

class Game
{
    renderer;

    constructor()
    {
        const socket = new WebSocket("ws://localhost/test");

        const socketHandler = new SocketHandler(socket);

        socketHandler.on("test", (data) => console.log(data.message));

        this.renderer = new Renderer();
        const playersHandler = new PlayersHandler(socketHandler, this.renderer);

        this.update();
    }

    update()
    {
        this.renderer.render();
        requestAnimationFrame(() => this.update());
    }
}

export default Game;
