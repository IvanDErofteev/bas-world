import React from "react";
import {
    useReactTable,
    getCoreRowModel,
    flexRender,
    createColumnHelper,
} from "@tanstack/react-table";
import './RealTimeEventsPage.css';

const data = [
    { id: 1, userName: "John Doe", location: "Germany", browser: "Chrome", os: "Windows", date: "10/3/25", hour: "8:30", item: "Truck", pageId: 101, brand: "DAF", event: "Click on Buy request", device: "Desktop" },
    { id: 2, userName: "Alice Smith", location: "France", browser: "Firefox", os: "macOS", date: "9/3/25", hour: "14:15", item: "Semi-trailer", pageId: 102, brand: "Volkswagen", event: "Click on go back", device: "Mobile" },
    { id: 3, userName: "Mark Brown", location: "Italy", browser: "Edge", os: "Windows", date: "8/3/25", hour: "16:45", item: "Tractor head", pageId: 103, brand: "Reisch", event: "Click on image gallery", device: "Tablet" },
    { id: 4, userName: "Emma Johnson", location: "Spain", browser: "Safari", os: "iOS", date: "7/3/25", hour: "10:00", item: "Light commercial vehicle", pageId: 104, brand: "DAF", event: "Click on Buy request", device: "Mobile" },
    { id: 5, userName: "Luca Rossi", location: "Netherlands", browser: "Chrome", os: "Android", date: "6/3/25", hour: "9:20", item: "Construction equipment", pageId: 105, brand: "Panav", event: "Click on go back", device: "Tablet" },
    { id: 6, userName: "Sophie Clark", location: "Belgium", browser: "Edge", os: "Windows", date: "5/3/25", hour: "18:00", item: "Trailer", pageId: 106, brand: "Iveco", event: "Click on image gallery", device: "Desktop" },
    { id: 7, userName: "David White", location: "Austria", browser: "Firefox", os: "macOS", date: "4/3/25", hour: "7:45", item: "Farm equipment", pageId: 107, brand: "Iveco", event: "Click on Buy request", device: "Mobile" },
    { id: 8, userName: "Anna Müller", location: "Switzerland", browser: "Safari", os: "iOS", date: "3/3/25", hour: "12:30", item: "Various", pageId: 108, brand: "MAN", event: "Click on go back", device: "Tablet" },
    { id: 9, userName: "Thomas Keller", location: "Germany", browser: "Chrome", os: "Windows", date: "2/3/25", hour: "6:45", item: "Truck", pageId: 109, brand: "Renault", event: "Click on image gallery", device: "Desktop" },
    { id: 10, userName: "Maria Lopez", location: "Spain", browser: "Edge", os: "Windows", date: "1/3/25", hour: "15:20", item: "Light commercial vehicle", pageId: 110, brand: "Krone", event: "Click on Buy request", device: "Mobile" },
    { id: 11, userName: "Robert Fischer", location: "Austria", browser: "Firefox", os: "macOS", date: "1/3/25", hour: "8:00", item: "Tractor head", pageId: 111, brand: "Iveco", event: "Click on go back", device: "Tablet" },
    { id: 12, userName: "Helena Dupont", location: "France", browser: "Chrome", os: "Windows", date: "28/2/25", hour: "11:15", item: "Semi-trailer", pageId: 112, brand: "MAN", event: "Click on image gallery", device: "Desktop" },
    { id: 13, userName: "Andre Costa", location: "Portugal", browser: "Chrome", os: "Windows", date: "27/2/25", hour: "9:10", item: "Farm equipment", pageId: 113, brand: "Knegt", event: "Click on Buy request", device: "Desktop" },
    { id: 14, userName: "Giulia Bianchi", location: "Italy", browser: "Firefox", os: "macOS", date: "26/2/25", hour: "14:55", item: "Construction equipment", pageId: 114, brand: "Panav", event: "Click on go back", device: "Mobile" },
    { id: 15, userName: "Jakob Meier", location: "Switzerland", browser: "Safari", os: "iOS", date: "25/2/25", hour: "7:30", item: "Various", pageId: 115, brand: "MAN", event: "Click on image gallery", device: "Tablet" },
    { id: 16, userName: "Michael Bauer", location: "Germany", browser: "Edge", os: "Windows", date: "24/2/25", hour: "12:10", item: "Trailer", pageId: 116, brand: "Krone", event: "Click on Buy request", device: "Mobile" },
    { id: 17, userName: "Eva Novak", location: "Czechia", browser: "Chrome", os: "Android", date: "23/2/25", hour: "10:40", item: "Truck", pageId: 117, brand: "John Deer", event: "Click on go back", device: "Tablet" },
    { id: 18, userName: "Oliver Schmidt", location: "Germany", browser: "Chrome", os: "macOS", date: "22/2/25", hour: "16:25", item: "Tractor head", pageId: 118, brand: "Hitachi", event: "Click on image gallery", device: "Desktop" },
    { id: 19, userName: "Patrick O’Neil", location: "Ireland", browser: "Safari", os: "iOS", date: "21/2/25", hour: "18:15", item: "Light commercial vehicle", pageId: 119, brand: "Renault", event: "Click on Buy request", device: "Mobile" },
    { id: 20, userName: "Sofia Petrova", location: "Bulgaria", browser: "Chrome", os: "Android", date: "20/2/25", hour: "5:50", item: "Farm equipment", pageId: 120, brand: "John Deer", event: "Click on go back", device: "Tablet" }
]
const columnHelper = createColumnHelper();

const columns = [
    columnHelper.accessor("id", { header: "ID" }),
    columnHelper.accessor("userName", { header: "User Name" }),
    columnHelper.accessor("location", { header: "Location" }),
    columnHelper.accessor("browser", { header: "Browser" }),
    columnHelper.accessor("os", { header: "OS" }),
    columnHelper.accessor("date", { header: "Date" }),
    columnHelper.accessor("hour", { header: "Hour" }),
    columnHelper.accessor("item", { header: "Item" }),
    columnHelper.accessor("pageId", { header: "Page Id" }),
    columnHelper.accessor("brand", { header: "Brand" }),
    columnHelper.accessor("event", { header: "Event Triggered" }),
    columnHelper.accessor("device", { header: "Device" }),
];

const RealTimeEvents = () => {
    const table = useReactTable({
        data,
        columns,
        getCoreRowModel: getCoreRowModel(),
    });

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
