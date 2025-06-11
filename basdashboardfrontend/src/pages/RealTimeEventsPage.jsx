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

const columns = [
    columnHelper.accessor("event_id", { header: "ID" }),
    columnHelper.accessor("userName", { header: "User Name" }),
    columnHelper.accessor("location", { header: "Location" }),
    columnHelper.accessor("browser", { header: "Browser" }),
    columnHelper.accessor("os", { header: "OS" }),
    columnHelper.accessor("date", { header: "Date" }),
    columnHelper.accessor("hour", { header: "Hour" }),
    columnHelper.accessor("item", { header: "Item" }),
    columnHelper.accessor("pageId", { header: "Page Id" }),
    columnHelper.accessor("brand", { header: "Brand" }),
    columnHelper.accessor("eventType", { header: "Event Triggered" }),
    columnHelper.accessor("device", { header: "Device" }),
];

const RealTimeEvents = () => {
    const [data, setData] = useState([]);
    const [loading, setLoading] = useState(true);

    const client = useRef(null);

    const [pagination, setPagination] = useState({
        pageIndex: 0,
        pageSize: 20,
    });

    // Función para mapear los eventos tal como haces en el fetch
    const mapEvents = (events) =>
        events.map((event) => ({
            event_id: event.event_id,
            userName: event.session?.user?.person_email || "N/A",
            location: event.session?.geolocation?.country || "N/A",
            browser: event.session?.browser?.name || "N/A",
            os: event.session?.operating_system?.name || "N/A",
            date: new Date(event.timestamp).toLocaleDateString(),
            hour: new Date(event.timestamp).toLocaleTimeString(),
            pageId: event.page?.page_id || "N/A",
            eventType: event.event_type || "N/A",
            device: event.session?.device?.type || "N/A",
            item: event.items?.map(i => i.name).join(", ") || "N/A",
            brand: event.items?.map(i => i.brand).join(", ") || "N/A"
        }));

    useEffect(() => {
        // Fetch inicial para cargar eventos
        getAllEvents()
            .then((res) => {
                setData(mapEvents(res.data));
            })
            .catch((err) => {
                console.error("Failed to fetch events:", err);
            })
            .finally(() => setLoading(false));

        // Configurar cliente STOMP sobre SockJS
        client.current = new Client({
            webSocketFactory: () => new SockJS("http://localhost:8080/ws"),
            debug: (str) => {
                // Puedes activar esto para debuguear la conexión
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
    });

    if (loading) {
        return <div className="loading">Loading events...</div>;
    }

    return (
        <div className="table-container">
            <h2 className="table-heading">Real-time Events</h2>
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
            <div className="pagination-container">
                <div className="pagination-info">
                    <span>
                        Page {table.getState().pagination.pageIndex + 1} of{' '}
                        {table.getPageCount()}
                    </span>
                    <span>
                        | Go to page:{' '}
                        <input
                            type="number"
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
                    >
                        {'<<'}
                    </button>
                    <button
                        onClick={() => table.previousPage()}
                        disabled={!table.getCanPreviousPage()}
                        className="pagination-btn"
                    >
                        {'<'}
                    </button>
                    <button
                        onClick={() => table.nextPage()}
                        disabled={!table.getCanNextPage()}
                        className="pagination-btn"
                    >
                        {'>'}
                    </button>
                    <button
                        onClick={() => table.setPageIndex(table.getPageCount() - 1)}
                        disabled={!table.getCanNextPage()}
                        className="pagination-btn"
                    >
                        {'>>'}
                    </button>
                </div>
            </div>
        </div>
    );
};


export default RealTimeEvents;
