
import L from 'leaflet';
import { useEffect } from 'react';
import 'leaflet/dist/leaflet.css'; // Import Leaflet CSS
import 'leaflet.heat'; // Import the heatmap plugin
import React from 'react';

const UserStatisticsFullPage = () => {
    useEffect(() => {
        // Initialize the map
        const map = L.map('map').setView([54, 15], 4);

        // Add the OpenStreetMap tile layer
        L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
            attribution: '&copy; OpenStreetMap contributors'
        }).addTo(map);

        // Mock user data with lat, lon, and user count (weight)
        const heatData = [
            [48.8566, 2.3522, 1000],  // Paris, 1000 users
            [52.52, 13.405, 800],     // Berlin, 800 users
            [41.9028, 12.4964, 600],  // Rome, 600 users
            [51.5074, -0.1278, 1200], // London, 1200 users
            [55.7558, 37.6173, 950],  // Moscow, 950 users
            [40.7128, -74.0060, 1500], // New York, 1500 users
            [48.1351, 11.5820, 700],  // Munich, 700 users
            [59.9343, 30.3351, 650],  // Saint Petersburg, 650 users
            [52.3676, 4.9041, 1100],  // Amsterdam, 1100 users
            [52.0705, 4.3007, 500],   // Rotterdam, 500 users
            [53.2194, 6.5665, 550],   // Groningen, 550 users
            [52.0907, 5.1214, 450],   // Utrecht, 450 users
            [51.4416, 5.4697, 600],   // Eindhoven, 600 users
            [51.9228, 4.4818, 950],   // Antwerp, 950 users
        ];

        // Add heat layer with dynamic intensity
        L.heatLayer(heatData, { radius: 25, blur: 15, maxZoom: 17 }).addTo(map);

    }, []);

    return (
        <div>
            <h2>Heatmap of User Locations</h2>
            <div id="map" style={{ height: '650px' }}></div>
        </div>
    );
};

export default UserStatisticsFullPage;
