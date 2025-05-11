import React from 'react';
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import SideBar from "./components/SideBar/SideBar.jsx";
import Header from "./components/Header/Header.jsx";
import ViewsPage from "./pages/ViewsPage.jsx";
import './App.css';
import UserStatisticsPage from "./pages/UserStatisticsPage.jsx";
import UserStatisticsFullPage from "./pages/UserStatisticsFullPage.jsx";
import RealTimeEventsPage from "./pages/RealTimeEventsPage.jsx";
import HomePage from "./pages/HomePage.jsx";
import GenerateEventsPage from "./pages/GenerateEventsPage.jsx";

function App() {
    return (
        <Router>
            <div className="app-wrapper">
                <Header />
                <div className="container">
                    <SideBar />
                    <div className="content">
                        <Routes>
                            <Route path="/" element={<HomePage/>} />
                            <Route path="/Views" element={<ViewsPage />} /> {/* ← Aquí se reemplaza */}
                            <Route path="/UserStatisticsFull" element={<UserStatisticsFullPage />} />
                            <Route path="/UserStatistics" element={<UserStatisticsPage />} />
                            <Route path="/RealTimeEvents" element={<RealTimeEventsPage/>} />
                            <Route path="/EventGenerator" element={<GenerateEventsPage/>}/>
                        </Routes>
                    </div>
                </div>
            </div>
        </Router>
    );
}

export default App;
