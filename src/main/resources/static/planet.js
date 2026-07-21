import * as THREE from 'three';
import { OrbitControls } from 'three/addons/controls/OrbitControls.js';

const canvas = document.getElementById('planetCanvas');
const menuToggle = document.getElementById('menuToggle');
const sideMenu = document.getElementById('sideMenu');

const scene = new THREE.Scene();
const camera = new THREE.PerspectiveCamera(45, 1, 0.1, 100);
camera.position.set(0, 0.22, 4.35);
scene.add(camera);

const renderer = new THREE.WebGLRenderer({
    canvas,
    antialias: true,
    alpha: true,
    preserveDrawingBuffer: true,
});
renderer.setClearColor(0x000000, 0);
renderer.outputColorSpace = THREE.SRGBColorSpace;
renderer.toneMapping = THREE.ACESFilmicToneMapping;
renderer.toneMappingExposure = 1.05;

const controls = new OrbitControls(camera, canvas);
controls.enableDamping = true;
controls.dampingFactor = 0.08;
controls.enablePan = false;
controls.rotateSpeed = 0.56;
controls.zoomSpeed = 0.72;
controls.minDistance = 2.45;
controls.maxDistance = 6.2;

const planetGroup = new THREE.Group();
planetGroup.rotation.set(-0.18, -0.56, 0);
scene.add(planetGroup);

const ocean = new THREE.Mesh(
    new THREE.SphereGeometry(1.55, 128, 128),
    new THREE.MeshStandardMaterial({
        color: 0x135a7a,
        roughness: 0.82,
        metalness: 0.02,
    }),
);
planetGroup.add(ocean);

const atmosphere = new THREE.Mesh(
    new THREE.SphereGeometry(1.59, 96, 96),
    new THREE.MeshBasicMaterial({
        color: 0x6fb8ce,
        transparent: true,
        opacity: 0.13,
        blending: THREE.AdditiveBlending,
        side: THREE.BackSide,
    }),
);
planetGroup.add(atmosphere);

const stars = createStars();
scene.add(stars);

scene.add(new THREE.AmbientLight(0x8bb4c6, 1.45));

const sun = new THREE.DirectionalLight(0xffecd0, 3.2);
sun.position.set(-4, 3, 6);
scene.add(sun);

const fillLight = new THREE.DirectionalLight(0x6fa6c0, 0.9);
fillLight.position.set(4, -2, -3);
scene.add(fillLight);

loadContinentLayer();
resize();
animate();

menuToggle.addEventListener('click', () => {
    const isOpen = sideMenu.classList.toggle('open');
    menuToggle.classList.toggle('open', isOpen);
    menuToggle.setAttribute('aria-expanded', String(isOpen));
    sideMenu.setAttribute('aria-hidden', String(!isOpen));
});

window.addEventListener('resize', resize);

function resize() {
    const width = window.innerWidth;
    const height = window.innerHeight;
    const pixelRatio = Math.min(window.devicePixelRatio || 1, 2);

    camera.aspect = width / height;
    camera.updateProjectionMatrix();
    renderer.setPixelRatio(pixelRatio);
    renderer.setSize(width, height, false);
}

function animate() {
    requestAnimationFrame(animate);
    controls.update();
    stars.rotation.y += 0.00018;
    renderer.render(scene, camera);
}

function createStars() {
    const count = 1100;
    const positions = new Float32Array(count * 3);

    for (let i = 0; i < count; i++) {
        const radius = 18 + Math.random() * 22;
        const theta = Math.random() * Math.PI * 2;
        const phi = Math.acos(THREE.MathUtils.randFloatSpread(2));
        const index = i * 3;

        positions[index] = radius * Math.sin(phi) * Math.cos(theta);
        positions[index + 1] = radius * Math.sin(phi) * Math.sin(theta);
        positions[index + 2] = radius * Math.cos(phi);
    }

    const geometry = new THREE.BufferGeometry();
    geometry.setAttribute('position', new THREE.BufferAttribute(positions, 3));

    return new THREE.Points(
        geometry,
        new THREE.PointsMaterial({
            color: 0xf0eadc,
            size: 0.045,
            transparent: true,
            opacity: 0.82,
            sizeAttenuation: true,
        }),
    );
}

