/** Кеширует оболочку PWA. При изменении ресурсов увеличивается версия кеша. */
const CACHE_NAME = 'pwa-todolist-v2';
const ASSETS = [
    './', './index.html', './css/style.css', './js/app.js',
    './manifest.json', './icons/icon-192.png', './icons/icon-512.png'
].map(path => new URL(path, self.registration.scope).href);

self.addEventListener('install', event => {
    event.waitUntil(caches.open(CACHE_NAME).then(cache => cache.addAll(ASSETS)));
});

self.addEventListener('activate', event => {
    event.waitUntil((async () => {
        const keys = await caches.keys();
        await Promise.all(keys
            .filter(key => key.startsWith('pwa-todolist-') && key !== CACHE_NAME)
            .map(key => caches.delete(key)));
        await self.clients.claim();
    })());
});

self.addEventListener('fetch', event => {
    const { request } = event;
    if (request.method !== 'GET') return;
    if (!ASSETS.includes(request.url) && request.mode !== 'navigate') return;

    event.respondWith((async () => {
        const cache = await caches.open(CACHE_NAME);
        const cached = await cache.match(request);
        if (cached) return cached;
        try {
            return await fetch(request);
        } catch {
            if (request.mode === 'navigate') return cache.match(ASSETS[1]);
            return new Response('Ресурс недоступен офлайн', { status: 503 });
        }
    })());
});
