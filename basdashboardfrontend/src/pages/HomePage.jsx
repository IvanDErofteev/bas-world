import React from "react";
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
  Tooltip
} from "recharts";

const COLORS = ["#8884d8", "#82ca9d", "#ffc658", "#ff8042", "#8dd1e1"];

const browserData = [
  { name: "Edge", value: 37.3 },
  { name: "Firefox", value: 27.4 },
  { name: "Safari", value: 15.5 },
  { name: "Opera", value: 12.0 },
  { name: "Chrome", value: 7.8 },
];

const osData = [
  { name: "MacOS", value: 36.4 },
  { name: "iOS", value: 24.1 },
  { name: "Linux", value: 24.0 },
  { name: "Android", value: 8.5 },
  { name: "Windows", value: 6.9 },
];

const deviceData = [
  { name: "Tablet", value: 50.6 },
  { name: "Desktop", value: 36.4 },
  { name: "Mobile", value: 13.0 },
];

const clickData = [
  { name: "Details Link", clicks: 220 },
  { name: "Compare Button", clicks: 180 },
  { name: "Image Gallery", clicks: 160 },
  { name: "Contact Form", clicks: 150 },
];

const funnelData = [
  { value: 3000, name: "Viewed" },
  { value: 450, name: "Selected" },
  { value: 34, name: "Buy requested" },
];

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
  return (
    <div className="home-container">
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
              outerRadius={110}
              labelLine={true}
              label={renderCustomizedLabel}
            >
              {browserData.map((entry, index) => (
                <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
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
              outerRadius={110}
              labelLine={true}
              label={renderCustomizedLabel}
            >
              {osData.map((entry, index) => (
                <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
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
              outerRadius={110}
              labelLine={true}
              label={renderCustomizedLabel}
            >
              {deviceData.map((entry, index) => (
                <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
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
            <YAxis type="category" dataKey="name" />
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