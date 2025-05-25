import React, { useEffect, useState, useRef } from "react";
import "./HomePage.css";
import {
  PieChart,
  Pie,
  Cell,
  BarChart,
  Bar,
  FunnelChart,
  Funnel,
  LabelList,
  XAxis,
  YAxis,
  Tooltip,
} from "recharts";

import { Client } from "@stomp/stompjs";
import SockJS from "sockjs-client";

const COLORS = ["#8884d8", "#82ca9d", "#ffc658", "#ff8042", "#8dd1e1"];

const renderCustomizedLabel = ({ cx, cy, midAngle, outerRadius, name }) => {
  const RADIAN = Math.PI / 180;
  const radius = outerRadius + 40;
  const x = cx + radius * Math.cos(-midAngle * RADIAN);
  const y = cy + radius * Math.sin(-midAngle * RADIAN);

  return (
    <text
      x={x}
      y={y}
      fill="#000"
      fontSize={12}
      textAnchor={x > cx ? "start" : "end"}
      dominantBaseline="central"
    >
      {name}
    </text>
  );
};

export default function Home() {
  const [browserData, setBrowserData] = useState([]);
  const [osData, setOsData] = useState([]);
  const [deviceData, setDeviceData] = useState([]);
  const [clickData, setClickData] = useState([]);
  const [funnelData, setFunnelData] = useState([]);
  
  const clientRef = useRef(null);

  // Procesar eventos recibidos y actualizar estados
  const processEvents = (events) => {
    // Igual que antes:
    const countByField = (items, path) => {
      const counts = {};
      items.forEach((item) => {
        const value = path.split(".").reduce((obj, key) => obj?.[key], item) || "Unknown";
        counts[value] = (counts[value] || 0) + 1;
      });
      return Object.entries(counts).map(([name, value]) => ({ name, value }));
    };

    setBrowserData(countByField(events, "session.browser.name"));
    setOsData(countByField(events, "session.operating_system.name"));
    setDeviceData(countByField(events, "session.device.type"));

    const clicks = {};
    events.forEach((e) => {
      if (e.event_type && e.event_type.toLowerCase().includes("click")) {
        const itemNames = e.items?.map((i) => i.name) || ["Unknown"];
        itemNames.forEach((name) => {
          clicks[name] = (clicks[name] || 0) + 1;
        });
      }
    });
    setClickData(Object.entries(clicks).map(([name, clicks]) => ({ name, clicks })));

    setFunnelData([
      { name: "Viewed", value: events.length },
      { name: "Selected", value: events.filter(e => e.event_type === "product_selected").length + events.filter(e => e.event_type === "buy_request").length },
      { name: "Buy requested", value: events.filter(e => e.event_type === "buy_request").length },
    ]);
  };

  useEffect(() => {
    // Crear cliente STOMP con SockJS
    const socketUrl = "http://localhost:8080/ws"; // URL HTTP para SockJS

    clientRef.current = new Client({
      webSocketFactory: () => new SockJS(socketUrl),
      debug: (str) => {
        console.log("[STOMP]", str);
      },
      reconnectDelay: 5000,
      onConnect: (frame) => {
        console.log("Connected to STOMP broker");

        // Suscribirse al topic de eventos
        clientRef.current.subscribe("/topic/events", (message) => {
          if (message.body) {
            const events = JSON.parse(message.body);
            processEvents(events);
          }
        });

        // Opcional: pedir datos iniciales por HTTP o mandar mensaje al servidor STOMP para que envie datos
        // Aquí como tienes endpoint REST, puedes llamar fetch para obtener datos iniciales:
        fetch("http://localhost:8080/api/events")
          .then(res => res.json())
          .then(events => {
            processEvents(events);
          })
          .catch(console.error);
      },
      onStompError: (frame) => {
        console.error("Broker reported error: ", frame.headers["message"]);
        console.error("Details: ", frame.body);
      },
    });

    clientRef.current.activate();

    return () => {
      if (clientRef.current) {
        clientRef.current.deactivate();
      }
    };
  }, []);

  return (
    <div className="home-container">
      {/* Tus gráficos iguales */}
      <div className="charts-row">
        <div className="chart-box">
          <h3>Browser Usage Distribution</h3>
          <PieChart width={400} height={360}>
            <Tooltip />
            <Pie
              data={browserData}
              dataKey="value"
              nameKey="name"
              cx="50%"
              cy="50%"
              outerRadius={100}
              labelLine
              label={renderCustomizedLabel}
            >
              {browserData.map((entry, index) => (
                <Cell key={`cell-browser-${index}`} fill={COLORS[index % COLORS.length]} />
              ))}
            </Pie>
          </PieChart>
        </div>
        <div className="chart-box">
          <h3>Operating System Distribution</h3>
          <PieChart width={360} height={360}>
            <Tooltip />
            <Pie
              data={osData}
              dataKey="value"
              nameKey="name"
              cx="50%"
              cy="50%"
              outerRadius={100}
              labelLine
              label={renderCustomizedLabel}
            >
              {osData.map((entry, index) => (
                <Cell key={`cell-os-${index}`} fill={COLORS[index % COLORS.length]} />
              ))}
            </Pie>
          </PieChart>
        </div>
        <div className="chart-box">
          <h3>Device Usage Distribution</h3>
          <PieChart width={360} height={360}>
            <Tooltip />
            <Pie
              data={deviceData}
              dataKey="value"
              nameKey="name"
              cx="50%"
              cy="50%"
              outerRadius={100}
              labelLine
              label={renderCustomizedLabel}
            >
              {deviceData.map((entry, index) => (
                <Cell key={`cell-device-${index}`} fill={COLORS[index % COLORS.length]} />
              ))}
            </Pie>
          </PieChart>
        </div>
      </div>
      <div className="charts-row">
        <div className="chart-box">
          <h3>Clicks per Element</h3>
          <BarChart width={620} height={330} data={clickData} layout="vertical">
            <XAxis type="number" />
            <YAxis type="category" dataKey="name" width={100} />
            <Tooltip />
            <Bar dataKey="clicks" fill="#8884d8" />
          </BarChart>
        </div>
        <div className="chart-box">
          <h3>Products Information</h3>
          <FunnelChart width={460} height={380}>
            <Tooltip />
            <Funnel dataKey="value" data={funnelData} isAnimationActive>
              <LabelList
                position="right"
                fill="#000"
                stroke="none"
                dataKey="name"
                style={{ fontSize: 14 }}
              />
            </Funnel>
          </FunnelChart>
        </div>
      </div>
    </div>
  );
}
