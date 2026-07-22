import * as THREE from 'three';
import { OrbitControls } from 'three/addons/controls/OrbitControls.js';

const canvas = document.getElementById('planetCanvas');
const viewport = document.querySelector('.viewport');
const menuToggle = document.getElementById('menuToggle');
const sideMenu = document.getElementById('sideMenu');
const worldMenuToggle = document.getElementById('worldMenuToggle');
const worldMenuGroup = document.getElementById('worldMenuGroup');
const contentView = document.getElementById('contentView');
const viewEyebrow = document.getElementById('viewEyebrow');
const viewTitle = document.getElementById('viewTitle');
const mapStage = document.getElementById('mapStage');
const viewDetails = document.getElementById('viewDetails');
const previousItem = document.getElementById('previousItem');
const nextItem = document.getElementById('nextItem');
const viewButtons = document.querySelectorAll('[data-view]');

const atlasData = {
    continents: [
        {
            name: 'Dewelight',
            image: 'assets/dewelight-map.png',
            details: {
                Status: 'Descoberto',
                Regioes: '5',
                Cidades: '5',
            },
        },
    ],
    regions: [
        { name: 'Costa de Dewelight', details: { Terreno: 'Costa', Perigo: '18', Status: 'Descoberta' } },
        { name: 'Terras Centrais', details: { Terreno: 'Planicie', Perigo: '12', Status: 'Descoberta' } },
        { name: 'Bosque Sombrio', details: { Terreno: 'Floresta', Perigo: '45', Status: 'Descoberta' } },
        { name: 'Norte Fragmentado', details: { Terreno: 'Ilhas', Perigo: '28', Status: 'Descoberta' } },
        { name: 'Ilhas de Parla', details: { Terreno: 'Ilhas', Perigo: '22', Status: 'Descoberta' } },
    ],
    cities: [
        { name: 'Cidade de Dewelight', details: { Regiao: 'Costa de Dewelight', Populacao: '820', Seguranca: '68' } },
        { name: 'Landar', details: { Regiao: 'Terras Centrais', Populacao: '420', Seguranca: '56' } },
        { name: 'Sabeck', details: { Regiao: 'Costa de Dewelight', Populacao: '260', Seguranca: '42' } },
        { name: 'Fandaux', details: { Regiao: 'Bosque Sombrio', Populacao: '310', Seguranca: '50' } },
        { name: 'Parla', details: { Regiao: 'Ilhas de Parla', Populacao: '190', Seguranca: '61' } },
    ],
    others: [
        { name: 'Outros registros', details: { Familias: '5', Personagens: '8', Eventos: '3' } },
    ],
};

const viewLabels = {
    continents: 'Continentes',
    regions: 'Regioes',
    cities: 'Cidades',
    others: 'Outros',
};

let activeView = 'world';
let activeIndex = 0;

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

const planetGrid = createPlanetGrid(1.572);
planetGroup.add(planetGrid);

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

worldMenuToggle.addEventListener('click', () => {
    const isExpanded = worldMenuToggle.getAttribute('aria-expanded') === 'true';
    worldMenuToggle.setAttribute('aria-expanded', String(!isExpanded));
    worldMenuGroup.hidden = isExpanded;
});

viewButtons.forEach((button) => {
    button.addEventListener('click', () => {
        setActiveView(button.dataset.view);
    });
});

previousItem.addEventListener('click', () => {
    moveCarousel(-1);
});

nextItem.addEventListener('click', () => {
    moveCarousel(1);
});

window.addEventListener('resize', resize);

function setActiveView(view) {
    activeView = view;
    activeIndex = 0;

    viewButtons.forEach((button) => {
        button.setAttribute('aria-pressed', String(button.dataset.view === view));
    });

    if (view === 'world') {
        viewport.classList.remove('atlas-mode');
        contentView.hidden = true;
        controls.enabled = true;
        return;
    }

    viewport.classList.add('atlas-mode');
    contentView.hidden = false;
    controls.enabled = false;
    renderAtlasView();
}

function moveCarousel(direction) {
    const items = atlasData[activeView] || [];
    if (items.length <= 1) {
        return;
    }

    activeIndex = (activeIndex + direction + items.length) % items.length;
    renderAtlasView();
}

function renderAtlasView() {
    const items = atlasData[activeView] || [];
    const item = items[activeIndex];

    viewEyebrow.textContent = viewLabels[activeView] || 'Mundo';
    viewTitle.textContent = item.name;
    previousItem.disabled = items.length <= 1;
    nextItem.disabled = items.length <= 1;
    renderMapStage(item);
    renderDetails(item.details);
}

