import React from 'react';
import { BrowserRouter as Router, Route, Routes } from "react-router-dom";
import { SlideshowProvider } from './context/SlideshowContext';
import { useSlideshow } from './context/SlideshowContext';
import SideBar from "./components/SideBar/SideBar.jsx";
import Header from "./components/Header/Header.jsx";
import ViewsPage from "./pages/ViewsPage.jsx";
import './App.css';
import UserStatisticsPage from "./pages/UserStatisticsPage.jsx";
import UserStatisticsFullPage from "./pages/UserStatisticsFullPage.jsx";
import RealTimeEventsPage from "./pages/RealTimeEventsPage.jsx";
import HomePage from "./pages/HomePage.jsx";
import GenerateEventsPage from "./pages/GenerateEventsPage.jsx";
import UserLogsPage from "./pages/UserLogsPage.jsx";
import SlideshowExit from './components/SlideshowExit/SlideshowExit';
import SlideshowProgressBar from './components/SlideshowSettings/SlideshowProgressBar';

const AppContent = () => {
    const { handleMouseMove, isSlideshowActive, isCursorMoving } = useSlideshow();


    const handleAppMouseMove = (e) => {
        if (isSlideshowActive) {
            handleMouseMove();
            
        }
    };

    return (
        <div 
            className={`app ${isSlideshowActive ? 'slideshow-active' : ''} ${isSlideshowActive && !isCursorMoving ? 'hide-cursor' : ''}`} 
            onMouseMove={handleAppMouseMove}
            style={{ position: 'relative', width: '100%', height: '100%' }}
        >
            <Header />
            <div className="container">
                <SideBar />
                <div className="content">
                    <Routes>
                        <Route path="/" element={<HomePage/>} />
                        <Route path="/Views" element={<ViewsPage />} />
                        <Route path="/UserStatisticsFull" element={<UserStatisticsFullPage />} />
                        <Route path="/UserStatistics" element={<UserStatisticsPage />} />
                        <Route path="/RealTimeEvents" element={<RealTimeEventsPage/>} />
                        <Route path="/EventGenerator" element={<GenerateEventsPage/>}/>
                        <Route path="/UserLogs" element={<UserLogsPage/>}/>
                    </Routes>
                </div>
                <SlideshowExit />
            </div>
            {isSlideshowActive && <SlideshowProgressBar />}
        </div>
    );
};


const App = () => {
    return (
        <Router>
            <SlideshowProvider>
                <AppContent />
            </SlideshowProvider>
        </Router>
    );
};

export default App;
