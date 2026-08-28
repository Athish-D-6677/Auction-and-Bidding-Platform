import React, { useState } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { useAuth } from '../context/AuthContext';
import { useWatchlist } from '../context/WatchlistContext';
import { ShieldCheck, CheckCircle2, AlertCircle, Gavel, DollarSign, ArrowRight } from 'lucide-react';
import { Link } from 'react-router-dom';

export const ProxyBiddingPage = () => {
  const { user } = useAuth();
  const { emdBalance } = useWatchlist();
  const [proxyMax, setProxyMax] = useState(30000);
  const [proxySuccess, setProxySuccess] = useState(false);

  const [activeBids, setActiveBids] = useState([
    { id: '1', lotTitle: '1964 Rolex Submariner Ref. 5513 Vintage Diver Watch', amount: 22400, proxyMax: 28000, status: 'WINNING' },
    { id: '2', lotTitle: '2021 Caterpillar 320 Next Gen Excavator', amount: 104000, proxyMax: 115000, status: 'OUTBID' },
    { id: '3', lotTitle: 'Industrial CNC Laser Cutting System 6kW Fiber', amount: 68000, proxyMax: 70000, status: 'ACTIVE' }
  ]);

  const [emdLedger, setEmdLedger] = useState([
    { id: 'EMD-901', lot: '1964 Rolex Submariner', amount: 1000, va: 'VA_RZP_9011', status: 'LOCKED', date: '2026-08-27' },
    { id: 'EMD-902', lot: 'General Bidder Vault', amount: 4000, va: 'VA_RZP_9022', status: 'CONFIRMED', date: '2026-08-26' },
    { id: 'EMD-899', lot: 'Hermes Birkin 35 Handbag', amount: 1500, va: 'VA_RZP_8990', status: 'REFUNDED', date: '2026-08-20' }
  ]);

  const handleConfirmProxy = (e) => {
    e.preventDefault();
    setProxySuccess(true);
    setTimeout(() => setProxySuccess(false), 4000);
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh' }}>
      <Navbar />

      <div style={{ backgroundColor: '#0f2419', color: '#f2ead9', padding: '2rem 2rem 1.5rem 2rem' }}>
        <div style={{ maxWidth: '1400px', margin: '0 auto' }}>
          <div className="meta-label" style={{ color: '#c9962c' }}>Bidder Portal</div>
          <h1 style={{ fontSize: '2.2rem' }}>Automated Proxy Bidding &amp; EMD Ledger</h1>
        </div>
      </div>

      <div style={{ maxWidth: '1400px', margin: '0 auto', padding: '2.5rem 2rem', flex: 1, width: '100%' }}>
        <div style={{ display: 'grid', gridTemplateColumns: '420px 1fr', gap: '2.5rem' }}>
          
          {/* LEFT PANEL: PROXY STEPPER WIZARD */}
          <div style={{
            backgroundColor: '#fff',
            borderRadius: 'var(--radius-md)',
            padding: '1.75rem',
            border: '1px solid rgba(15,36,25,0.1)',
            boxShadow: 'var(--shadow-sm)',
            height: 'fit-content'
          }}>
            <h3 style={{ fontSize: '1.2rem', color: '#0f2419', marginBottom: '1.5rem' }}>Set Proxy Maximum Limit</h3>

            {/* Stepper Progress */}
            <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem', marginBottom: '1.75rem' }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
                <CheckCircle2 size={20} color="#27ae60" />
                <span style={{ fontSize: '0.85rem', fontWeight: 600, color: '#0f2419' }}>1. EMD Deposit Confirmed (₹5,000)</span>
              </div>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
                <CheckCircle2 size={20} color="#27ae60" />
                <span style={{ fontSize: '0.85rem', fontWeight: 600, color: '#0f2419' }}>2. Identity &amp; KYC Verified</span>
              </div>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
                <div style={{ width: '20px', height: '20px', borderRadius: '50%', backgroundColor: '#c9962c', color: '#0f2419', display: 'flex', alignItems: 'center', justifyContent: 'center', fontSize: '0.75rem', fontWeight: 700 }}>3</div>
                <span style={{ fontSize: '0.85rem', fontWeight: 700, color: '#c9962c' }}>3. Set Confidential Maximum</span>
              </div>
            </div>

            {/* Warning Box */}
            <div style={{
              backgroundColor: 'rgba(201, 150, 44, 0.1)',
              border: '1px solid rgba(201, 150, 44, 0.3)',
              borderRadius: 'var(--radius-sm)',
              padding: '1rem',
              marginBottom: '1.5rem',
              display: 'flex',
              gap: '0.75rem'
            }}>
              <AlertCircle size={20} color="#c9962c" style={{ flexShrink: 0 }} />
              <div style={{ fontSize: '0.8rem', color: '#0f2419', lineHeight: 1.4 }}>
                <strong>Confidentiality Guarantee:</strong> Your proxy maximum is stored encrypted and will only auto-increment by ₹100 minimum steps when competing bids are placed.
              </div>
            </div>

            {/* Input Form */}
            <form onSubmit={handleConfirmProxy}>
              <div className="form-group">
                <label>Target Lot</label>
                <select className="input-field" style={{ width: '100%' }}>
                  <option>1964 Rolex Submariner Ref. 5513 Vintage Diver Watch</option>
                  <option>2021 Caterpillar 320 Next Gen Hydraulic Excavator</option>
                </select>
              </div>

              <div className="form-group">
                <label>Confidential Maximum Amount (₹)</label>
                <input
                  type="number"
                  className="input-field"
                  value={proxyMax}
                  onChange={(e) => setProxyMax(Number(e.target.value))}
                  style={{ fontFamily: 'var(--font-mono)', fontSize: '1.1rem', fontWeight: 700 }}
                />
              </div>

              {proxySuccess && (
                <div style={{ backgroundColor: 'rgba(39,174,96,0.15)', color: '#27ae60', padding: '0.75rem', borderRadius: '4px', fontSize: '0.85rem', marginBottom: '1rem', fontWeight: 600 }}>
                  ✓ Proxy maximum of ₹{proxyMax.toLocaleString('en-IN')} activated!
                </div>
              )}

              <button type="submit" className="btn btn-gold" style={{ width: '100%', padding: '0.85rem' }}>
                Confirm Proxy Maximum
              </button>
            </form>
          </div>

          {/* RIGHT PANEL: TABLES FOR MY BIDS & EMD LEDGER */}
          <div style={{ display: 'flex', flexDirection: 'column', gap: '2rem' }}>
            
            {/* My Active Bids Table */}
            <div style={{
              backgroundColor: '#fff',
              borderRadius: 'var(--radius-md)',
              padding: '1.5rem',
              border: '1px solid rgba(15,36,25,0.1)',
              boxShadow: 'var(--shadow-sm)'
            }}>
              <h3 style={{ fontSize: '1.15rem', color: '#0f2419', marginBottom: '1rem' }}>My Active Bids &amp; Proxy Limits</h3>
              <table style={{ width: '100%', borderCollapse: 'collapse', fontSize: '0.88rem' }}>
                <thead>
                  <tr style={{ borderBottom: '2px solid #eee', textAlign: 'left', color: 'var(--color-muted-text)' }}>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Lot Title</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Current Price</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>My Proxy Max</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Status</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Action</th>
                  </tr>
                </thead>
                <tbody>
                  {activeBids.map((b) => (
                    <tr key={b.id} style={{ borderBottom: '1px solid #f5f5f5' }}>
                      <td style={{ padding: '0.85rem 0.5rem', fontWeight: 600, color: '#0f2419', maxWidth: '250px' }}>{b.lotTitle}</td>
                      <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)', fontWeight: 700, color: '#c9962c' }}>₹{b.amount.toLocaleString('en-IN')}</td>
                      <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)' }}>₹{b.proxyMax.toLocaleString('en-IN')}</td>
                      <td style={{ padding: '0.85rem 0.5rem' }}>
                        <span className={`badge ${b.status === 'WINNING' ? 'badge-active' : b.status === 'OUTBID' ? 'badge-live' : 'badge-extended'}`}>
                          {b.status}
                        </span>
                      </td>
                      <td style={{ padding: '0.85rem 0.5rem' }}>
                        {b.status === 'WINNING' ? (
                          <Link to="/checkout" className="btn btn-gold" style={{ padding: '0.35rem 0.75rem', fontSize: '0.75rem' }}>
                            Checkout <ArrowRight size={12} />
                          </Link>
                        ) : (
                          <button className="btn btn-dark" style={{ padding: '0.35rem 0.75rem', fontSize: '0.75rem' }}>Raise Bid</button>
                        )}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>

            {/* EMD Ledger Table */}
            <div style={{
              backgroundColor: '#fff',
              borderRadius: 'var(--radius-md)',
              padding: '1.5rem',
              border: '1px solid rgba(15,36,25,0.1)',
              boxShadow: 'var(--shadow-sm)'
            }}>
              <h3 style={{ fontSize: '1.15rem', color: '#0f2419', marginBottom: '1rem' }}>Earnest Money Deposit (EMD) Ledger</h3>
              <table style={{ width: '100%', borderCollapse: 'collapse', fontSize: '0.88rem' }}>
                <thead>
                  <tr style={{ borderBottom: '2px solid #eee', textAlign: 'left', color: 'var(--color-muted-text)' }}>
                    <th style={{ padding: '0.75rem 0.5rem' }}>EMD ID</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Allocation / Lot</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Amount</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Razorpay VA</th>
                    <th style={{ padding: '0.75rem 0.5rem' }}>Status</th>
                  </tr>
                </thead>
                <tbody>
                  {emdLedger.map((e) => (
                    <tr key={e.id} style={{ borderBottom: '1px solid #f5f5f5' }}>
                      <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)', fontWeight: 600 }}>{e.id}</td>
                      <td style={{ padding: '0.85rem 0.5rem', color: '#0f2419' }}>{e.lot}</td>
                      <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)', fontWeight: 700, color: '#0f2419' }}>₹{e.amount.toLocaleString('en-IN')}</td>
                      <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)', color: '#666' }}>{e.va}</td>
                      <td style={{ padding: '0.85rem 0.5rem' }}>
                        <span className={`badge ${e.status === 'LOCKED' ? 'badge-extended' : e.status === 'CONFIRMED' ? 'badge-active' : 'badge-closed'}`}>
                          {e.status}
                        </span>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </div>
  );
};
