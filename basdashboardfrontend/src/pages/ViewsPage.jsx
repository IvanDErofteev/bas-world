import React, { useState } from 'react';
import './ViewsPage.css';
import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer,
  BarChart,
  Bar,
  Cell
} from 'recharts';
import HeatMap from 'react-heatmap-grid';

// Weekly click data for line charts
const mockData = {
  January: {
    tractor: [30, 45, 40, 70],
    truck: [100, 60, 80, 110],
    machinery: [10, 20, 15, 25],
  },
  February: {
    tractor: [50, 60, 55, 65],
    truck: [90, 85, 70, 95],
    machinery: [20, 22, 28, 30],
  },
  March: {
    tractor: [35, 50, 42, 75],
    truck: [120, 80, 45, 140],
    machinery: [25, 28, 30, 50],
  },
  April: {
    tractor: [40, 45, 35, 60],
    truck: [110, 70, 60, 100],
    machinery: [30, 35, 38, 55],
  }
};

const topViewedMonthlyData = {
  January: [
    { name: "Knegt 404G2", views: 310000 },
    { name: "Hitachi ZW310", views: 290000 },
    { name: "Toyota Hilux", views: 280000 },
    { name: "Renault C 520", views: 260000 },
    { name: "Reisch RHKS 120", views: 250000 }
  ],
  February: [
    { name: "Knegt 404G2", views: 330000 },
    { name: "Toyota Hilux", views: 300000 },
    { name: "Hitachi ZW310", views: 285000 },
    { name: "Reisch RHKS 120", views: 270000 },
    { name: "Renault C 520", views: 260000 }
  ],
  March: [
    { name: "Knegt 404G2", views: 401286 },
    { name: "Hitachi ZW310", views: 369282 },
    { name: "Toyota Hilux", views: 340278 },
    { name: "Reisch RHKS 120", views: 340176 },
    { name: "Renault C 520", views: 340060 }
  ],
  April: [
    { name: "Renault C 520", views: 420000 },
    { name: "Reisch RHKS 120", views: 410000 },
    { name: "Toyota Hilux", views: 405000 },
    { name: "Knegt 404G2", views: 395000 },
    { name: "Hitachi ZW310", views: 390000 }
  ]
};

const barColors = [
  '#8884d8', '#82ca9d', '#ffc658', '#ff7f50', '#a2d2ff',
  '#f4a261', '#e76f51', '#2a9d8f', '#b5838d', '#8ecae6'
];

// Heatmap labels and data
const xLabels = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"];
const yLabels = ["0-3", "3-6", "6-9", "9-12", "12-15", "15-18", "18-21", "21-24"];
const heatmapData = [
  [1300, 1200, 1100, 1050, 1320, 600, 200],
  [1500, 1300, 1600, 1100, 1700, 500, 100],
  [1600, 1400, 1500, 1700, 1900, 600, 200],
  [2400, 2200, 1700, 2400, 2700, 400, 300],
  [2100, 1900, 2000, 2300, 2500, 600, 200],
  [2000, 1700, 1300, 1800, 1700, 500, 300],
  [1800, 1500, 1200, 1400, 1200, 300, 600],
  [1500, 1300, 900, 1200, 800, 200, 900]
];

