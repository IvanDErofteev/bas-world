import React, { useState, useEffect } from 'react';
import './ViewsPage.css';
import {
    LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer,
    BarChart, Bar, Cell
} from 'recharts';
import HeatMap from 'react-heatmap-grid';
import { getAllEvents } from '../apis/EventAPI';

const months = [
    'January', 'February', 'March', 'April',
    'May', 'June', 'July', 'August',
    'September', 'October', 'November', 'December'
];

const barColors = ['#8884d8', '#82ca9d', '#ffc658', '#ff7f50', '#a2d2ff'];

const xLabels = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'];
const yLabels = ['0-3', '3-6', '6-9', '9-12', '12-15', '15-18', '18-21', '21-24'];

const ViewsPage = () => {
    const [selectedMonth, setSelectedMonth] = useState('March');
    const [clickData, setClickData] = useState({});
    const [topViews, setTopViews] = useState([]);
    const [heatmap, setHeatmap] = useState([]);

    // Helper to get ISO week number
    const getWeekNumber = (date) => {
        const d = new Date(Date.UTC(date.getFullYear(), date.getMonth(), date.getDate()));
        d.setUTCDate(d.getUTCDate() + 4 - (d.getUTCDay() || 7));
        const yearStart = new Date(Date.UTC(d.getUTCFullYear(), 0, 1));
        const weekNo = Math.ceil((((d - yearStart) / 86400000) + 1) / 7);
        return weekNo;
    };

    useEffect(() => {
        const fetchData = () => {
            getAllEvents()
                .then(response => {
                    const events = response.data;

                    const selectedMonthIndex = months.indexOf(selectedMonth);

                    // === FILTERED for the line charts ===
                    const filteredEvents = events.filter(event => {
                        const date = new Date(event.timestamp);
                        return date.getMonth() === selectedMonthIndex;
                    });

                    const formattedClickData = filteredEvents.reduce((acc, event) => {
                        if (event.timestamp && Array.isArray(event.items)) {
                            const date = new Date(event.timestamp);
                            const week = getWeekNumber(date);

                            event.items.forEach(item => {
                                const eventType = item.name?.toLowerCase();
                                if (!eventType) return;

                                if (!acc[eventType]) acc[eventType] = [];
                                const weekIndex = week - 1;
                                acc[eventType][weekIndex] = (acc[eventType][weekIndex] || 0) + 1;
                            });
                        }
                        return acc;
                    }, {});

                    // === ALL-TIME for Top Views ===
                    const viewCounts = {};
                    events.forEach(event => {
                        const key = event.event_name;
                        viewCounts[key] = (viewCounts[key] || 0) + 1;
                    });
                    const formattedTopViews = Object.entries(viewCounts).map(([name, views]) => ({ name, views }));

                    // === ALL-TIME for Heatmap ===
                    const heatMatrix = Array.from({ length: yLabels.length }, () =>
                        Array.from({ length: xLabels.length }, () => 0)
                    );

                    events.forEach(event => {
                        const date = new Date(event.timestamp);
                        const day = date.getDay(); // Sunday=0
                        const hour = date.getHours();

                        const col = (day + 6) % 7; // Make Monday=0
                        const row = Math.floor(hour / 3); // 3-hour blocks

                        heatMatrix[row][col]++;
                    });

                    setClickData(formattedClickData);
                    setTopViews(formattedTopViews.sort((a, b) => b.views - a.views).slice(0, 10)); // Top 10
                    setHeatmap(heatMatrix);
                })
                .catch(error => {
                    console.error('Error fetching event data:', error);
                });
        };

        fetchData();
    }, [selectedMonth]);


    const weeks = ['Week 1', 'Week 2', 'Week 3', 'Week 4'];

    const formatChartData = (type) =>
        weeks.map((week, i) => ({
            week,
            clicks: clickData[type]?.[i] || 0
        }));

    const getColor = (val, min, max) => {
        const percent = (val - min) / (max - min);
        if (percent > 0.8) return '#00796b';
        if (percent > 0.6) return '#26a69a';
        if (percent > 0.4) return '#4db6ac';
        if (percent > 0.2) return '#80cbc4';
        return '#e0f2f1';
    };

    const flatHeatmap = heatmap.flat();
    const min = Math.min(...flatHeatmap);
    const max = Math.max(...flatHeatmap);

    return (
        <div className="views-page">
            <div className="header-row">
                <h2>Analytics Overview</h2>
                <select
                    className="month-select"
                    value={selectedMonth}
                    onChange={e => setSelectedMonth(e.target.value)}
                >
                    {months.map(month => (
                        <option key={month}>{month}</option>
                    ))}
                </select>
            </div>

            <div className="grid-container">
                {['tractor', 'truck', 'machinery'].map((type, idx) => (
                    <div key={type} className="card chart-card">
                        <ResponsiveContainer width="100%" height="85%">
                            <LineChart data={formatChartData(type)}>
                                <CartesianGrid strokeDasharray="3 3" />
                                <XAxis dataKey="week" />
                                <YAxis />
                                <Tooltip />
                                <Line
                                    type="monotone"
                                    dataKey="clicks"
                                    stroke={barColors[idx]}
                                    strokeWidth={2}
                                />
                            </LineChart>
                        </ResponsiveContainer>
                        <div className="chart-label">
                            {type.charAt(0).toUpperCase() + type.slice(1)} Clicks
                        </div>
                    </div>
                ))}

                <div className="card chart-card equal-height">
                    <ResponsiveContainer width="100%" height="100%">
                        <BarChart layout="vertical" data={topViews}>
                            <XAxis type="number" />
                            <YAxis type="category" dataKey="name" />
                            <Tooltip />
                            <Bar dataKey="views">
                                {topViews.map((entry, index) => (
                                    <Cell
                                        key={entry.name}
                                        fill={barColors[index % barColors.length]}
                                    />
                                ))}
                            </Bar>
                        </BarChart>
                    </ResponsiveContainer>
                    <div className="chart-label">
                        Top Viewed Models
                    </div>
                </div>

                {heatmap.length > 0 && heatmap[0].length > 0 && (
                    <div className="card chart-card heatmap-card equal-height">
                        <h4 className="chart-label">Views Per Hour (CET)</h4>
                        <div className="heatmap-fixed-wrapper">
                            <HeatMap
                                yLabels={yLabels}
                                xLabels={xLabels}
                                squares
                                yLabelWidth={50}
                                data={heatmap}
                                height={50}
                                cellStyle={(bg, val) => ({
                                    background: getColor(val, min, max),
                                    color: val > max * 0.6 ? '#fff' : '#000',
                                    fontWeight: 'bold',
                                    fontSize: '13px',
                                    border: '1px solid #ccc',
                                    textAlign: 'center',
                                })}
                                cellRender={val => val}
                            />
                        </div>
                    </div>
                )}
            </div>
        </div>
    );
};

export default ViewsPage;
