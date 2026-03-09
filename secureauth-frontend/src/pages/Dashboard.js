import React from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import './Dashboard.css';

const Dashboard = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <div className="dashboard-container">
      <nav className="navbar">
        <div className="navbar-brand">
          <h1>SecureAuth</h1>
        </div>
        <button onClick={handleLogout} className="btn-logout">
          Logout
        </button>
      </nav>

      <div className="dashboard-content">
        <div className="welcome-section">
          <h2>Welcome back, {user?.username}!</h2>
          <p className="welcome-subtitle">You are successfully logged in</p>
        </div>

        <div className="profile-card">
          <h3>Profile Information</h3>
          <div className="profile-info">
            <div className="info-item">
              <span className="info-label">Username:</span>
              <span className="info-value">{user?.username}</span>
            </div>
            <div className="info-item">
              <span className="info-label">Email:</span>
              <span className="info-value">{user?.email}</span>
            </div>
            <div className="info-item">
              <span className="info-label">Role:</span>
              <span className="info-value badge">{user?.role || 'USER'}</span>
            </div>
          </div>
        </div>

        <div className="stats-grid">
          <div className="stat-card">
            <div className="stat-icon">🔐</div>
            <h4>Secure Authentication</h4>
            <p>Your account is protected with JWT tokens</p>
          </div>
          <div className="stat-card">
            <div className="stat-icon">✅</div>
            <h4>Account Active</h4>
            <p>Your account is active and verified</p>
          </div>
          <div className="stat-card">
            <div className="stat-icon">🛡️</div>
            <h4>Protected Routes</h4>
            <p>Only accessible when authenticated</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