const ViewsHeatmap = () => {
  const min = Math.min(...heatmapData.flat());
  const max = Math.max(...heatmapData.flat());

  const getColor = (value) => {
    const percent = (value - min) / (max - min);
    if (percent > 0.8) return '#00796b';   // dark green
    if (percent > 0.6) return '#26a69a';   // teal
    if (percent > 0.4) return '#4db6ac';   // medium green
    if (percent > 0.2) return '#80cbc4';   // mint
    return '#e0f2f1';                      // very light mint
  };

  return (
    <div className="card chart-card heatmap-card equal-height">
      <h4 className="chart-label">Views Per Hour (CET)</h4>
      <div className="heatmap-fixed-wrapper">
        <HeatMap
          xLabels={xLabels}
          yLabels={yLabels}
          data={heatmapData}
          squares
          height={50}
          xLabelsLocation="top"
          xLabelWidth={70}
          yLabelWidth={75}
          xLabelsStyle={{
            fontSize: '12px',
            whiteSpace: 'normal',
            textAlign: 'center',
            wordWrap: 'break-word',
            lineHeight: '1.1'
          }}
          yLabelsStyle={{
            fontSize: '13px',
            textAlign: 'right',
            fontWeight: 'bold',
            lineHeight: '50px',
            paddingRight: '10px'
          }}
          cellStyle={(background, value) => {
            const percent = (value - min) / (max - min);
            return {
              background: getColor(value),
              color: percent > 0.6 ? '#fff' : '#000',
              fontSize: '13px',
              fontWeight: '600',
              border: '1px solid #ccc',
              textAlign: 'center',
              padding: '4px',
              transition: '0.2s ease',
              cursor: 'pointer'
            };
          }}
          cellRender={value => value}
        />
      </div>
    </div>
  );
};




const ViewsPage = () => {
  const [selectedMonth, setSelectedMonth] = useState('March');
  const weeks = ['Week 1', 'Week 2', 'Week 3', 'Week 4'];

  const formatData = (category) =>
    weeks.map((week, i) => ({
      week,
      clicks: mockData[selectedMonth][category][i],
    }));

  return (
    <div className="views-page">
      <div className="header-row">
        <h2>Category Click Stats</h2>
        <select
          className="month-select"
          value={selectedMonth}
          onChange={(e) => setSelectedMonth(e.target.value)}
        >
          <option>January</option>
          <option>February</option>
          <option>March</option>
          <option>April</option>
        </select>
      </div>

      <div className="grid-container">
        <div className="card chart-card">
          <ResponsiveContainer width="100%" height="85%">
            <LineChart data={formatData('tractor')} margin={{ top: 20, right: 30, left: 0, bottom: 0 }}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="week" />
              <YAxis domain={[0, 100]} />
              <Tooltip />
              <Line type="monotone" dataKey="clicks" stroke="#8884d8" strokeWidth={2} />
            </LineChart>
          </ResponsiveContainer>
          <div className="chart-label">Tractor Clicks - {selectedMonth}</div>
        </div>

        <div className="card chart-card">
          <ResponsiveContainer width="100%" height="85%">
            <LineChart data={formatData('truck')} margin={{ top: 20, right: 30, left: 0, bottom: 0 }}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="week" />
              <YAxis domain={[0, 150]} />
              <Tooltip />
              <Line type="monotone" dataKey="clicks" stroke="#4CAF50" strokeWidth={2} />
            </LineChart>
          </ResponsiveContainer>
          <div className="chart-label">Truck Clicks - {selectedMonth}</div>
        </div>

        <div className="card chart-card">
          <ResponsiveContainer width="100%" height="85%">
            <LineChart data={formatData('machinery')} margin={{ top: 20, right: 30, left: 0, bottom: 0 }}>
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="week" />
              <YAxis domain={[0, 60]} />
              <Tooltip />
              <Line type="monotone" dataKey="clicks" stroke="#FF6F61" strokeWidth={2} />
            </LineChart>
          </ResponsiveContainer>
          <div className="chart-label">Machinery Clicks - {selectedMonth}</div>
        </div>

        <div className="card chart-card equal-height">
          <ResponsiveContainer width="100%" height="100%">
            <BarChart
              layout="vertical"
              data={topViewedMonthlyData[selectedMonth]}
              margin={{ top: 20, right: 30, left: 50, bottom: 20 }}
            >
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis type="number" />
              <YAxis dataKey="name" type="category" />
              <Tooltip />
              <Bar dataKey="views">
                {topViewedMonthlyData[selectedMonth].map((entry, index) => (
                  <Cell
                    key={`cell-${index}`}
                    fill={barColors[index % barColors.length]}
                  />
                ))}
              </Bar>
            </BarChart>
          </ResponsiveContainer>
          <div className="chart-label">Top-viewed Brand-Models - {selectedMonth}</div>
        </div>

        <ViewsHeatmap />
      </div>
    </div>
  );
};

export default ViewsPage;
