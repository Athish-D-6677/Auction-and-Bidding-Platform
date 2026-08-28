import React, { useState } from 'react';
import { Link, useLocation, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';
import { useWatchlist } from '../context/WatchlistContext';
import { ShieldCheck, User, Gavel, LayoutDashboard, Bookmark, CreditCard, LogIn, LogOut, ChevronDown } from 'lucide-react';

const DASHBOARD_ROUTES = {
  BIDDER: '/my-bids',
  SELLER: '/seller',
  AUCTIONEER: '/auctioneer',
  ADMIN: '/admin',
  FINANCE_MANAGER: '/analytics'
};

export const Navbar = () => {
  const { user, switchRole, logout } = useAuth();
  const { watchlistCount, emdBalance } = useWatchlist();
  const location = useLocation();
  const navigate = useNavigate();
  const [showRoleMenu, setShowRoleMenu] = useState(false);

  const activeDashboardPath = DASHBOARD_ROUTES[user?.role || 'BIDDER'] || '/my-bids';

  return (
    <header style={{
      backgroundColor: 'var(--bg-dark-green)',
      borderBottom: '1px solid var(--color-gold-border)',
      position: 'sticky',
      top: 0,
      zIndex: 100,
      padding: '0.9rem 2.5rem',
      boxShadow: '0 4px 20px rgba(0, 0, 0, 0.4)'
    }}>
      <div style={{
        maxWidth: '1440px',
        margin: '0 auto',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'space-between',
        flexWrap: 'wrap',
        gap: '1.25rem'
      }}>
        {/* Brand Logo */}
        <Link to="/" style={{ textDecoration: 'none', display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
          <div style={{
            width: '42px',
            height: '42px',
            background: 'var(--gradient-gold)',
            borderRadius: '8px',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            color: '#0b1c13',
            fontWeight: '800',
            fontSize: '1.15rem',
            fontFamily: 'var(--font-serif)',
            boxShadow: 'var(--shadow-gold-glow)'
          }}>
            P&amp;P
          </div>
          <div>
            <div style={{ fontFamily: 'var(--font-serif)', fontSize: '1.5rem', fontWeight: 800, lineHeight: 1 }}>
              <span style={{ color: '#f8f4ec' }}>Paddle </span>
              <span className="gold-gradient-text">&amp; Post</span>
            </div>
            <div style={{ fontSize: '0.65rem', textTransform: 'uppercase', letterSpacing: '0.15em', color: '#9ab0a3', marginTop: '0.15rem' }}>
              Auction &amp; Bidding Platform System
            </div>
          </div>
        </Link>

        {/* Navigation Links */}
        <nav style={{ display: 'flex', alignItems: 'center', gap: '1.75rem' }}>
          <Link to="/" style={{
            color: location.pathname === '/' ? '#d4af37' : '#f8f4ec',
            textDecoration: 'none',
            fontSize: '0.9rem',
            fontWeight: location.pathname === '/' ? 700 : 600,
            display: 'flex',
            alignItems: 'center',
            gap: '0.4rem'
          }}>
            <span style={{
              width: '8px',
              height: '8px',
              backgroundColor: '#d93829',
              borderRadius: '50%',
              display: 'inline-block',
              boxShadow: '0 0 8px #d93829'
            }} />
            Live Stage
          </Link>
          <Link to="/catalog" style={{
            color: location.pathname === '/catalog' ? '#d4af37' : '#f8f4ec',
            textDecoration: 'none',
            fontSize: '0.9rem',
            fontWeight: location.pathname === '/catalog' ? 700 : 500
          }}>
            Catalog
          </Link>

          {/* Direct Link to Currently Assigned Role Dashboard */}
          <Link to={activeDashboardPath} style={{
            color: location.pathname === activeDashboardPath ? '#d4af37' : '#f8f4ec',
            textDecoration: 'none',
            fontSize: '0.9rem',
            fontWeight: 700,
            display: 'flex',
            alignItems: 'center',
            gap: '0.35rem'
          }}>
            <LayoutDashboard size={15} color="#d4af37" />
            <span>My {user?.role || 'BIDDER'} Dashboard</span>
          </Link>
        </nav>

        {/* User / Persona Status & Action Bar */}
        <div style={{ display: 'flex', alignItems: 'center', gap: '1rem' }}>
          
          {/* Watchlist Counter */}
          <Link to="/catalog" style={{ textDecoration: 'none' }}>
            <div style={{
              display: 'flex',
              alignItems: 'center',
              gap: '0.5rem',
              color: '#f8f4ec',
              fontSize: '0.85rem',
              fontWeight: 600,
              backgroundColor: 'rgba(255, 255, 255, 0.06)',
              padding: '0.45rem 0.85rem',
              borderRadius: 'var(--radius-pill)',
              border: '1px solid rgba(255, 255, 255, 0.12)'
            }}>
              <Bookmark size={15} color="#d4af37" />
              <span>Watchlist</span>
              <span style={{
                backgroundColor: '#d4af37',
                color: '#0b1c13',
                fontWeight: 800,
                fontSize: '0.72rem',
                borderRadius: '50%',
                width: '20px',
                height: '20px',
                display: 'inline-flex',
                alignItems: 'center',
                justifyContent: 'center'
              }}>
                {watchlistCount}
              </span>
            </div>
          </Link>

          {/* Active Logged-in User Profile Dropdown */}
          <div style={{ position: 'relative' }}>
            <button
              onClick={() => setShowRoleMenu(!showRoleMenu)}
              style={{
                backgroundColor: 'rgba(212, 175, 55, 0.12)',
                border: '1px solid var(--color-gold-border)',
                color: '#d4af37',
                padding: '0.45rem 0.85rem',
                borderRadius: 'var(--radius-sm)',
                fontSize: '0.82rem',
                fontWeight: 700,
                cursor: 'pointer',
                display: 'flex',
                alignItems: 'center',
                gap: '0.5rem'
              }}
            >
              <User size={15} />
              <span>{user ? user.name : 'Elena Rostova'} ({user ? user.role : 'BIDDER'})</span>
              <ChevronDown size={14} />
            </button>

            {showRoleMenu && (
              <div style={{
                position: 'absolute',
                top: '115%',
                right: 0,
                backgroundColor: '#11261b',
                border: '1px solid var(--color-gold-border)',
                borderRadius: 'var(--radius-sm)',
                boxShadow: 'var(--shadow-dark-card)',
                padding: '0.6rem',
                width: '240px',
                zIndex: 200
              }}>
                <div style={{ fontSize: '0.68rem', color: '#9ab0a3', padding: '0.3rem 0.6rem', textTransform: 'uppercase', letterSpacing: '0.08em', fontWeight: 700 }}>
                  Assigned Persona Profile
                </div>

                <div style={{ padding: '0.5rem 0.6rem', borderBottom: '1px solid rgba(255,255,255,0.08)', marginBottom: '0.4rem' }}>
                  <div style={{ fontSize: '0.88rem', fontWeight: 800, color: '#f8f4ec' }}>{user?.name}</div>
                  <div style={{ fontSize: '0.75rem', color: '#d4af37', fontFamily: 'var(--font-mono)' }}>{user?.email}</div>
                  <span className="badge badge-active" style={{ fontSize: '0.65rem', marginTop: '0.3rem' }}>{user?.role} — APPROVED</span>
                </div>

                {/* Direct Dashboard Link */}
                <Link
                  to={activeDashboardPath}
                  onClick={() => setShowRoleMenu(false)}
                  style={{
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.5rem',
                    padding: '0.5rem 0.6rem',
                    color: '#d4af37',
                    fontSize: '0.84rem',
                    fontWeight: 700,
                    textDecoration: 'none',
                    borderRadius: '4px',
                    backgroundColor: 'rgba(212, 175, 55, 0.15)',
                    marginBottom: '0.4rem'
                  }}
                >
                  <LayoutDashboard size={15} />
                  Launch {user?.role} Dashboard
                </Link>

                <Link
                  to="/login"
                  onClick={() => setShowRoleMenu(false)}
                  style={{
                    display: 'flex',
                    alignItems: 'center',
                    gap: '0.5rem',
                    padding: '0.5rem 0.6rem',
                    color: '#f8f4ec',
                    fontSize: '0.84rem',
                    textDecoration: 'none',
                    borderRadius: '4px'
                  }}
                >
                  <User size={15} />
                  Switch Role / Persona
                </Link>
              </div>
            )}
          </div>

          {/* Login / Persona Selection Button */}
          <Link to="/login" className="btn btn-gold" style={{ fontSize: '0.84rem', padding: '0.55rem 1.1rem' }}>
            <LogIn size={16} />
            Sign In / Login
          </Link>
        </div>
      </div>
    </header>
  );
};