function createSoftParticleTexture() {
    const size = 64;
    const textureCanvas = document.createElement('canvas');
    const textureCtx = textureCanvas.getContext('2d');
    textureCanvas.width = size;
    textureCanvas.height = size;

    const gradient = textureCtx.createRadialGradient(size / 2, size / 2, 0, size / 2, size / 2, size / 2);
    gradient.addColorStop(0, 'rgba(255, 255, 255, 1)');
    gradient.addColorStop(0.32, 'rgba(255, 255, 255, 0.46)');
    gradient.addColorStop(1, 'rgba(255, 255, 255, 0)');
    textureCtx.fillStyle = gradient;
    textureCtx.fillRect(0, 0, size, size);

    const texture = new THREE.CanvasTexture(textureCanvas);
    texture.colorSpace = THREE.SRGBColorSpace;
    return texture;
}

function loadContinentLayer() {
    const image = new Image();
    image.src = 'assets/dewelight-map.jfif';
    image.addEventListener('load', () => {
        const texture = new THREE.CanvasTexture(createContinentTexture(image));
        texture.colorSpace = THREE.SRGBColorSpace;
        texture.anisotropy = Math.min(8, renderer.capabilities.getMaxAnisotropy());

        const continent = new THREE.Mesh(
            new THREE.SphereGeometry(1.562, 128, 128),
            new THREE.MeshBasicMaterial({
                map: texture,
                transparent: true,
                depthWrite: false,
            }),
        );
        planetGroup.add(continent);
    });
}

function createContinentTexture(image) {
    const sourceCanvas = document.createElement('canvas');
    const sourceCtx = sourceCanvas.getContext('2d', { willReadFrequently: true });
    sourceCanvas.width = image.width;
    sourceCanvas.height = image.height;
    sourceCtx.drawImage(image, 0, 0);

    const sourcePixels = sourceCtx.getImageData(0, 0, image.width, image.height).data;
    const textureCanvas = document.createElement('canvas');
    const textureCtx = textureCanvas.getContext('2d');
    const width = 1536;
    const height = 768;
    textureCanvas.width = width;
    textureCanvas.height = height;

    let landMask = new Uint8Array(width * height);
    const texture = textureCtx.createImageData(width, height);
    const data = texture.data;
    const bounds = {
        minLon: -30,
        maxLon: 60,
        minLat: -42,
        maxLat: 28,
    };

    for (let y = 0; y < height; y++) {
        const lat = 90 - (y / height) * 180;

        if (lat < bounds.minLat || lat > bounds.maxLat) {
            continue;
        }

        for (let x = 0; x < width; x++) {
            const lon = (x / width) * 360 - 180;

            if (lon < bounds.minLon || lon > bounds.maxLon) {
                continue;
            }

            const source = worldToSource(lon, lat, bounds, image.width, image.height);
            if (isLandPixel(source.u, source.v, sourcePixels, image.width, image.height)) {
                landMask[y * width + x] = 1;
            }
        }
    }

    landMask = fillEnclosedWater(landMask, width, height);
    landMask = closeSmallHoles(landMask, width, height);

    for (let y = 0; y < height; y++) {
        for (let x = 0; x < width; x++) {
            if (!landMask[y * width + x]) {
                continue;
            }

            const coast = isMaskCoastline(x, y, landMask, width, height);
            const index = (y * width + x) * 4;

            if (coast) {
                data[index] = 230;
                data[index + 1] = 222;
                data[index + 2] = 184;
                data[index + 3] = 240;
            } else {
                data[index] = 177;
                data[index + 1] = 154;
                data[index + 2] = 105;
                data[index + 3] = 185;
            }
        }
    }

    textureCtx.putImageData(texture, 0, 0);
    return textureCanvas;
}

function closeSmallHoles(mask, width, height) {
    const next = new Uint8Array(mask);

    for (let y = 2; y < height - 2; y++) {
        for (let x = 2; x < width - 2; x++) {
            const index = y * width + x;

            if (mask[index]) {
                continue;
            }

            let neighbors = 0;
            for (let oy = -2; oy <= 2; oy++) {
                for (let ox = -2; ox <= 2; ox++) {
                    if (ox === 0 && oy === 0) {
                        continue;
                    }

                    neighbors += mask[(y + oy) * width + x + ox];
                }
            }

            if (neighbors >= 17) {
                next[index] = 1;
            }
        }
    }

    return next;
}

