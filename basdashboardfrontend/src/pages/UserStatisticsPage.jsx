import React, { useEffect, useRef } from 'react';
import L from 'leaflet';
import 'leaflet/dist/leaflet.css';
import 'leaflet.heat';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';
import { getAllEvents } from '../apis/EventAPI';
import "./UserStatisticsPage.css";

const UserStatisticsPage = () => {
    const mapRef = useRef(null);
    const heatLayerRef = useRef(null);
    const clientRef = useRef(null);

    // Función para extraer y preparar los datos para heatmap desde los eventos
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

        // La capa heat espera un array de [lat, lng, intensity], aquí uso 1 para intensidad fija
        return rawLocations.map(([lat, lng]) => [lat, lng, 1]);
    };

    // Función para actualizar heatmap con nuevos datos
    const updateHeatmap = (events) => {
        const heatData = prepareHeatData(events);

        if (!mapRef.current) return;

        // Si heatLayer existe, quitarla primero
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
        // Inicializar mapa solo una vez
        if (!mapRef.current) {
            mapRef.current = L.map('map').setView([54, 15], 4);

            L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                attribution: '&copy; OpenStreetMap contributors'
            }).addTo(mapRef.current);
        }

        // Cargar datos iniciales
        getAllEvents()
            .then(res => {
                updateHeatmap(res.data);
            })
            .catch(err => {
                console.error("Error loading events:", err);
            });

        // Conectar WebSocket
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

        // Cleanup al desmontar
        return () => {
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
        <div>
            <h2>Heatmap of User Locations</h2>
            <div id="map" style={{ height: '650px' }}></div>
        </div>
    );
};

export default UserStatisticsPage;
