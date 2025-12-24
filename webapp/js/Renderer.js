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

        this.renderer = new THREE.WebGLRenderer({antialias: true});
        document.body.appendChild(this.renderer.domElement);
    }

    render()
    {
        this.renderer.render(this.scene, this.camera);
    }
}
export default Renderer;