import React, { useState } from 'react';
import './GenerateEventsPage.css';

function GenerateEventsPage() {
    const [amount, setAmount] = useState(10);
    const [status, setStatus] = useState("");
    const [isLoading, setIsLoading] = useState(false);
    const [isDeleting, setIsDeleting] = useState(false);
    const [isGenerating, setIsGenerating] = useState(false);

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

    const handleDeleteAll = async () => {
        try {
            setIsDeleting(true);
            setStatus("Deleting all events...");

            const response = await fetch('http://localhost:8080/api/generator', {
                method: 'DELETE'
            });

            setIsDeleting(false);

            if (response.ok) {
                setStatus("Successfully deleted all events.");
            } else {
                setStatus(`Failed to delete events. Status: ${response.status}`);
            }
        } catch (error) {
            console.error("Error deleting events:", error);
            setStatus("Error deleting events.");
            setIsDeleting(false);
        }
    };

    const handleStartContinuous = async () => {
        try {
            setIsGenerating(true);
            setStatus("Starting continuous generation...");

            const response = await fetch('http://localhost:8080/api/generator/start', {
                method: 'POST'
            });

            if (response.ok) {
                setStatus("Continuous generation started. Generating 2-3 events every 2 seconds.");
            } else {
                setStatus(`Failed to start continuous generation. Status: ${response.status}`);
                setIsGenerating(false);
            }
        } catch (error) {
            console.error("Error starting continuous generation:", error);
            setStatus("Error starting continuous generation.");
            setIsGenerating(false);
        }
    };

    const handleStopContinuous = async () => {
        try {
            setStatus("Stopping continuous generation...");

            const response = await fetch('http://localhost:8080/api/generator/stop', {
                method: 'POST'
            });

            setIsGenerating(false);

            if (response.ok) {
                setStatus("Continuous generation stopped.");
            } else {
                setStatus(`Failed to stop continuous generation. Status: ${response.status}`);
            }
        } catch (error) {
            console.error("Error stopping continuous generation:", error);
            setStatus("Error stopping continuous generation.");
            setIsGenerating(false);
        }
    };

    const getStatusClass = () => {
        if (!status) return "";
        if (isLoading || isDeleting) return "status-generating";
        if (status.includes("Successfully") || status.includes("started") || status.includes("stopped")) return "status-success";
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

            <div className="button-group">
                <button
                    className="generate-button"
                    onClick={handleGenerate}
                    disabled={isLoading || isDeleting || isGenerating}
                >
                    {isLoading ? "Generating..." : "Generate Events"}
                </button>

                <button
                    className="delete-button"
                    onClick={handleDeleteAll}
                    disabled={isLoading || isDeleting || isGenerating}
                >
                    {isDeleting ? "Deleting..." : "Delete All Events"}
                </button>
            </div>

            <div className="continuous-controls">
                <button
                    className={`continuous-button ${isGenerating ? 'stop' : 'start'}`}
                    onClick={isGenerating ? handleStopContinuous : handleStartContinuous}
                    disabled={isLoading || isDeleting}
                >
                    {isGenerating ? "Stop Continuous Generation" : "Start Continuous Generation"}
                </button>
                {isGenerating && (
                    <div className="status-realtime">
                        Generating 2-3 events every 2 seconds...
                    </div>
                )}
            </div>

            {status && (
                <div className={`status-message ${getStatusClass()}`}>
                    {status}
                </div>
            )}
        </div>
    );
}

export default GenerateEventsPage;