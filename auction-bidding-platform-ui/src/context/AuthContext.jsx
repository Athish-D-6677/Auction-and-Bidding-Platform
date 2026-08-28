import React, { createContext, useContext, useState, useEffect } from 'react';
import api from '../services/api';

const AuthContext = createContext();

export const MOCK_USERS = {
  BIDDER: {
    userId: 'c7b9e01f-546a-4c22-b605-89f4b52e0001',
    name: 'Elena Rostova',
    email: 'bidder@bidbazaar.com',
    role: 'BIDDER',
    kycStatus: 'APPROVED',
  },
  SELLER: {
    userId: 'ead701dd-7940-4c6e-9c46-6a5eaf77b032',
    name: 'Arthur Pendelton',
    email: 'seller@bidbazaar.com',
    role: 'SELLER',
    kycStatus: 'APPROVED',
    businessName: 'Apex Heavy Industries Ltd',
  },
  AUCTIONEER: {
    userId: 'd88c42a2-3f19-482a-9e12-70b9911e0003',
    name: 'Captain Marcus Sterling',
    email: 'auctioneer@bidbazaar.com',
    role: 'AUCTIONEER',
    kycStatus: 'APPROVED',
  },
  ADMIN: {
    userId: 'a11e89f3-1122-43b9-bb88-9900aa11bb22',
    name: 'Victoria Vance',
    email: 'admin@bidbazaar.com',
    role: 'ADMIN',
    kycStatus: 'APPROVED',
  },
  FINANCE_MANAGER: {
    userId: 'f99c88d7-7766-5544-3322-1100aabbccdd',
    name: 'Sterling Vance',
    email: 'finance@bidbazaar.com',
    role: 'FINANCE_MANAGER',
    kycStatus: 'APPROVED',
  }
};

export const AuthProvider = ({ children }) => {
  const [user, setUser] = useState(MOCK_USERS.BIDDER);
  const [token, setToken] = useState(localStorage.getItem('bidbazaar_jwt_token') || 'demo_jwt_token');

  const switchRole = (roleKey) => {
    if (MOCK_USERS[roleKey]) {
      setUser(MOCK_USERS[roleKey]);
    }
  };

  const login = async (email, password) => {
    try {
      const res = await api.post('/auth/login', { email, password });
      setToken(res.data.accessToken);
      localStorage.setItem('bidbazaar_jwt_token', res.data.accessToken);
      setUser({
        userId: res.data.userId,
        name: res.data.name,
        email: res.data.email,
        role: res.data.role,
        kycStatus: res.data.kycStatus,
      });
      return res.data;
    } catch (err) {
      console.warn('Backend login fallback to mock user:', err.message);
      // Fallback for instant UI demonstration
      const matched = Object.values(MOCK_USERS).find(u => u.email === email) || MOCK_USERS.BIDDER;
      setUser(matched);
      return matched;
    }
  };

  const logout = () => {
    setUser(null);
    setToken(null);
    localStorage.removeItem('bidbazaar_jwt_token');
  };

  return (
    <AuthContext.Provider value={{ user, token, login, logout, switchRole }}>
      {children}
    </AuthContext.Provider>
  );
};

export const useAuth = () => useContext(AuthContext);
