import * as THREE from "https://cdnjs.cloudflare.com/ajax/libs/three.js/0.180.0/three.module.js";

class PlayersHandler
{
    scene;
    players;

    constructor(socketHandler, renderer)
    {
        // Three.js connection
        this.scene = renderer.scene;

        this.players = {};

        // Register player events
        socketHandler.on("gameState", (data) =>
        {
            // console.log(JSON.stringify(data));
            this.addPlayers(data);
            this.updatePlayers(data);
        });
    }

    addPlayers(data)
    {
        data.players.forEach(player =>
        {
            const id = player.id;
            if (!this.players[id])
            {
                this.players[id] = new THREE.Mesh(
                    new THREE.BoxGeometry(1, 1, 1),
                    new THREE.MeshBasicMaterial({ color: 0xffffff })
                );
                this.scene.add(this.players[id]);
            }
        });
    }

    updatePlayers(data)
    {
        data.players.forEach(player =>
        {
            const id = player.id;
            this.players[id].position.x = player.position[0];
            this.players[id].position.y = player.position[1];
            this.players[id].position.z = player.position[2];
        })
    }
}

export default PlayersHandler;