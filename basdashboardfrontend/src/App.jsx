import React from 'react';
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import SideBar from "./components/SideBar/SideBar.jsx";
import './App.css';

function App(){
    return(
        <Router>
            <div className="container">
                <SideBar/>
                <div className="content">
                    <Routes>
                        <Route path="/" element={<h2>Home</h2>}/>
                        <Route path="/Views" element={<h2>Views</h2>}/>
                        <Route path="/UserStatistics" element={<h2>User Statistics</h2>}/>
                        <Route path="/RealTimeEvents" element={<h2>Real-Time Events</h2>}/>
                    </Routes>
                </div>
            </div>
        </Router>
    )
}
export default App;