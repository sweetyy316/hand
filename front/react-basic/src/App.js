import React, { useState } from 'react';
import Login from './components/Login';
import UserProfile from './components/UserProfile';
import Sidebar from './components/Sidebar';
import FruitForm from './FruitForm';
import DataVisualization from './components/DataVisualization';
import './App.css';

function App() {
  const AUTH_TOKEN = 'Bearer f8aeca5f-f162-4ed9-a560-fc540ed380da';
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [userData, setUserData] = useState(null);
  const [currentView, setCurrentView] = useState('profile');

  const handleLogin = (user) => {
    setIsLoggedIn(true);
    setUserData(user);
  };

  const handleLogout = () => {
    setIsLoggedIn(false);
    setUserData(null);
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
              <UserProfile userData={userData} onLogout={handleLogout} />
            )}
            {currentView === 'userManagement' && <FruitForm />}
            {currentView === 'dataVisualization' && <DataVisualization />}
          </div>
        </div>
      ) : (
        <Login onLogin={handleLogin} />
      )}
    </div>
  );
}

export default App;