function renderMapStage(item) {
    mapStage.replaceChildren();

    if (item.image) {
        const image = document.createElement('img');
        image.src = item.image;
        image.alt = item.name;
        mapStage.appendChild(image);
        return;
    }

    const emptyMap = document.createElement('div');
    emptyMap.className = 'empty-map';
    emptyMap.textContent = item.name;
    mapStage.appendChild(emptyMap);
}

function renderDetails(details) {
    viewDetails.replaceChildren();

    Object.entries(details).forEach(([label, value]) => {
        const group = document.createElement('div');
        const term = document.createElement('dt');
        const description = document.createElement('dd');

        term.textContent = label;
        description.textContent = value;
        group.append(term, description);
        viewDetails.appendChild(group);
    });
}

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

function createPlanetGrid(radius) {
    const grid = new THREE.Group();
    const material = new THREE.LineBasicMaterial({
        color: 0xc7d8d0,
        transparent: true,
        opacity: 0.32,
        depthWrite: false,
    });

    for (let lat = -75; lat <= 75; lat += 15) {
        grid.add(createLatitudeLine(radius, THREE.MathUtils.degToRad(lat), material));
    }

    for (let lon = 0; lon < 360; lon += 15) {
        grid.add(createLongitudeLine(radius, THREE.MathUtils.degToRad(lon), material));
    }

    grid.renderOrder = 1;
    return grid;
}

function createLatitudeLine(radius, latitude, material) {
    const points = [];
    const y = radius * Math.sin(latitude);
    const ringRadius = radius * Math.cos(latitude);

    for (let i = 0; i <= 160; i++) {
        const angle = (i / 160) * Math.PI * 2;
        points.push(new THREE.Vector3(ringRadius * Math.cos(angle), y, ringRadius * Math.sin(angle)));
    }

    return new THREE.Line(new THREE.BufferGeometry().setFromPoints(points), material);
}

function createLongitudeLine(radius, longitude, material) {
    const points = [];

    for (let i = 0; i <= 160; i++) {
        const latitude = -Math.PI / 2 + (i / 160) * Math.PI;
        const cosLatitude = Math.cos(latitude);
        points.push(
            new THREE.Vector3(radius * Math.sin(longitude) * cosLatitude, radius * Math.sin(latitude), radius * Math.cos(longitude) * cosLatitude),
        );
    }

    return new THREE.Line(new THREE.BufferGeometry().setFromPoints(points), material);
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
    image.addEventListener('load', () => {
        const texture = new THREE.Texture(image);
        texture.colorSpace = THREE.SRGBColorSpace;
        texture.needsUpdate = true;
        texture.anisotropy = Math.min(8, renderer.capabilities.getMaxAnisotropy());

        const continent = new THREE.Mesh(
            createContinentPatchGeometry(1.56, 2.24, 1.34, 96, 96),
            new THREE.MeshBasicMaterial({
                map: texture,
                transparent: true,
                alphaTest: 0.02,
                depthWrite: false,
                side: THREE.DoubleSide,
            }),
        );
        continent.rotation.set(-0.69, -1.01, -0.3);
        continent.renderOrder = 2;
        planetGroup.add(continent);
    });
    image.addEventListener('error', () => {
        console.error('Nao foi possivel carregar a imagem do continente:', image.src);
    });
    image.src = 'assets/dewelight-map.png';
}

function createContinentPatchGeometry(radius, longitudeSpan, latitudeSpan, widthSegments, heightSegments) {
    const positions = [];
    const uvs = [];
    const indices = [];

    for (let y = 0; y <= heightSegments; y++) {
        const v = y / heightSegments;
        const latitude = (0.5 - v) * latitudeSpan;

        for (let x = 0; x <= widthSegments; x++) {
            const u = x / widthSegments;
            const longitude = (u - 0.5) * longitudeSpan;
            const cosLatitude = Math.cos(latitude);

            positions.push(radius * Math.sin(longitude) * cosLatitude, radius * Math.sin(latitude), radius * Math.cos(longitude) * cosLatitude);
            uvs.push(u, 1 - v);
        }
    }

    const rowLength = widthSegments + 1;
    for (let y = 0; y < heightSegments; y++) {
        for (let x = 0; x < widthSegments; x++) {
            const a = y * rowLength + x;
            const b = a + 1;
            const c = a + rowLength;
            const d = c + 1;

            indices.push(a, c, b, b, c, d);
        }
    }

    const geometry = new THREE.BufferGeometry();
    geometry.setAttribute('position', new THREE.Float32BufferAttribute(positions, 3));
    geometry.setAttribute('uv', new THREE.Float32BufferAttribute(uvs, 2));
    geometry.setIndex(indices);
    geometry.computeVertexNormals();

    return geometry;
}
