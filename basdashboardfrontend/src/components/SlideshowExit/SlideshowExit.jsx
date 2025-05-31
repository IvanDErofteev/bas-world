import React from 'react';
import { useSlideshow } from '../../context/SlideshowContext';
import './SlideshowExit.css';

const SlideshowExit = () => {
    const { showExitButton, toggleSlideshow } = useSlideshow();

    if (!showExitButton) return null;

    return (
        <button 
            className="slideshow-exit-button"
            onClick={toggleSlideshow}
        >
            Exit Slideshow
        </button>
    );
};

export default SlideshowExit; 