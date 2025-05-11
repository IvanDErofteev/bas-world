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
    const [weeksInMonth, setWeeksInMonth] = useState([]);

    // Helper to get ISO week number
    const getISOWeekNumber = (date) => {
        const tempDate = new Date(date.getTime());
        tempDate.setHours(0, 0, 0, 0);
        // Thursday in current week decides the year.
        tempDate.setDate(tempDate.getDate() + 3 - ((tempDate.getDay() + 6) % 7));
        const week1 = new Date(tempDate.getFullYear(), 0, 4);
        return 1 + Math.round(((tempDate - week1) / 86400000 - 3 + ((week1.getDay() + 6) % 7)) / 7);
    };

    // Helper to get ISO week year
    const getISOWeekYear = (date) => {
        const tempDate = new Date(date.getTime());
        tempDate.setDate(tempDate.getDate() + 3 - ((tempDate.getDay() + 6) % 7));
        return tempDate.getFullYear();
    };

    // Helper to get start date of ISO week
    const getStartOfISOWeek = (year, week) => {
        const simple = new Date(year, 0, 1 + (week - 1) * 7);
        const dow = simple.getDay();
        const ISOweekStart = simple;
        if (dow <= 4)
            ISOweekStart.setDate(simple.getDate() - simple.getDay() + 1);
        else
            ISOweekStart.setDate(simple.getDate() + 8 - simple.getDay());
        return ISOweekStart;
    };

    // Helper to get end date of ISO week
    const getEndOfISOWeek = (year, week) => {
        const startOfWeek = getStartOfISOWeek(year, week);
        const endOfWeek = new Date(startOfWeek);
        endOfWeek.setDate(startOfWeek.getDate() + 6);
        return endOfWeek;
    };

    // Helper to get all ISO weeks in a given month
    const getWeeksInMonth = (year, monthIndex) => {
        const weeks = [];
        const firstDay = new Date(year, monthIndex, 1);
        const lastDay = new Date(year, monthIndex + 1, 0);

        let currentDate = new Date(firstDay);
        currentDate.setDate(currentDate.getDate() - ((currentDate.getDay() + 6) % 7)); // Set to Monday

        while (currentDate <= lastDay) {
            const isoWeek = getISOWeekNumber(currentDate);
            const isoYear = getISOWeekYear(currentDate);
            const weekStart = getStartOfISOWeek(isoYear, isoWeek);
            const weekEnd = getEndOfISOWeek(isoYear, isoWeek);

            // Check if the week overlaps with the selected month
            if (
                (weekStart.getMonth() === monthIndex || weekEnd.getMonth() === monthIndex) &&
                !weeks.some(w => w.week === isoWeek && w.year === isoYear)
            ) {
                weeks.push({
                    week: isoWeek,
                    year: isoYear,
                    start: new Date(weekStart),
                    end: new Date(weekEnd)
                });
            }

            currentDate.setDate(currentDate.getDate() + 7);
        }

        return weeks;
    };

    useEffect(() => {
        const fetchData = () => {
            getAllEvents()
                .then(response => {
                    const events = response.data;

                    const selectedMonthIndex = months.indexOf(selectedMonth);
                    const selectedYear = 2025; // Assuming 2025 as per your requirement

                    const weeks = getWeeksInMonth(selectedYear, selectedMonthIndex);
                    setWeeksInMonth(weeks);

                    // === FILTERED for the line charts ===
                    const filteredEvents = events.filter(event => {
                        const date = new Date(event.timestamp);
                        return date.getFullYear() === selectedYear && date.getMonth() === selectedMonthIndex;
                    });

                    const formattedClickData = {};

                    filteredEvents.forEach(event => {
                        if (event.timestamp && Array.isArray(event.items)) {
                            const date = new Date(event.timestamp);
                            const isoWeek = getISOWeekNumber(date);
                            const isoYear = getISOWeekYear(date);

                            event.items.forEach(item => {
                                const eventType = item.name?.toLowerCase();
                                if (!eventType) return;

                                if (!formattedClickData[eventType]) formattedClickData[eventType] = {};
                                const key = `${isoYear}-W${isoWeek}`;
                                formattedClickData[eventType][key] = (formattedClickData[eventType][key] || 0) + 1;
                            });
                        }
                    });

                    // === ALL-TIME for Top Views ===
                    const viewCounts = {};

                    events.forEach(event => {
                        if (event.items && Array.isArray(event.items)) {
                            event.items.forEach(item => {
                                const key = item.brand;
                                viewCounts[key] = (viewCounts[key] || 0) + 1;
                            });
                        }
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

    const formatChartData = (type) =>
        weeksInMonth.map(({ week, year, start, end }) => {
            return {
                displayLabel: `W${week}`,
                tooltipLabel: `W${week} (${start.toLocaleDateString()} - ${end.toLocaleDateString()})`,
                clicks: clickData[type]?.[`${year}-W${week}`] || 0
            };
        });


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
                                <XAxis dataKey="displayLabel" />
                                <YAxis />
                                <Tooltip
                                    labelFormatter={(value, payload) => {
                                        const entry = payload?.[0]?.payload;
                                        return entry?.tooltipLabel || value;
                                    }}
                                />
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
                        <BarChart layout="vertical" data={topViews} margin={{ right: 20 }}>
                            <XAxis type="number" domain={[0, 'auto']} tick={{ fontSize: 12 }} />
                            <YAxis
                                type="category"
                                dataKey="name"
                                width={100}
                                tick={{ fontSize: 12 }}
                            />
                            <Tooltip
                                formatter={(value) => [`${value}`, 'Views']}
                                labelFormatter={(label) => `Brand: ${label}`}
                            />
                            <Bar dataKey="views">
                                {topViews.map((entry, index) => (
                                    <Cell
                                        key={`cell-${entry.name}`}
                                        fill={barColors[index % barColors.length]}
                                    />
                                ))}
                            </Bar>
                        </BarChart>
                    </ResponsiveContainer>
                    <div className="chart-label">Top Viewed Models</div>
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
                                cellRender={(val) => val}
                            />
                        </div>
                    </div>
                )}
            </div>
        </div>
    );
};

export default ViewsPage;
