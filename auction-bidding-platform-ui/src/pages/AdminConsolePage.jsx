import React, { useState } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { ShieldCheck, CheckCircle2, XCircle, AlertTriangle, FileText, Users, DollarSign, Activity } from 'lucide-react';
import api from '../services/api';

export const AdminConsolePage = () => {
  const [activeTab, setActiveTab] = useState('approvals');
  const [resolutionText, setResolutionText] = useState('');
  const [disputeResolved, setDisputeResolved] = useState(false);

  const [pendingLots, setPendingLots] = useState([
    { id: 'LOT-991', title: '2023 CNC Lathe Machine Dual Spindle', seller: 'TechnoFab Ltd', starting: 45000, reserve: 55000 },
    { id: 'LOT-992', title: 'Lot of 100 Commercial Dell Laptops', seller: 'Corporate Surplus', starting: 15000, reserve: 20000 }
  ]);

  const [disputes, setDisputes] = useState([
    { id: 'DIS-101', lotTitle: '1964 Rolex Submariner', buyer: 'Elena Rostova', seller: 'Heritage Vaults', reason: 'Provenance Certificate Missing Copy', status: 'OPEN' }
  ]);

  const handleApproveLot = (lotId) => {
    setPendingLots((prev) => prev.filter(l => l.id !== lotId));
  };

  const handleResolveDispute = (e) => {
    e.preventDefault();
    setDisputeResolved(true);
    setDisputes((prev) => prev.map(d => ({ ...d, status: 'RESOLVED' })));
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh', backgroundColor: '#f2ead9' }}>
      <Navbar />

      <div style={{ display: 'flex', flex: 1 }}>
        {/* DARK SIDEBAR */}
        <aside style={{
          width: '260px',
          backgroundColor: '#0f2419',
          color: '#f2ead9',
          padding: '2rem 1.25rem',
          display: 'flex',
          flexDirection: 'column',
          gap: '0.5rem',
          borderRight: '1px solid rgba(201, 150, 44, 0.2)'
        }}>
          <div style={{ fontSize: '0.7rem', color: '#c9962c', textTransform: 'uppercase', letterSpacing: '0.1em', marginBottom: '1rem', fontWeight: 700 }}>
            Platform Admin Console
          </div>

          {[
            { id: 'approvals', label: 'Lot Approvals (2)', icon: FileText },
            { id: 'disputes', label: 'Dispute Resolution (1)', icon: AlertTriangle },
            { id: 'kyc', label: 'Seller KYC Queue', icon: Users },
            { id: 'aml', label: 'AML Review Queue', icon: ShieldCheck }
          ].map((item) => {
            const Icon = item.icon;
            const isSel = activeTab === item.id;
            return (
              <button
                key={item.id}
                onClick={() => setActiveTab(item.id)}
                style={{
                  display: 'flex',
                  alignItems: 'center',
                  gap: '0.75rem',
                  padding: '0.75rem 1rem',
                  borderRadius: 'var(--radius-sm)',
                  backgroundColor: isSel ? 'rgba(201, 150, 44, 0.15)' : 'transparent',
                  color: isSel ? '#c9962c' : '#f2ead9',
                  border: isSel ? '1px solid rgba(201, 150, 44, 0.3)' : 'none',
                  fontSize: '0.9rem',
                  fontWeight: isSel ? 700 : 500,
                  cursor: 'pointer',
                  textAlign: 'left'
                }}
              >
                <Icon size={18} color={isSel ? '#c9962c' : '#f2ead9'} />
                {item.label}
              </button>
            );
          })}
        </aside>

        {/* MAIN ADMIN CONTENT */}
        <main style={{ flex: 1, padding: '2.5rem 3rem' }}>
          
          {/* KPI STAT CARDS */}
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.5rem', marginBottom: '2.5rem' }}>
            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Pending Lot Approvals</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#c9962c', margin: '0.2rem 0' }}>{pendingLots.length}</div>
              <div style={{ fontSize: '0.75rem', color: '#6b7c72' }}>Requires Admin Audit</div>
            </div>

            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Open Disputes</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#c0392b', margin: '0.2rem 0' }}>1</div>
              <div style={{ fontSize: '0.75rem', color: '#c0392b', fontWeight: 600 }}>Action Needed</div>
            </div>

            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Seller KYC Queue</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#0f2419', margin: '0.2rem 0' }}>5</div>
              <div style={{ fontSize: '0.75rem', color: '#27ae60', fontWeight: 600 }}>Auto-verified GSTIN</div>
            </div>

            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">AML Risk Alerts</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#27ae60', margin: '0.2rem 0' }}>0</div>
              <div style={{ fontSize: '0.75rem', color: '#27ae60', fontWeight: 600 }}>All Accounts Clear</div>
            </div>
          </div>

          {/* LOT APPROVALS TABLE */}
          {activeTab === 'approvals' && (
            <div style={{ backgroundColor: '#fff', borderRadius: 'var(--radius-md)', padding: '2rem', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <h2 style={{ fontSize: '1.3rem', color: '#0f2419', marginBottom: '1.25rem' }}>Pending Lot Approvals</h2>
              {pendingLots.length === 0 ? (
                <div style={{ padding: '2rem', textAlign: 'center', color: '#666' }}>All pending lots have been reviewed.</div>
              ) : (
                <table style={{ width: '100%', borderCollapse: 'collapse', fontSize: '0.88rem' }}>
                  <thead>
                    <tr style={{ borderBottom: '2px solid #eee', textAlign: 'left' }}>
                      <th style={{ padding: '0.75rem' }}>Lot ID</th>
                      <th style={{ padding: '0.75rem' }}>Title</th>
                      <th style={{ padding: '0.75rem' }}>Seller Business</th>
                      <th style={{ padding: '0.75rem' }}>Starting Bid</th>
                      <th style={{ padding: '0.75rem' }}>Reserve</th>
                      <th style={{ padding: '0.75rem' }}>Action</th>
                    </tr>
                  </thead>
                  <tbody>
                    {pendingLots.map((lot) => (
                      <tr key={lot.id} style={{ borderBottom: '1px solid #f0f0f0' }}>
                        <td style={{ padding: '0.75rem', fontFamily: 'var(--font-mono)', fontWeight: 600 }}>{lot.id}</td>
                        <td style={{ padding: '0.75rem', fontWeight: 600, color: '#0f2419' }}>{lot.title}</td>
                        <td style={{ padding: '0.75rem', color: '#555' }}>{lot.seller}</td>
                        <td style={{ padding: '0.75rem', fontFamily: 'var(--font-mono)' }}>₹{lot.starting.toLocaleString('en-IN')}</td>
                        <td style={{ padding: '0.75rem', fontFamily: 'var(--font-mono)' }}>₹{lot.reserve.toLocaleString('en-IN')}</td>
                        <td style={{ padding: '0.75rem', display: 'flex', gap: '0.5rem' }}>
                          <button onClick={() => handleApproveLot(lot.id)} className="btn btn-gold" style={{ padding: '0.35rem 0.75rem', fontSize: '0.78rem' }}>
                            <CheckCircle2 size={14} /> Approve
                          </button>
                          <button onClick={() => handleApproveLot(lot.id)} className="btn btn-dark" style={{ padding: '0.35rem 0.75rem', fontSize: '0.78rem' }}>
                            <XCircle size={14} /> Reject
                          </button>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              )}
            </div>
          )}

          {/* DISPUTE RESOLUTION MODAL / SECTION */}
          {activeTab === 'disputes' && (
            <div style={{ backgroundColor: '#fff', borderRadius: 'var(--radius-md)', padding: '2rem', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <h2 style={{ fontSize: '1.3rem', color: '#0f2419', marginBottom: '1.25rem' }}>Dispute Resolution Desk</h2>
              {disputes.map((d) => (
                <div key={d.id} style={{ backgroundColor: '#f8f5ee', padding: '1.5rem', borderRadius: 'var(--radius-sm)', marginBottom: '1.5rem', border: '1px solid #e0d5c0' }}>
                  <div style={{ display: 'flex', justifyContent: 'space-between', marginBottom: '0.5rem' }}>
                    <span style={{ fontFamily: 'var(--font-mono)', fontWeight: 700, color: '#c0392b' }}>DISPUTE #{d.id}</span>
                    <span className="badge badge-live">{d.status}</span>
                  </div>
                  <h4 style={{ color: '#0f2419', marginBottom: '0.25rem' }}>{d.lotTitle}</h4>
                  <div style={{ fontSize: '0.85rem', color: '#555', marginBottom: '0.75rem' }}>
                    Raised by <strong>{d.buyer}</strong> against <strong>{d.seller}</strong>
                  </div>
                  <div style={{ backgroundColor: '#fff', padding: '0.75rem', borderRadius: '4px', fontSize: '0.85rem', marginBottom: '1rem', border: '1px solid #eee' }}>
                    <strong>Reason: </strong> {d.reason}
                  </div>

                  <form onSubmit={handleResolveDispute}>
                    <div className="form-group">
                      <label>Admin Resolution Order</label>
                      <input
                        type="text"
                        className="input-field"
                        placeholder="e.g. Seller mandated to provide certified copy within 48 hours or refund EMD."
                        value={resolutionText}
                        onChange={(e) => setResolutionText(e.target.value)}
                        required
                      />
                    </div>
                    {disputeResolved && (
                      <div style={{ color: '#27ae60', fontWeight: 700, marginBottom: '1rem' }}>✓ Dispute resolved and order dispatched!</div>
                    )}
                    <button type="submit" className="btn btn-gold">Issue Official Admin Resolution</button>
                  </form>
                </div>
              ))}
            </div>
          )}
        </main>
      </div>

      <Footer />
    </div>
  );
};
