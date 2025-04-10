import React from 'react';
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import SideBar from "./components/SideBar/SideBar.jsx";
import Header from "./components/Header/Header.jsx";
import ViewsPage from "./pages/ViewsPage.jsx";
import './App.css';

function App() {
    return (
        <Router>
            <div className="app-wrapper">
                <Header />
                <div className="container">
                    <SideBar />
                    <div className="content">
                        <Routes>
                            <Route path="/" element={<h2>Home</h2>} />
                            <Route path="/Views" element={<ViewsPage />} /> {/* ← Aquí se reemplaza */}
                            <Route path="/UserStatistics" element={<h2>User Statistics</h2>} />
                            <Route path="/RealTimeEvents" element={<h2>Real-Time Events</h2>} />
                        </Routes>
                    </div>
                </div>
            </div>
        </Router>
    );
}

export default App;
