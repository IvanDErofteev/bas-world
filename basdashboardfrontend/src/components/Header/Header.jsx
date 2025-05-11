import React from 'react';
import './Header.css';

const Header = () => {
  return (
    <div className="header-container">
      <div className="header-panel">
        <img src="/src/images/Logo.png" alt="Logo" className="header-image" />
      </div>
      <div className="header-divider" />
    </div>
  );
};

export default Header;
