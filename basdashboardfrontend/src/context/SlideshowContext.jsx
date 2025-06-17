import React, { createContext, useContext, useState, useEffect, useRef } from 'react';
import { useNavigate } from 'react-router-dom';

const SlideshowContext = createContext();

export const useSlideshow = () => useContext(SlideshowContext);

export const SlideshowProvider = ({ children }) => {
    const [isSlideshowActive, setIsSlideshowActive] = useState(false);
    const [showExitButton, setShowExitButton] = useState(false);
    const [isCursorMoving, setIsCursorMoving] = useState(false);
    const [timerDuration, setTimerDuration] = useState(15000); // Default 15 seconds
    const [isScrolledDown, setIsScrolledDown] = useState(false);
    const navigate = useNavigate();
    const hideTimeoutRef = useRef(null);
    const scrollTimeoutRef = useRef(null);

    const pages = ['/', '/Views', '/UserStatistics'];
    const [currentPageIndex, setCurrentPageIndex] = useState(0);

    const scrollToPosition = (position) => {
        // window.scrollTo({
        //     top: position,
        //     behavior: 'smooth'
        // });
    };

    useEffect(() => {
        let interval;
        if (isSlideshowActive) {
            interval = setInterval(() => {
                // If we're not scrolled down yet, scroll down and wait for the second half of the timer
                if (!isScrolledDown) {
                    setIsScrolledDown(true);
                    const scrollHeight = Math.max(
                        document.documentElement.scrollHeight,
                        document.body.scrollHeight
                    ) - window.innerHeight;
                    scrollToPosition(scrollHeight);
                } else {
                    // If we're already scrolled down, move to next page and reset scroll
                    setIsScrolledDown(false);
                    scrollToPosition(0);
                    setCurrentPageIndex((prevIndex) => {
                        const nextIndex = (prevIndex + 1) % pages.length;
                        navigate(pages[nextIndex]);
                        return nextIndex;
                    });
                }
            }, timerDuration / 2); // Split the timer duration in half
        }

        return () => {
            if (interval) {
                clearInterval(interval);
            }
        };
    }, [isSlideshowActive, navigate, timerDuration, isScrolledDown]);

    const toggleSlideshow = () => {
        setIsSlideshowActive(!isSlideshowActive);
        setShowExitButton(false);
        setIsCursorMoving(false);
        setIsScrolledDown(false);
        scrollToPosition(0);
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

    // Cleanup timeouts on unmount
    useEffect(() => {
        return () => {
            if (hideTimeoutRef.current) {
                clearTimeout(hideTimeoutRef.current);
            }
            if (scrollTimeoutRef.current) {
                clearTimeout(scrollTimeoutRef.current);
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
                handleMouseMove,
                isScrolledDown,
                currentPageIndex
            }}
        >
            {children}
        </SlideshowContext.Provider>
    );
}; 