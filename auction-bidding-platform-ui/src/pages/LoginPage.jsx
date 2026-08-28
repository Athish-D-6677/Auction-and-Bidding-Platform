import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import { useAuth, MOCK_USERS } from '../context/AuthContext';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { ShieldCheck, User, Gavel, LayoutDashboard, Lock, ArrowRight, CheckCircle2, UserCheck } from 'lucide-react';

const DASHBOARD_ROUTES = {
  BIDDER: '/my-bids',
  SELLER: '/seller',
  AUCTIONEER: '/auctioneer',
  ADMIN: '/admin',
  FINANCE_MANAGER: '/analytics'
};

export const LoginPage = () => {
  const { login, switchRole } = useAuth();
  const navigate = useNavigate();
  const [email, setEmail] = useState('bidder@bidbazaar.com');
  const [password, setPassword] = useState('password123');
  const [selectedRoleKey, setSelectedRoleKey] = useState('BIDDER');
  const [loading, setLoading] = useState(false);
  const [statusMsg, setStatusMsg] = useState('');

  const handlePersonaLogin = (roleKey) => {
    switchRole(roleKey);
    const persona = MOCK_USERS[roleKey];
    const targetDashboard = DASHBOARD_ROUTES[roleKey] || '/my-bids';
    setStatusMsg(`Authenticated as ${persona.name} (${roleKey}). Redirecting to assigned dashboard...`);
    setTimeout(() => {
      navigate(targetDashboard);
    }, 600);
  };

  const handleFormLogin = async (e) => {
    e.preventDefault();
    setLoading(true);
    setStatusMsg('');

    try {
      const loggedUser = await login(email, password);
      setLoading(false);
      const userRole = loggedUser?.role || selectedRoleKey;
      const targetDashboard = DASHBOARD_ROUTES[userRole] || '/my-bids';
      setStatusMsg(`Authentication successful! Redirecting to ${userRole} Dashboard...`);
      setTimeout(() => {
        navigate(targetDashboard);
      }, 600);
    } catch (err) {
      setLoading(false);
      handlePersonaLogin(selectedRoleKey);
    }
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh', backgroundColor: 'var(--bg-dark-green)', color: '#f8f4ec' }}>
      <Navbar />

      <div style={{ maxWidth: '1280px', margin: '0 auto', padding: '3.5rem 2.5rem', flex: 1, width: '100%' }}>
        
        {/* HEADER TITLE */}
        <div style={{ textAlign: 'center', marginBottom: '3rem' }}>
          <div className="meta-label" style={{ color: '#d4af37' }}>Role Perspective Authentication</div>
          <h1 style={{ fontSize: '2.8rem', color: '#f8f4ec', marginTop: '0.4rem' }}>
            Select Persona or Sign In
          </h1>
          <p style={{ color: '#9ab0a3', fontSize: '1.05rem', marginTop: '0.5rem', maxWidth: '600px', margin: '0.5rem auto 0 auto' }}>
            Choose a role perspective below to automatically authenticate and launch your assigned enterprise dashboard.
          </p>
        </div>

        {statusMsg && (
          <div style={{
            backgroundColor: 'rgba(46, 125, 50, 0.2)',
            border: '1px solid #2e7d32',
            color: '#2e7d32',
            padding: '1rem',
            borderRadius: 'var(--radius-sm)',
            textAlign: 'center',
            fontWeight: 700,
            marginBottom: '2.5rem',
            maxWidth: '800px',
            margin: '0 auto 2.5rem auto'
          }}>
            <CheckCircle2 size={20} style={{ display: 'inline', verticalAlign: 'middle', marginRight: '0.5rem' }} />
            {statusMsg}
          </div>
        )}

        {/* SECTION 1: 1-CLICK ROLE PERSPECTIVE LOGIN GRID */}
        <div style={{ marginBottom: '4rem' }}>
          <div className="meta-label" style={{ color: '#d4af37', marginBottom: '1.25rem', textAlign: 'center' }}>
            ⚡ 1-Click Role Perspective Fast Login
          </div>

          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(230px, 1fr))', gap: '1.5rem' }}>
            {[
              {
                key: 'BIDDER',
                title: 'Bidder Persona',
                name: 'Elena Rostova',
                email: 'bidder@bidbazaar.com',
                desc: 'Access live auctions, proxy bidding, and EMD ledger.',
                route: '/my-bids',
                badgeColor: '#27ae60'
              },
              {
                key: 'SELLER',
                title: 'Seller Persona',
                name: 'Arthur Pendelton',
                email: 'seller@bidbazaar.com',
                desc: 'Consign lots, 5-step creation wizard, and payout ledger.',
                route: '/seller',
                badgeColor: '#c9962c'
              },
              {
                key: 'AUCTIONEER',
                title: 'Auctioneer Stage',
                name: 'Captain Sterling',
                email: 'auctioneer@bidbazaar.com',
                desc: 'Live stage broadcast control, sequence manager, phone bids.',
                route: '/auctioneer',
                badgeColor: '#2980b9'
              },
              {
                key: 'ADMIN',
                title: 'Platform Admin',
                name: 'Victoria Vance',
                email: 'admin@bidbazaar.com',
                desc: 'Lot approvals desk, dispute resolution, AML review queue.',
                route: '/admin',
                badgeColor: '#c0392b'
              },
              {
                key: 'FINANCE_MANAGER',
                title: 'Finance Analytics',
                name: 'Sterling Vance',
                email: 'finance@bidbazaar.com',
                desc: 'Platform GMV revenue charts, clearance scorecards.',
                route: '/analytics',
                badgeColor: '#8e44ad'
              }
            ].map((p) => (
              <div
                key={p.key}
                className="glass-card"
                style={{
                  padding: '1.6rem',
                  display: 'flex',
                  flexDirection: 'column',
                  gap: '0.85rem',
                  transition: 'var(--transition-normal)',
                  position: 'relative'
                }}
              >
                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                  <span className="badge" style={{ backgroundColor: `${p.badgeColor}22`, color: p.badgeColor, border: `1px solid ${p.badgeColor}55` }}>
                    {p.key}
                  </span>
                  <UserCheck size={18} color="#d4af37" />
                </div>

                <div>
                  <h3 style={{ fontSize: '1.15rem', color: '#f8f4ec' }}>{p.title}</h3>
                  <div style={{ fontSize: '0.82rem', color: '#d4af37', fontWeight: 700, marginTop: '0.15rem' }}>{p.name}</div>
                  <div style={{ fontSize: '0.75rem', color: '#9ab0a3', fontFamily: 'var(--font-mono)' }}>{p.email}</div>
                </div>

                <p style={{ fontSize: '0.8rem', color: '#9ab0a3', lineHeight: 1.5, marginTop: 'auto' }}>
                  {p.desc}
                </p>

                <button
                  onClick={() => handlePersonaLogin(p.key)}
                  className="btn btn-gold"
                  style={{ width: '100%', marginTop: '0.5rem', padding: '0.65rem', fontSize: '0.84rem' }}
                >
                  Login as {p.key} <ArrowRight size={14} />
                </button>
              </div>
            ))}
          </div>
        </div>

        {/* SECTION 2: FORM LOGIN CARD */}
        <div className="glass-card" style={{ maxWidth: '540px', margin: '0 auto', padding: '2.5rem' }}>
          <div style={{ textAlign: 'center', marginBottom: '1.75rem' }}>
            <h3 style={{ fontSize: '1.4rem', color: '#f8f4ec' }}>Custom Credentials Login</h3>
            <p style={{ fontSize: '0.82rem', color: '#9ab0a3', marginTop: '0.2rem' }}>Authenticate with registered email &amp; password</p>
          </div>

          <form onSubmit={handleFormLogin}>
            <div className="form-group">
              <label style={{ color: '#f8f4ec' }}>Account Email</label>
              <input
                type="email"
                className="input-field input-field-dark"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>

            <div className="form-group">
              <label style={{ color: '#f8f4ec' }}>Password</label>
              <input
                type="password"
                className="input-field input-field-dark"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </div>

            <div className="form-group">
              <label style={{ color: '#f8f4ec' }}>Alotted Target Dashboard</label>
              <select
                className="input-field input-field-dark"
                value={selectedRoleKey}
                onChange={(e) => setSelectedRoleKey(e.target.value)}
              >
                <option value="BIDDER">BIDDER — My Bids &amp; EMD Ledger (/my-bids)</option>
                <option value="SELLER">SELLER — Seller Dashboard (/seller)</option>
                <option value="AUCTIONEER">AUCTIONEER — Live Stage Console (/auctioneer)</option>
                <option value="ADMIN">ADMIN — Admin Approvals &amp; Disputes (/admin)</option>
                <option value="FINANCE_MANAGER">FINANCE MANAGER — Analytics Dashboard (/analytics)</option>
              </select>
            </div>

            <button type="submit" className="btn btn-gold" style={{ width: '100%', padding: '0.9rem', fontSize: '1rem', marginTop: '1rem' }} disabled={loading}>
              <Lock size={18} /> {loading ? 'Authenticating...' : 'Sign In & Launch Dashboard'}
            </button>
          </form>
        </div>

      </div>

      <Footer />
    </div>
  );
};
