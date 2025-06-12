import React, { useEffect, useState, useRef } from "react";
import {
    useReactTable,
    getCoreRowModel,
    flexRender,
    createColumnHelper,
    getPaginationRowModel
} from "@tanstack/react-table";
import { Client } from "@stomp/stompjs";
import SockJS from "sockjs-client";
import './RealTimeEventsPage.css';
import { getAllEvents } from "../apis/EventAPI";

const columnHelper = createColumnHelper();

// Responsive column configuration
const columns = [
    columnHelper.accessor("event_id", {
        header: "ID",
        size: 80,
        minSize: 60
    }),
    columnHelper.accessor("userName", {
        header: "User",
        size: 150,
        minSize: 100
    }),
    columnHelper.accessor("location", {
        header: "Location",
        size: 100,
        minSize: 80
    }),
    columnHelper.accessor("browser", {
        header: "Browser",
        size: 100,
        minSize: 80
    }),
    columnHelper.accessor("os", {
        header: "OS",
        size: 100,
        minSize: 70
    }),
    columnHelper.accessor("date", {
        header: "Date",
        size: 100,
        minSize: 90
    }),
    columnHelper.accessor("hour", {
        header: "Time",
        size: 100,
        minSize: 80
    }),
    columnHelper.accessor("item", {
        header: "Item",
        size: 120,
        minSize: 100
    }),
    columnHelper.accessor("pageId", {
        header: "Page",
        size: 80,
        minSize: 60
    }),
    columnHelper.accessor("brand", {
        header: "Brand",
        size: 100,
        minSize: 80
    }),
    columnHelper.accessor("eventType", {
        header: "Event",
        size: 120,
        minSize: 100
    }),
    columnHelper.accessor("device", {
        header: "Device",
        size: 100,
        minSize: 80
    }),
];

const RealTimeEvents = () => {
    const [data, setData] = useState([]);
    const [loading, setLoading] = useState(true);

    const client = useRef(null);

    const [pagination, setPagination] = useState({
        pageIndex: 0,
        pageSize: 20,
    });

    // Function to map events
    const mapEvents = (events) =>
        events.map((event) => ({
            event_id: event.event_id,
            userName: event.session?.user?.person_email || "N/A",
            location: event.session?.geolocation?.country || "N/A",
            browser: event.session?.browser?.name || "N/A",
            os: event.session?.operating_system?.name || "N/A",
            date: new Date(event.timestamp).toLocaleDateString('en-US', {
                month: 'short',
                day: 'numeric'
            }),
            hour: new Date(event.timestamp).toLocaleTimeString('en-US', {
                hour: '2-digit',
                minute: '2-digit',
                hour12: false
            }),
            pageId: event.page?.page_id || "N/A",
            eventType: event.event_type || "N/A",
            device: event.session?.device?.type || "N/A",
            item: event.items?.map(i => i.name).join(", ") || "N/A",
            brand: event.items?.map(i => i.brand).join(", ") || "N/A"
        }));

    useEffect(() => {
        // Initial fetch for loading events
        getAllEvents()
            .then((res) => {
                setData(mapEvents(res.data));
            })
            .catch((err) => {
                console.error("Failed to fetch events:", err);
            })
            .finally(() => setLoading(false));

        // Configure STOMP client over SockJS
        client.current = new Client({
            webSocketFactory: () => new SockJS("http://localhost:8080/ws"),
            debug: (str) => {
                // Enable this to debug the connection
                // console.log(str);
            },
            reconnectDelay: 5000,
            onConnect: () => {
                client.current.subscribe("/topic/events", (message) => {
                    if (message.body) {
                        const newEvents = JSON.parse(message.body);
                        setData(mapEvents(newEvents));
                    }
                });
            },
            onStompError: (frame) => {
                console.error("Broker reported error: " + frame.headers["message"]);
                console.error("Additional details: " + frame.body);
            },
        });

        client.current.activate();

        // Cleanup on unmount
        return () => {
            if (client.current) {
                client.current.deactivate();
            }
        };
    }, []);

    const table = useReactTable({
        data,
        columns,
        getCoreRowModel: getCoreRowModel(),
        getPaginationRowModel: getPaginationRowModel(),
        onPaginationChange: setPagination,
        state: {
            pagination,
        },
        defaultColumn: {
            minSize: 60,
            maxSize: 300,
        },
    });

    if (loading) {
        return (
            <div className="table-container">
                <div className="loading">
                    <div className="loading-spinner"></div>
                    <span>Loading events...</span>
                </div>
            </div>
        );
    }

    return (
        <div className="table-container">
            <h2 className="table-heading">Real-time Events</h2>

            {/* Status indicator */}
            <div className="status-indicator">
                <div className="status-dot"></div>
                <span>Live updates active</span>
            </div>

            <div className="table-wrapper">
                <table className="real-time-table">
                    <thead>
                    {table.getHeaderGroups().map((headerGroup) => (
                        <tr key={headerGroup.id}>
                            {headerGroup.headers.map((header) => (
                                <th key={header.id}>
                                    {header.isPlaceholder
                                        ? null
                                        : flexRender(
                                            header.column.columnDef.header,
                                            header.getContext()
                                        )}
                                </th>
                            ))}
                        </tr>
                    ))}
                    </thead>
                    <tbody>
                    {table.getRowModel().rows.map((row) => (
                        <tr key={row.id}>
                            {row.getVisibleCells().map((cell) => (
                                <td key={cell.id}>
                                    {flexRender(
                                        cell.column.columnDef.cell,
                                        cell.getContext()
                                    )}
                                </td>
                            ))}
                        </tr>
                    ))}
                    </tbody>
                </table>
            </div>

            <div className="pagination-container">
                <div className="pagination-info">
                    <span>
                        Page {table.getState().pagination.pageIndex + 1} of{' '}
                        {table.getPageCount()} ({data.length} total events)
                    </span>
                    <span>
                        | Go to page:{' '}
                        <input
                            type="number"
                            min="1"
                            max={table.getPageCount()}
                            defaultValue={table.getState().pagination.pageIndex + 1}
                            onChange={e => {
                                const page = e.target.value ? Number(e.target.value) - 1 : 0
                                table.setPageIndex(page)
                            }}
                            className="pagination-input"
                        />
                    </span>
                </div>

                <div className="pagination-buttons">
                    <button
                        onClick={() => table.setPageIndex(0)}
                        disabled={!table.getCanPreviousPage()}
                        className="pagination-btn"
                        title="First page"
                    >
                        {'<<'}
                    </button>
                    <button
                        onClick={() => table.previousPage()}
                        disabled={!table.getCanPreviousPage()}
                        className="pagination-btn"
                        title="Previous page"
                    >
                        {'<'}
                    </button>
                    <button
                        onClick={() => table.nextPage()}
                        disabled={!table.getCanNextPage()}
                        className="pagination-btn"
                        title="Next page"
                    >
                        {'>'}
                    </button>
                    <button
                        onClick={() => table.setPageIndex(table.getPageCount() - 1)}
                        disabled={!table.getCanNextPage()}
                        className="pagination-btn"
                        title="Last page"
                    >
                        {'>>'}
                    </button>
                </div>
            </div>
        </div>
    );
};

export default RealTimeEvents;