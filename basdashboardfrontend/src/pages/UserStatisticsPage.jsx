import React, { useEffect, useRef } from 'react';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import 'leaflet.heat';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { getAllEvents } from '../apis/EventAPI';
import PageContainer from '../components/SlideshowSettings/PageContainer';
import "./UserStatisticsPage.css";

const UserStatisticsPage = () => {
    const mapRef = useRef(null);
    const heatLayerRef = useRef(null);
    const clientRef = useRef(null);

    // Function to extract and prepare heatmap data from events
    const prepareHeatData = (events) => {
        const rawLocations = events
            .map(event => {
                const geo = event.session?.geolocation;
                if (!geo || !geo.latitude || !geo.longitude) return null;

                const lat = parseFloat(geo.latitude);
                const lng = parseFloat(geo.longitude);
                if (isNaN(lat) || isNaN(lng)) return null;

                return [lat, lng];
            })
            .filter(Boolean);

        // Heat layer expects array of [lat, lng, intensity], using 1 for fixed intensity
        return rawLocations.map(([lat, lng]) => [lat, lng, 1]);
    };

    // Function to update heatmap with new data
    const updateHeatmap = (events) => {
        const heatData = prepareHeatData(events);

        if (!mapRef.current) return;

        // If heatLayer exists, update it, otherwise create new one
        if (heatLayerRef.current) {
            heatLayerRef.current.setLatLngs(heatData);
        } else {
            heatLayerRef.current = L.heatLayer(heatData, {
                radius: 30,
                blur: 20,
                maxZoom: 10,
                max: 1,
                minOpacity: 0.1,
                gradient: {
                    0.1: 'cyan',
                    0.2: 'blue',
                    0.5: 'yellow',
                    0.7: 'orange',
                    1: 'red'
                }
            }).addTo(mapRef.current);
        }
    };

    useEffect(() => {
        // Initialize map only once
        if (!mapRef.current) {
            mapRef.current = L.map('map').setView([54, 15], 4);

            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                attribution: '&copy; OpenStreetMap contributors'
            }).addTo(mapRef.current);

            // Make map responsive
            setTimeout(() => {
                if (mapRef.current) {
                    mapRef.current.invalidateSize();
                }
            }, 100);
        }

        // Load initial data
        getAllEvents()
            .then(res => {
                updateHeatmap(res.data);
            })
            .catch(err => {
                console.error("Error loading events:", err);
            });

        // Connect WebSocket
        clientRef.current = new Client({
            webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
            reconnectDelay: 5000,
            onConnect: () => {
                clientRef.current.subscribe('/topic/events', (message) => {
                    if (message.body) {
                        const newEvents = JSON.parse(message.body);
                        updateHeatmap(newEvents);
                    }
                });
            },
            onStompError: (frame) => {
                console.error('Broker error:', frame.headers['message']);
                console.error('Details:', frame.body);
            }
        });

        clientRef.current.activate();

        // Handle window resize for map responsiveness
        const handleResize = () => {
            if (mapRef.current) {
                setTimeout(() => {
                    mapRef.current.invalidateSize();
                }, 100);
            }
        };

        window.addEventListener('resize', handleResize);

        // Cleanup on unmount
        return () => {
            window.removeEventListener('resize', handleResize);
            if (clientRef.current) {
                clientRef.current.deactivate();
            }
            if (mapRef.current) {
                mapRef.current.remove();
                mapRef.current = null;
            }
            heatLayerRef.current = null;
        };
    }, []);

    return (
        <PageContainer>
        <div className="user-statistics-page">
            <h2>User Location Heatmap</h2>
            <div className="map-container">
                <div id="map"></div>
            </div>
        </div>
        </PageContainer>
    );
};

export default UserStatisticsPage;