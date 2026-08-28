import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import { WatchlistProvider } from './context/WatchlistContext';
import { HomePage } from './pages/HomePage';
import { CatalogPage } from './pages/CatalogPage';
import { LotDetailPage } from './pages/LotDetailPage';
import { LiveAuctionRoomPage } from './pages/LiveAuctionRoomPage';
import { ProxyBiddingPage } from './pages/ProxyBiddingPage';
import { SellerDashboardPage } from './pages/SellerDashboardPage';
import { AuctioneerConsolePage } from './pages/AuctioneerConsolePage';
import { AdminConsolePage } from './pages/AdminConsolePage';
import { WinnerPaymentPage } from './pages/WinnerPaymentPage';
import { AnalyticsDashboardPage } from './pages/AnalyticsDashboardPage';
import { LoginPage } from './pages/LoginPage';
import './styles/global.css';

export function App() {
  return (
    <AuthProvider>
      <WatchlistProvider>
        <Router>
          <Routes>
            <Route path="/" element={<HomePage />} />
            <Route path="/login" element={<LoginPage />} />
            <Route path="/catalog" element={<CatalogPage />} />
            <Route path="/lot/:id" element={<LotDetailPage />} />
            <Route path="/live" element={<LiveAuctionRoomPage />} />
            <Route path="/my-bids" element={<ProxyBiddingPage />} />
            <Route path="/seller" element={<SellerDashboardPage />} />
            <Route path="/auctioneer" element={<AuctioneerConsolePage />} />
            <Route path="/admin" element={<AdminConsolePage />} />
            <Route path="/checkout" element={<WinnerPaymentPage />} />
            <Route path="/analytics" element={<AnalyticsDashboardPage />} />
          </Routes>
        </Router>
      </WatchlistProvider>
    </AuthProvider>
  );
}

export default App;
