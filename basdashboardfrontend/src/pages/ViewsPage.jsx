import React, { useState } from 'react';
import './ViewsPage.css';
import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  ResponsiveContainer
} from 'recharts';

// Mock dataset for 4 months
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
        {/* Tractor */}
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

        {/* Truck */}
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

        {/* Machinery */}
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

        {/* Placeholder */}
        <div className="card placeholder large">Graph 4</div>
        <div className="card placeholder large">Graph 5</div>
      </div>
    </div>
  );
};

export default ViewsPage;
