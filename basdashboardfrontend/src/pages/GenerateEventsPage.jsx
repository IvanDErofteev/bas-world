import React, { useState } from 'react';
import './GenerateEventsPage.css';

function GenerateEventsPage() {
    const [amount, setAmount] = useState(10);
    const [status, setStatus] = useState("");
    const [isLoading, setIsLoading] = useState(false);

    const handleGenerate = async () => {
        try {
            setIsLoading(true);
            setStatus("Generating...");

            const response = await fetch(`http://localhost:8080/api/generator?n=${amount}`, {
                method: "POST"
            });

            setIsLoading(false);

            if (response.ok) {
                setStatus(`Successfully generated ${amount} events.`);
            } else {
                setStatus(`Failed to generate events. Status: ${response.status}`);
            }
        } catch (error) {
            console.error("Error generating events:", error);
            setStatus("Error generating events.");
            setIsLoading(false);
        }
    };

    const getStatusClass = () => {
        if (!status) return "";
        if (isLoading) return "status-generating";
        if (status.includes("Successfully")) return "status-success";
        if (status.includes("Failed") || status.includes("Error")) return "status-error";
        return "";
    };

    return (
        <div className="event-generator-container">
            <h2 className="event-generator-title">Event Generator</h2>

            <div className="input-group">
                <label className="input-label">
                    Number of events to generate:
                </label>
                <input
                    className="number-input"
                    type="number"
                    value={amount}
                    onChange={(e) => setAmount(e.target.value)}
                    min="1"
                />
            </div>

            <button
                className="generate-button"
                onClick={handleGenerate}
                disabled={isLoading}
            >
                {isLoading ? "Generating..." : "Generate Events"}
            </button>

            {status && (
                <div className={`status-message ${getStatusClass()}`}>
                    {status}
                </div>
            )}
        </div>
    );
}

export default GenerateEventsPage;