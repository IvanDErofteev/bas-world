import React, { useEffect, useState } from 'react';
import { useSlideshow } from '../../context/SlideshowContext';
import './SlideshowProgressBar.css';

const SlideshowProgressBar = () => {
    const { isSlideshowActive, timerDuration, currentPageIndex } = useSlideshow();
    const [key, setKey] = useState(0);

    useEffect(() => {
        if (!isSlideshowActive) return;

        // Reinicia la barra cuando cambia la página
        setKey(prev => prev + 1);
    }, [currentPageIndex, isSlideshowActive]);

    if (!isSlideshowActive) return null;

    return (
        <div className="progress-container">
            <div
                key={key}
                className="progress-bar"
                style={{ animationDuration: `${timerDuration}ms` }}
            />
        </div>
    );
};

export default SlideshowProgressBar;
