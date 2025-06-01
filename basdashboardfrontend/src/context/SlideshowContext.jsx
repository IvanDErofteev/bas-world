import React, { createContext, useContext, useState, useEffect, useRef } from 'react';
import { useNavigate } from 'react-router-dom';

const SlideshowContext = createContext();

export const useSlideshow = () => useContext(SlideshowContext);

export const SlideshowProvider = ({ children }) => {
    const [isSlideshowActive, setIsSlideshowActive] = useState(false);
    const [showExitButton, setShowExitButton] = useState(false);
    const [isCursorMoving, setIsCursorMoving] = useState(false);
    const [timerDuration, setTimerDuration] = useState(15000); // Default 15 seconds
    const navigate = useNavigate();
    const hideTimeoutRef = useRef(null);

    const pages = ['/', '/Views', '/UserStatistics'];
    const [currentPageIndex, setCurrentPageIndex] = useState(0);

    useEffect(() => {
        let interval;
        if (isSlideshowActive) {
            interval = setInterval(() => {
                setCurrentPageIndex((prevIndex) => {
                    const nextIndex = (prevIndex + 1) % pages.length;
                    navigate(pages[nextIndex]);
                    return nextIndex;
                });
            }, timerDuration);
        }

        return () => {
            if (interval) {
                clearInterval(interval);
            }
        };
    }, [isSlideshowActive, navigate, timerDuration]);

    const toggleSlideshow = () => {
        setIsSlideshowActive(!isSlideshowActive);
        setShowExitButton(false);
        setIsCursorMoving(false);
    };

    const handleMouseMove = () => {
        if (isSlideshowActive) {
            setIsCursorMoving(true);
            setShowExitButton(true);

            // Clear any existing timeout
            if (hideTimeoutRef.current) {
                clearTimeout(hideTimeoutRef.current);
            }

            // Set new timeout to hide cursor and exit button
            hideTimeoutRef.current = setTimeout(() => {
                setIsCursorMoving(false);
                setShowExitButton(false);
            }, 5000); // 5 seconds
        }
    };

    // Cleanup timeout on unmount
    useEffect(() => {
        return () => {
            if (hideTimeoutRef.current) {
                clearTimeout(hideTimeoutRef.current);
            }
        };
    }, []);

    return (
        <SlideshowContext.Provider
            value={{
                isSlideshowActive,
                showExitButton,
                isCursorMoving,
                timerDuration,
                setTimerDuration,
                toggleSlideshow,
                handleMouseMove
            }}
        >
            {children}
        </SlideshowContext.Provider>
    );
}; 