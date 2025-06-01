import React, { useState } from 'react';
import { useSlideshow } from '../../context/SlideshowContext';
import './SlideshowSettings.css';

const SlideshowSettings = () => {
    const { showExitButton, timerDuration, setTimerDuration } = useSlideshow();
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [tempDuration, setTempDuration] = useState(timerDuration / 1000);

    if (!showExitButton) return null;

    const handleSave = () => {
        const numValue = Number(tempDuration);
        if (!isNaN(numValue) && numValue >= 5 && numValue <= 300) {
            setTimerDuration(numValue * 1000);
            setIsModalOpen(false);
        }
    };

    const handleInputChange = (e) => {
        const value = e.target.value;
        setTempDuration(value);
    };

    return (
        <>
            <button 
                className="slideshow-settings-button"
                onClick={() => setIsModalOpen(true)}
            >
                Settings
            </button>

            {isModalOpen && (
                <div className="settings-modal-overlay">
                    <div className="settings-modal">
                        <h2>Slideshow Settings</h2>
                        <div className="settings-content">
                            <label>
                                Page Change Interval (seconds):
                                <input
                                    type="number"
                                    min="5"
                                    max="300"
                                    value={tempDuration}
                                    onChange={handleInputChange}
                                />
                            </label>
                        </div>
                        <div className="settings-buttons">
                            <button onClick={handleSave}>Save</button>
                            <button onClick={() => setIsModalOpen(false)}>Cancel</button>
                        </div>
                    </div>
                </div>
            )}
        </>
    );
};

export default SlideshowSettings; 