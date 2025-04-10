import {NavLink} from "react-router-dom";
import React from 'react';
import './SideBar.css';

const SideBar = () => {
    return(
        <div className="panel">
            <ul className="links">
                <li>
                    <NavLink to="/" activeClassName="active">Home</NavLink>
                    <img src="/src/images/Home.png" alt="Home Icon" className="icon" />
                </li>
                <li>
                    <NavLink to="/Views" activeClassName="active">Views</NavLink>
                    <img src="/src/images/Views.png" alt="Views Icon" className="icon" />

                </li>
                <li>
                    <NavLink to="/UserStatistics" activeClassName="active">User Statistics</NavLink>
                    <img src="/src/images/UserStatistics.png" alt="UserStatistics Icon" className="icon" />

                </li>
                <li>
                    <NavLink to="/RealTimeEvents" activeClassName="active">Real-Time Events</NavLink>
                    <img src="/src/images/RealTimeEvents.png" alt="RealTimeEvents Icon" className="icon" />

                </li>
            </ul>
        </div>
    )
}
export default SideBar;