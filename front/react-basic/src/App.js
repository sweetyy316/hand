import React, { useState } from 'react';
import Login from './components/Login';
import UserProfile from './components/UserProfile';
import Sidebar from './components/Sidebar';
import FruitForm from './FruitForm';
import DataVisualization from './components/DataVisualization';
import Register from './components/Register'; // 添加导入
import './App.css';

function App() {
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [userData, setUserData] = useState(null);
  const [currentView, setCurrentView] = useState('profile');
  const [authView, setAuthView] = useState('login'); // 添加认证视图状态

  const handleLogin = (user) => {
    setIsLoggedIn(true);
    setUserData(user);
  };

  const handleLogout = () => {
    setIsLoggedIn(false);
    setUserData(null);
  };

  // 添加处理用户数据更新的函数
  const handleUserDataUpdate = (updatedUserData) => {
    setUserData(updatedUserData);
  };

  return (
    <div className="App">
      {isLoggedIn ? (
        <div className="app-container">
          <Sidebar 
            userRole={userData.role}
            currentView={currentView}
            onViewChange={setCurrentView}
          />
          <div className="main-content">
            {currentView === 'profile' && (
              <UserProfile 
                userData={userData} 
                onLogout={handleLogout} 
                onUserDataUpdate={handleUserDataUpdate} // 添加这一行
              />
            )}
            {currentView === 'userManagement' && <FruitForm />}
            {currentView === 'dataVisualization' && <DataVisualization />}
          </div>
        </div>
      ) : (
        // 修改条件渲染逻辑
        authView === 'login' ? (
          <Login onLogin={handleLogin} onSwitchToRegister={() => setAuthView('register')} />
        ) : (
          <Register onSwitchToLogin={() => setAuthView('login')} />
        )
      )}
    </div>
  );
}

export default App;