import React, { useEffect, useState, useRef } from 'react';
import './ViewsPage.css';
import {
    LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer,
    BarChart, Bar, Cell
} from 'recharts';
import HeatMap from 'react-heatmap-grid';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

const months = [
    'January', 'February', 'March', 'April',
    'May', 'June', 'July', 'August',
    'September', 'October', 'November', 'December'
];
const shortMonths = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
const availableYears = ['2023', '2024', '2025'];
const barColors = ['#8884d8', '#82ca9d', '#ffc658', '#ff7f50', '#a2d2ff'];
const xLabels = ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'];
const yLabels = ['0-3', '3-6', '6-9', '9-12', '12-15', '15-18', '18-21', '21-24'];

const ViewsPage = () => {
    const [viewType, setViewType] = useState('Yearly');
    const [selectedTimeValue, setSelectedTimeValue] = useState('2025');
    const [events, setEvents] = useState([]);
    const [clickData, setClickData] = useState({});
    const [topViews, setTopViews] = useState([]);
    const [heatmap, setHeatmap] = useState([]);
    const [weeksInMonth, setWeeksInMonth] = useState([]);
    const clientRef = useRef(null);

    const getISOWeekNumber = (date) => {
        const d = new Date(Date.UTC(date.getFullYear(), date.getMonth(), date.getDate()));
        const dayNum = d.getUTCDay() || 7;
        d.setUTCDate(d.getUTCDate() + 4 - dayNum);
        const yearStart = new Date(Date.UTC(d.getUTCFullYear(), 0, 1));
        return Math.ceil((((d - yearStart) / 86400000) + 1) / 7);
    };

    const getISOWeekYear = (date) => {
        const d = new Date(date);
        d.setDate(d.getDate() + 3 - ((d.getDay() + 6) % 7));
        return d.getFullYear();
    };

    const getWeeksInMonth = (year, monthIndex) => {
        const weeks = [];
        const firstDay = new Date(year, monthIndex, 1);
        const lastDay = new Date(year, monthIndex + 1, 0);
        let current = new Date(firstDay);
        current.setDate(current.getDate() - ((current.getDay() + 6) % 7));

        while (current <= lastDay) {
            const week = getISOWeekNumber(current);
            const y = getISOWeekYear(current);
            const start = new Date(current);
            const end = new Date(current);
            end.setDate(start.getDate() + 6);

            if (
                (start.getMonth() === monthIndex || end.getMonth() === monthIndex) &&
                !weeks.some(w => w.week === week && w.year === y)
            ) {
                weeks.push({ week, year: y, start, end });
            }
            current.setDate(current.getDate() + 7);
        }
        return weeks;
    };

    const processEvents = (eventList) => {
        const selectedYear = viewType === 'Monthly' ? 2025 : parseInt(selectedTimeValue);
        const selectedMonthIndex = months.indexOf(selectedTimeValue);

        if (viewType === 'Monthly') {
            const weeks = getWeeksInMonth(selectedYear, selectedMonthIndex);
            setWeeksInMonth(weeks);
        }

        const filtered = eventList.filter(e => e.timestamp && Array.isArray(e.items));
        const clicks = {};
        const views = {};
        const heat = Array.from({ length: yLabels.length }, () => Array(xLabels.length).fill(0));

        filtered.forEach(event => {
            const date = new Date(event.timestamp);
            const week = getISOWeekNumber(date);
            const year = getISOWeekYear(date);
            const key = `${year}-W${week}`;

            event.items.forEach(item => {
                const type = item.category2?.toLowerCase();
                if (!type) return;
                clicks[type] ??= {};
                clicks[type][key] = (clicks[type][key] || 0) + 1;

                const brand = item.brand;
                views[brand] = (views[brand] || 0) + 1;
            });

            const day = (date.getDay() + 6) % 7;
            const hour = date.getHours();
            const row = Math.floor(hour / 3);
            heat[row][day]++;
        });

        const top = Object.entries(views).map(([name, views]) => ({ name, views }))
            .sort((a, b) => b.views - a.views).slice(0, 10);

        setClickData(clicks);
        setTopViews(top);
        setHeatmap(heat);
    };

    useEffect(() => {
        const socketUrl = 'http://localhost:8080/ws';

        clientRef.current = new Client({
            webSocketFactory: () => new SockJS(socketUrl),
            reconnectDelay: 5000,
            onConnect: () => {
                clientRef.current.subscribe('/topic/events', (message) => {
                    if (message.body) {
                        const updatedEvents = JSON.parse(message.body);
                        setEvents(updatedEvents);
                        processEvents(updatedEvents);
                    }
                });

                fetch("http://localhost:8080/api/events")
                    .then(res => res.json())
                    .then(data => {
                        setEvents(data);
                        processEvents(data);
                    })
                    .catch(console.error);
            },
            onStompError: (frame) => {
                console.error('Broker error:', frame.headers['message']);
                console.error('Details:', frame.body);
            },
        });

        clientRef.current.activate();

        return () => {
            if (clientRef.current) {
                clientRef.current.deactivate();
            }
        };
    }, [viewType, selectedTimeValue]);

    const flatHeatmap = heatmap.flat();
    const min = Math.min(...flatHeatmap);
    const max = Math.max(...flatHeatmap);
    const getColor = (val) => {
        const p = (val - min) / (max - min);
        if (p > 0.8) return '#00796b';
        if (p > 0.6) return '#26a69a';
        if (p > 0.4) return '#4db6ac';
        if (p > 0.2) return '#80cbc4';
        return '#e0f2f1';
    };

    return (
        <div className="views-page">
            {/* Header Section */}
            <div className="header-row">
                <h2>Analytics Overview</h2>
                <div className="dropdown-group">
                    <select
                        value={viewType}
                        onChange={e => {
                            const newView = e.target.value;
                            setViewType(newView);
                            setSelectedTimeValue(newView === 'Monthly' ? 'March' : '2025');
                        }}
                        className="month-select"
                    >
                        <option value="Monthly">Monthly View</option>
                        <option value="Yearly">Yearly View</option>
                    </select>
                    <select
                        value={selectedTimeValue}
                        onChange={e => setSelectedTimeValue(e.target.value)}
                        className="month-select"
                    >
                        {(viewType === 'Monthly' ? months : availableYears)
                            .map(val => <option key={val} value={val}>{val}</option>)}
                    </select>
                </div>
            </div>

            {/* Main Dashboard Grid */}
            <div className="grid-container">
                {/* Desktop Layout: Main chart (left 2/3) + Side charts (right 1/3) */}
                <div className="dashboard-layout">
                    {/* Main Chart Section - Left Side (2/3 width) */}
                    <div className="main-chart-section">
                        <div className="card chart-card combined-line-chart">
                            <ResponsiveContainer width="100%" height="90%">
                                <LineChart
                                    data={
                                        viewType === 'Monthly'
                                            ? weeksInMonth.map(({ week, year, start, end }) => ({
                                                displayLabel: `W${week}`,
                                                tooltipLabel: `W${week} (${start.toLocaleDateString()} - ${end.toLocaleDateString()})`,
                                                tractor: clickData['tractor']?.[`${year}-W${week}`] || 0,
                                                truck: clickData['truck']?.[`${year}-W${week}`] || 0,
                                                machinery: clickData['machinery']?.[`${year}-W${week}`] || 0
                                            }))
                                            : Array.from({ length: 12 }).map((_, i) => {
                                                const label = shortMonths[i];
                                                const year = selectedTimeValue;
                                                const getSum = (type) => {
                                                    return Object.entries(clickData[type] || {}).reduce((acc, [key, val]) => {
                                                        const match = key.match(/^(\d+)-W(\d+)$/);
                                                        if (!match) return acc;
                                                        const [_, y, w] = match;
                                                        if (y !== year) return acc;
                                                        const d = new Date(`${y}-01-01`);
                                                        const weekStart = new Date(d.setDate(d.getDate() + (parseInt(w) - 1) * 7));
                                                        return weekStart.getMonth() === i ? acc + val : acc;
                                                    }, 0);
                                                };
                                                return {
                                                    displayLabel: label,
                                                    tooltipLabel: `${label} ${year}`,
                                                    tractor: getSum('tractor'),
                                                    truck: getSum('truck'),
                                                    machinery: getSum('machinery'),
                                                };
                                            })
                                    }
                                    margin={{ top: 30, right: 30, left: 20, bottom: 40 }}
                                >
                                    <CartesianGrid strokeDasharray="3 3" />
                                    <XAxis
                                        dataKey="displayLabel"
                                        fontSize={12}
                                        tick={{ fontSize: 12 }}
                                    />
                                    <YAxis
                                        fontSize={12}
                                        tick={{ fontSize: 12 }}
                                    />
                                    <Tooltip
                                        labelFormatter={(value, payload) => payload?.[0]?.payload.tooltipLabel || value}
                                        contentStyle={{ fontSize: '12px' }}
                                    />
                                    <Line
                                        type="monotone"
                                        dataKey="tractor"
                                        stroke={barColors[0]}
                                        strokeWidth={2}
                                        name="Tractor Clicks"
                                        dot={{ r: 4 }}
                                    />
                                    <Line
                                        type="monotone"
                                        dataKey="truck"
                                        stroke={barColors[1]}
                                        strokeWidth={2}
                                        name="Truck Clicks"
                                        dot={{ r: 4 }}
                                    />
                                    <Line
                                        type="monotone"
                                        dataKey="machinery"
                                        stroke={barColors[2]}
                                        strokeWidth={2}
                                        name="Machinery Clicks"
                                        dot={{ r: 4 }}
                                    />
                                </LineChart>
                            </ResponsiveContainer>
                            <div className="chart-label">Combined Clicks</div>
                        </div>
                    </div>

                    {/* Side Charts Section - Right Side (1/3 width) */}
                    <div className="side-charts-section">
                        {/* Top Views Chart */}
                        <div className="card chart-card equal-height">
                            <ResponsiveContainer width="100%" height="85%">
                                <BarChart
                                    layout="vertical"
                                    data={topViews}
                                    margin={{ top: 20, right: 30, left: 20, bottom: 20 }}
                                >
                                    <XAxis
                                        type="number"
                                        fontSize={12}
                                        tick={{ fontSize: 12 }}
                                    />
                                    <YAxis
                                        type="category"
                                        dataKey="name"
                                        width={80}
                                        fontSize={11}
                                        tick={{ fontSize: 11 }}
                                    />
                                    <Tooltip
                                        formatter={(value) => [`${value}`, 'Views']}
                                        contentStyle={{ fontSize: '12px' }}
                                    />
                                    <Bar dataKey="views">
                                        {topViews.map((entry, i) => (
                                            <Cell key={entry.name} fill={barColors[i % barColors.length]} />
                                        ))}
                                    </Bar>
                                </BarChart>
                            </ResponsiveContainer>
                            <div className="chart-label">Top Models</div>
                        </div>

                        {/* Heatmap Chart */}
                        {heatmap.length > 0 && heatmap[0].length > 0 && (
                            <div className="card chart-card heatmap-card equal-height">
                                <div className="heatmap-fixed-wrapper">
                                    <HeatMap
                                        xLabels={xLabels}
                                        yLabels={yLabels}
                                        squares
                                        yLabelWidth={50}
                                        data={heatmap}
                                        height={45}
                                        cellStyle={(bg, val) => ({
                                            background: getColor(val),
                                            color: val > max * 0.6 ? '#fff' : '#000',
                                            fontWeight: 'bold',
                                            fontSize: '11px',
                                            border: '1px solid #ccc',
                                            textAlign: 'center',
                                            transition: 'all 0.2s ease'
                                        })}
                                        cellRender={(val) => val}
                                    />
                                </div>
                                <div className="chart-label">Activity Heatmap</div>
                            </div>
                        )}
                    </div>
                </div>
            </div>
        </div>
    );
};

export default ViewsPage;