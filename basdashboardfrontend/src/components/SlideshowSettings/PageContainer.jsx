import React from 'react';
import { motion } from 'framer-motion';
import { useSlideshow } from '../../context/SlideshowContext';

const variants = {
  initial: { opacity: 0, backgroundColor: '#fff' },
  animate: { opacity: 1, backgroundColor: '#fff' },
  exit: { opacity: 0, backgroundColor: '#fff' },
};

const transition = { duration: 1, ease: 'easeInOut' };

const PageContainer = ({ children, className = '' }) => {
  const { isSlideshowActive } = useSlideshow();

  if (!isSlideshowActive) {
    return <div className={`page-container ${className}`.trim()}>{children}</div>;
  }

  return (
    <motion.div
      className={`page-container ${className}`.trim()}
      variants={variants}
      initial="initial"
      animate="animate"
      exit="exit"
      transition={transition}
      style={{ position: 'absolute', width: '100%' }}
    >
      {children}
    </motion.div>
  );
};

export default PageContainer;
