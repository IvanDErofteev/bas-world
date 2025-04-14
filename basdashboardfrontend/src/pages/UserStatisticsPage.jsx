import React, { useEffect } from 'react';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import 'leaflet.heat';
import { getAllEvents } from '../apis/EventAPI';

const UserStatisticsPage = () => {
    useEffect(() => {
        // Wait for DOM to be ready before rendering map
        const mapContainer = document.getElementById('map');
        if (!mapContainer) return;

        // Initialize the map
        const map = L.map('map').setView([54, 15], 4);

        // Add tile layer
        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
            attribution: '&copy; OpenStreetMap contributors'
        }).addTo(map);

        // Fetch and apply heat data
        getAllEvents()
    .then((res) => {
        console.log("Raw events:", res.data);

        const rawLocations = res.data
            .map(event => {
                const geo = event.session?.geolocation;
                if (!geo || !geo.latitude || !geo.longitude) return null;

                const lat = parseFloat(geo.latitude);
                const lng = parseFloat(geo.longitude);
                if (isNaN(lat) || isNaN(lng)) return null;

                return [lat, lng];
            })
            .filter(Boolean);

        console.log("Extracted raw locations:", rawLocations);

        const locationMap = {};
        rawLocations.forEach(([lat, lng]) => {
            const key = `${lat},${lng}`;
            if (!locationMap[key]) {
                locationMap[key] = { lat, lng, count: 1 };
            } else {
                locationMap[key].count += 1;
            }
        });

        const heatData = Object.values(locationMap).map(({ lat, lng, count }) => [lat, lng, count]);

        console.log("Final heat data:", heatData);

        if (heatData.length > 0) {
            L.heatLayer(heatData, {
                radius: 25,     // tighter spots
                blur: 15,        // less blur = sharper dots
                maxZoom: 10,    // good for medium-zoom maps
                gradient: {
                    0.2: 'blue',
                    0.4: 'lime',
                    0.6: 'yellow',
                    0.8: 'orange',
                    1.0: 'red'
                }
            }).addTo(map);
        } else {
            console.warn("Heatmap is empty. No valid geolocation data.");
        }
    })
    }, []);

    return (
        <div>
            <h2>Heatmap of User Locations</h2>
            <div id="map" style={{ height: '650px' }}></div>
        </div>
    );
};

export default UserStatisticsPage;

