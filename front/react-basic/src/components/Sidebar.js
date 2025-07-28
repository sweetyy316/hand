import React from 'react';
import './Sidebar.css';

const Sidebar = ({ userRole, currentView, onViewChange }) => {
  return (
    <div className="sidebar">
      <div className="sidebar-header">
        <h2>用户中心</h2>
      </div>
      <ul className="sidebar-menu">
        {userRole === 1 && (
          <li 
            className={currentView === 'dataVisualization' ? 'active' : ''}
            onClick={() => onViewChange('dataVisualization')}
          >
            数据可视化
          </li>
        )}
        <li 
          className={currentView === 'profile' ? 'active' : ''}
          onClick={() => onViewChange('profile')}
        >
          个人信息
        </li>
        {userRole === 1 && (
          <li 
            className={currentView === 'userManagement' ? 'active' : ''}
            onClick={() => onViewChange('userManagement')}
          >
            用户管理
          </li>
        )}
      </ul>
    </div>
  );
};

export default Sidebar;