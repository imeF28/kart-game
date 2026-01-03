import * as THREE from "https://cdnjs.cloudflare.com/ajax/libs/three.js/0.180.0/three.module.js";

class Renderer
{
    renderer;
    scene;
    camera;

    constructor(scene, camera)
    {
        this.scene = new THREE.Scene();
        this.camera = new THREE.PerspectiveCamera(75, window.innerWidth / window.innerHeight, 0.1, 1000);
        this.camera.position.x = 10;
        this.camera.position.y = 10;
        this.camera.position.z = 10;
        this.camera.lookAt(0, 0, 0);

        this.renderer = new THREE.WebGLRenderer({ antialias: true });
        this.renderer.setSize(window.innerWidth, window.innerHeight);
        document.body.appendChild(this.renderer.domElement);
    }

    render()
    {
        if (canvas.clientWidth != canvas.width || canvas.clientHeight != canvas.height)
            this.renderer.setSize(canvas.innerWidth, canvas.innerHeight);
        this.camera.aspect = window.innerWidth / window.innerHeight;
        this.camera.updateProjectionMatrix();
        this.renderer.render(this.scene, this.camera);
    }

    renderLoop()
    {
        this.renderer.setAnimationLoop(() => this.render());
    }
}
export default Renderer;