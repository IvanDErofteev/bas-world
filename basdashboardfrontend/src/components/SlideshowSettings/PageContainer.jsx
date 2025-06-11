// components/PageContainer.jsx
import React from 'react';
import { useSlideshow } from '../../context/SlideshowContext';
import './PageContainer.css';

const PageContainer = ({ children }) => {
  const { isAnimating } = useSlideshow();
  return (
    <div className={`page-container ${isAnimating ? 'fade-out' : 'fade-in'}`}>
      {children}
    </div>
  );
};

export default PageContainer;
