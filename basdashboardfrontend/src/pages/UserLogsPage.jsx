import React, { useEffect, useState, useRef } from "react";
import { Client } from "@stomp/stompjs";
import SockJS from "sockjs-client";
import "./UserLogsPage.css";

export default function UserLogsPage() {
  const [users, setUsers] = useState([]);
  const [selectedUser, setSelectedUser] = useState(null);
  const [userEvents, setUserEvents] = useState([]);
  const [searchTerm, setSearchTerm] = useState("");
  const clientRef = useRef(null);

  // Process events and extract unique users
  const processEvents = (events) => {
    const uniqueUsers = new Map();
    
    events.forEach(event => {
      if (event.session?.user) {
        const user = event.session.user;
        const userId = user.user_id;
        
        if (!uniqueUsers.has(userId)) {
          uniqueUsers.set(userId, {
            user_id: user.user_id,
            user_email: user.user_email,
            person_id: user.person_id,
            person_email: user.person_email,
            company_id: user.company_id,
            company_name: user.company_name,
            events: []
          });
        }
        
        uniqueUsers.get(userId).events.push({
          ...event,
          timestamp: new Date(event.timestamp)
        });
      }
    });

    // Sort events by timestamp for each user
    uniqueUsers.forEach(user => {
      user.events.sort((a, b) => a.timestamp - b.timestamp);
    });

    setUsers(Array.from(uniqueUsers.values()));
  };

  useEffect(() => {
    const socketUrl = "http://localhost:8080/ws";

    clientRef.current = new Client({
      webSocketFactory: () => new SockJS(socketUrl),
      debug: (str) => {
        console.log("[STOMP]", str);
      },
      reconnectDelay: 5000,
      onConnect: (frame) => {
        console.log("Connected to STOMP broker");

        clientRef.current.subscribe("/topic/events", (message) => {
          if (message.body) {
            const events = JSON.parse(message.body);
            processEvents(events);
          }
        });

        // Get initial data
        fetch("http://localhost:8080/api/events")
          .then(res => res.json())
          .then(events => {
            processEvents(events);
          })
          .catch(console.error);
      },
      onStompError: (frame) => {
        console.error("Broker reported error: ", frame.headers["message"]);
        console.error("Details: ", frame.body);
      },
    });

    clientRef.current.activate();

    return () => {
      if (clientRef.current) {
        clientRef.current.deactivate();
      }
    };
  }, []);

  const filteredUsers = users.filter(user => 
    user.company_name?.toLowerCase().includes(searchTerm.toLowerCase()) ||
    user.user_email?.toLowerCase().includes(searchTerm.toLowerCase())
  );

  const handleUserClick = (user) => {
    setSelectedUser(user);
    setUserEvents(user.events);
  };

  const formatTimestamp = (timestamp) => {
    return new Date(timestamp).toLocaleString();
  };

  return (
    <div className="user-logs-container">
      <div className="search-section">
        <input
          type="text"
          placeholder="Search by company name or email..."
          value={searchTerm}
          onChange={(e) => setSearchTerm(e.target.value)}
          className="search-input"
        />
      </div>
      
      <div className="content-section">
        <div className="users-list">
          <h2>Users</h2>
          {filteredUsers.map(user => (
            <div
              key={user.user_id}
              className={`user-item ${selectedUser?.user_id === user.user_id ? 'selected' : ''}`}
              onClick={() => handleUserClick(user)}
            >
              <div className="user-info">
                <div className="user-email">{user.user_email}</div>
                <div className="company-name">{user.company_name}</div>
              </div>
            </div>
          ))}
        </div>

        <div className="events-timeline">
          {selectedUser ? (
            <>
              <h2>User Interaction Timeline</h2>
              <div className="timeline">
                {userEvents.map((event, index) => (
                  <div key={index} className="timeline-item">
                    <div className="timeline-timestamp">
                      {formatTimestamp(event.timestamp)}
                    </div>
                    <div className="timeline-content">
                      <div className="event-type">{event.event_type}</div>
                      <div className="event-details">
                        {event.items && (
                          <div className="event-items">
                            Items: {event.items.map(item => item.category2).join(", ")}
                          </div>
                        )}
                        {event.page && (
                          <div className="event-page">
                            Page: {event.page.url}
                          </div>
                        )}
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </>
          ) : (
            <div className="no-user-selected">
              Select a user to view their interaction timeline
            </div>
          )}
        </div>
      </div>
    </div>
  );
} 