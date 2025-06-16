import React, { useEffect, useState } from 'react';
import { useSlideshow } from '../../context/SlideshowContext';
import './SlideshowProgressBar.css';

const SlideshowProgressBar = () => {
    const { isSlideshowActive, timerDuration, currentPageIndex } = useSlideshow();
    const [showBar, setShowBar] = useState(false);

    useEffect(() => {
        if (!isSlideshowActive) return;

        setShowBar(false);
        const timeout = setTimeout(() => {
            setShowBar(true);
        }, 10);

        return () => clearTimeout(timeout);
    }, [currentPageIndex, isSlideshowActive]);

    if (!isSlideshowActive) return null;

    return (
        <div className="progress-container">
            {showBar && (
                <div
                    className="progress-bar"
                    style={{ animationDuration: `${timerDuration}ms` }}
                />
            )}
        </div>
    );
};

export default SlideshowProgressBar;
