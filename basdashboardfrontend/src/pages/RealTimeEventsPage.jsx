import React, { useEffect, useState } from "react";
import {
    useReactTable,
    getCoreRowModel,
    flexRender,
    createColumnHelper,
} from "@tanstack/react-table";
import './RealTimeEventsPage.css';
import { getAllEvents } from "../apis/EventAPI"; // adjust path if needed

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

    useEffect(() => {
        getAllEvents()
            .then((res) => {
                const flatData = res.data.map((event) => ({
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
    
                console.log("Mapped data:", flatData);
                setData(flatData);
            })
            .catch((err) => {
                console.error("Failed to fetch events:", err);
            })
            .finally(() => setLoading(false));
    }, []);

    const table = useReactTable({
        data,
        columns,
        getCoreRowModel: getCoreRowModel(),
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
        </div>
    );
};

export default RealTimeEvents;