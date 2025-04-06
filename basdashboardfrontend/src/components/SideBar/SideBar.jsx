import {Link} from "react-router-dom";
import React from 'react';
function SideBar(){
    return(
        <div className="panel">
            <ul>
                <li><Link to="/">Home</Link></li>
                <li><Link to="/Views">Views</Link></li>
                <li><Link to="UserStatistics">UserStatistics</Link></li>
                <li><Link to="/RealTimeEvents">RealTimeEvents</Link></li>
            </ul>
        </div>
    )
}
export default SideBar;