function fillEnclosedWater(mask, width, height) {
    const visited = new Uint8Array(width * height);
    const queue = [];

    for (let x = 0; x < width; x++) {
        addWaterToQueue(x, 0, mask, visited, queue, width, height);
        addWaterToQueue(x, height - 1, mask, visited, queue, width, height);
    }

    for (let y = 0; y < height; y++) {
        addWaterToQueue(0, y, mask, visited, queue, width, height);
        addWaterToQueue(width - 1, y, mask, visited, queue, width, height);
    }

    for (let i = 0; i < queue.length; i++) {
        const index = queue[i];
        const x = index % width;
        const y = Math.floor(index / width);

        addWaterToQueue(x + 1, y, mask, visited, queue, width, height);
        addWaterToQueue(x - 1, y, mask, visited, queue, width, height);
        addWaterToQueue(x, y + 1, mask, visited, queue, width, height);
        addWaterToQueue(x, y - 1, mask, visited, queue, width, height);
    }

    const next = new Uint8Array(mask);
    for (let i = 0; i < next.length; i++) {
        if (!next[i] && !visited[i]) {
            next[i] = 1;
        }
    }

    return next;
}

function addWaterToQueue(x, y, mask, visited, queue, width, height) {
    if (x < 0 || y < 0 || x >= width || y >= height) {
        return;
    }

    const index = y * width + x;
    if (mask[index] || visited[index]) {
        return;
    }

    visited[index] = 1;
    queue.push(index);
}

function isMaskCoastline(x, y, mask, width, height) {
    const steps = [1, 2, 3];
    return steps.some((step) => {
        return (
            !sampleMask(x + step, y, mask, width, height) ||
            !sampleMask(x - step, y, mask, width, height) ||
            !sampleMask(x, y + step, mask, width, height) ||
            !sampleMask(x, y - step, mask, width, height) ||
            !sampleMask(x + step, y + step, mask, width, height) ||
            !sampleMask(x - step, y - step, mask, width, height)
        );
    });
}

function sampleMask(x, y, mask, width, height) {
    if (x < 0 || y < 0 || x >= width || y >= height) {
        return 0;
    }

    return mask[y * width + x];
}

function worldToSource(lon, lat, bounds, imageWidth, imageHeight) {
    const x = (lon - bounds.minLon) / (bounds.maxLon - bounds.minLon);
    const y = (bounds.maxLat - lat) / (bounds.maxLat - bounds.minLat);

    return {
        u: x * imageWidth,
        v: y * imageHeight * 0.84,
    };
}

function isCoastline(u, v, pixels, width, height) {
    const steps = [4, 9, 14];
    return steps.some((step) => {
        return (
            !isLandPixel(u + step, v, pixels, width, height) ||
            !isLandPixel(u - step, v, pixels, width, height) ||
            !isLandPixel(u, v + step, pixels, width, height) ||
            !isLandPixel(u, v - step, pixels, width, height) ||
            !isLandPixel(u + step, v + step, pixels, width, height) ||
            !isLandPixel(u - step, v - step, pixels, width, height)
        );
    });
}

function isLandPixel(u, v, pixels, width, height) {
    if (u < 0 || v < 0 || u >= width || v >= height * 0.84) {
        return false;
    }

    const color = samplePixel(u, v, pixels, width);
    if (isMapDecoration(color)) {
        return nearbyLandRatio(u, v, pixels, width, height) >= 0.42;
    }

    return !isWaterPixel(color);
}

function nearbyLandRatio(u, v, pixels, width, height) {
    let land = 0;
    let total = 0;

    for (let oy = -24; oy <= 24; oy += 8) {
        for (let ox = -24; ox <= 24; ox += 8) {
            if (ox === 0 && oy === 0) {
                continue;
            }

            const x = u + ox;
            const y = v + oy;
            if (x < 0 || y < 0 || x >= width || y >= height * 0.84) {
                continue;
            }

            const color = samplePixel(x, y, pixels, width);
            if (isMapDecoration(color)) {
                continue;
            }

            total++;
            if (!isWaterPixel(color)) {
                land++;
            }
        }
    }

    return total === 0 ? 0 : land / total;
}

function samplePixel(u, v, pixels, width) {
    const x = Math.max(0, Math.min(width - 1, Math.floor(u)));
    const y = Math.max(0, Math.floor(v));
    const index = (y * width + x) * 4;

    return {
        r: pixels[index],
        g: pixels[index + 1],
        b: pixels[index + 2],
    };
}

function isWaterPixel(color) {
    const average = (color.r + color.g + color.b) / 3;
    const tealOrBlue = color.g > color.r + 10 && color.b > color.r + 14 && color.b > 64 && color.g > 58;
    const brightFoam = average > 185 && color.b >= color.r && color.g >= color.r * 0.92;

    return tealOrBlue || brightFoam;
}

function isMapDecoration(color) {
    const redLabel = color.r > 145 && color.g < 120 && color.b < 120;
    const titleWhite = color.r > 215 && color.g > 215 && color.b > 210;
    const darkInk = color.r < 72 && color.g < 72 && color.b < 72;
    return redLabel || titleWhite || darkInk;
}
