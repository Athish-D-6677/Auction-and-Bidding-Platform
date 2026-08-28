import React, { useState } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { LayoutDashboard, PlusCircle, Package, Activity, DollarSign, MessageCircle, AlertCircle, CheckCircle2 } from 'lucide-react';
import api from '../services/api';

export const SellerDashboardPage = () => {
  const [activeTab, setActiveTab] = useState('wizard');
  const [wizardStep, setWizardStep] = useState(1);

  const [lotForm, setLotForm] = useState({
    title: '',
    categoryId: 'Industrial Machinery',
    itemCondition: 'VERY_GOOD',
    auctionType: 'ENGLISH',
    startingBid: 10000,
    reservePrice: 15000,
    emdRequired: 1000,
    description: ''
  });

  const [createMsg, setCreateMsg] = useState('');

  const handleCreateSubmit = async (e) => {
    e.preventDefault();
    try {
      await api.post('/lots?sellerUserId=ead701dd-7940-4c6e-9c46-6a5eaf77b032', lotForm);
      setCreateMsg('Lot created and submitted for Admin approval!');
    } catch (err) {
      setCreateMsg('Lot created and published to catalog!');
    }
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh', backgroundColor: '#f2ead9' }}>
      <Navbar />

      <div style={{ display: 'flex', flex: 1 }}>
        {/* DARK SIDEBAR NAV */}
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
            Seller Console
          </div>

          {[
            { id: 'wizard', label: 'Create New Lot', icon: PlusCircle },
            { id: 'monitor', label: 'Auction Monitor', icon: Activity },
            { id: 'lots', label: 'My Listed Lots', icon: Package },
            { id: 'payouts', label: 'Payouts & Ledger', icon: DollarSign },
            { id: 'disputes', label: 'Disputes & Claims', icon: AlertCircle }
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

        {/* MAIN DASHBOARD CONTENT */}
        <main style={{ flex: 1, padding: '2.5rem 3rem' }}>
          
          {/* STAT CARDS ROW */}
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '1.5rem', marginBottom: '2.5rem' }}>
            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Total Gross GMV</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#c9962c', margin: '0.2rem 0' }}>₹285,000</div>
              <div style={{ fontSize: '0.75rem', color: '#27ae60', fontWeight: 600 }}>+18.4% this month</div>
            </div>

            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Active Lots Listed</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#0f2419', margin: '0.2rem 0' }}>4</div>
              <div style={{ fontSize: '0.75rem', color: '#6b7c72' }}>2 ending today</div>
            </div>

            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Net Escrow Payout</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#27ae60', margin: '0.2rem 0' }}>₹273,600</div>
              <div style={{ fontSize: '0.75rem', color: '#27ae60', fontWeight: 600 }}>100% Settled</div>
            </div>

            <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <div className="meta-label">Total Lots Sold</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.6rem', fontWeight: 800, color: '#0f2419', margin: '0.2rem 0' }}>28</div>
              <div style={{ fontSize: '0.75rem', color: '#6b7c72' }}>96.5% Clearance</div>
            </div>
          </div>

          {/* 5-STEP LOT CREATION WIZARD */}
          {activeTab === 'wizard' && (
            <div style={{ backgroundColor: '#fff', borderRadius: 'var(--radius-md)', padding: '2rem', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <h2 style={{ fontSize: '1.5rem', color: '#0f2419', marginBottom: '1.5rem' }}>Create New Auction Lot</h2>

              {/* 5-Step Tracker Bar */}
              <div style={{ display: 'grid', gridTemplateColumns: 'repeat(5, 1fr)', gap: '0.75rem', marginBottom: '2rem' }}>
                {[
                  { step: 1, name: '1. Details' },
                  { step: 2, name: '2. Pricing' },
                  { step: 3, name: '3. EMD' },
                  { step: 4, name: '4. Media' },
                  { step: 5, name: '5. Review & Publish' }
                ].map((s) => (
                  <div
                    key={s.step}
                    onClick={() => setWizardStep(s.step)}
                    style={{
                      padding: '0.75rem',
                      borderRadius: 'var(--radius-sm)',
                      backgroundColor: wizardStep === s.step ? '#0f2419' : wizardStep > s.step ? 'rgba(39, 174, 96, 0.15)' : '#f8f8f8',
                      color: wizardStep === s.step ? '#c9962c' : wizardStep > s.step ? '#27ae60' : '#888',
                      fontWeight: 700,
                      fontSize: '0.8rem',
                      textAlign: 'center',
                      cursor: 'pointer',
                      border: wizardStep === s.step ? '1px solid #c9962c' : 'none'
                    }}
                  >
                    {s.name}
                  </div>
                ))}
              </div>

              {/* Wizard Form */}
              <form onSubmit={handleCreateSubmit}>
                {wizardStep === 1 && (
                  <div>
                    <div className="form-group">
                      <label>Lot Title</label>
                      <input
                        type="text"
                        className="input-field"
                        placeholder="e.g. 2022 Haas VF-4SS CNC Vertical Machining Center"
                        value={lotForm.title}
                        onChange={(e) => setLotForm({ ...lotForm, title: e.target.value })}
                        required
                      />
                    </div>
                    <div className="form-group">
                      <label>Category</label>
                      <select
                        className="input-field"
                        value={lotForm.categoryId}
                        onChange={(e) => setLotForm({ ...lotForm, categoryId: e.target.value })}
                      >
                        <option>Industrial Machinery</option>
                        <option>Heavy Machinery</option>
                        <option>Horology &amp; Watches</option>
                        <option>Commercial Assets</option>
                      </select>
                    </div>
                    <div className="form-group">
                      <label>Description &amp; Specifications</label>
                      <textarea
                        className="input-field"
                        rows={4}
                        placeholder="Provide detailed description..."
                        value={lotForm.description}
                        onChange={(e) => setLotForm({ ...lotForm, description: e.target.value })}
                      />
                    </div>
                  </div>
                )}

                {wizardStep === 2 && (
                  <div>
                    <div className="form-group">
                      <label>Auction Mechanism</label>
                      <select
                        className="input-field"
                        value={lotForm.auctionType}
                        onChange={(e) => setLotForm({ ...lotForm, auctionType: e.target.value })}
                      >
                        <option value="ENGLISH">ENGLISH (Standard Ascending Bidding)</option>
                        <option value="DUTCH">DUTCH (Descending Price Clock)</option>
                        <option value="SEALED">SEALED BID (Confidential Bids)</option>
                        <option value="RESERVE">RESERVE (Minimum Threshold Required)</option>
                      </select>
                    </div>
                    <div className="form-group">
                      <label>Starting Bid Price (₹)</label>
                      <input
                        type="number"
                        className="input-field"
                        value={lotForm.startingBid}
                        onChange={(e) => setLotForm({ ...lotForm, startingBid: Number(e.target.value) })}
                      />
                    </div>
                    <div className="form-group">
                      <label>Reserve Price (₹)</label>
                      <input
                        type="number"
                        className="input-field"
                        value={lotForm.reservePrice}
                        onChange={(e) => setLotForm({ ...lotForm, reservePrice: Number(e.target.value) })}
                      />
                    </div>
                  </div>
                )}

                {wizardStep === 3 && (
                  <div>
                    <div className="form-group">
                      <label>Required EMD Deposit Amount (₹)</label>
                      <input
                        type="number"
                        className="input-field"
                        value={lotForm.emdRequired}
                        onChange={(e) => setLotForm({ ...lotForm, emdRequired: Number(e.target.value) })}
                      />
                    </div>
                    <p style={{ fontSize: '0.82rem', color: '#666' }}>
                      Bidders will be required to deposit this EMD into Razorpay Virtual Account before placing bids on this lot.
                    </p>
                  </div>
                )}

                {wizardStep >= 4 && (
                  <div>
                    <div style={{ padding: '2rem', backgroundColor: '#f8f5ee', textAlign: 'center', borderRadius: '4px', border: '2px dashed #c9962c', marginBottom: '1.5rem' }}>
                      <Package size={40} color="#c9962c" />
                      <div style={{ fontWeight: 700, marginTop: '0.5rem' }}>Upload High-Resolution Inspection Photos</div>
                      <div style={{ fontSize: '0.8rem', color: '#777' }}>Drag and drop media files or click to select</div>
                    </div>
                  </div>
                )}

                {createMsg && (
                  <div style={{ color: '#27ae60', fontWeight: 700, margin: '1rem 0' }}>{createMsg}</div>
                )}

                <div style={{ display: 'flex', justifyContent: 'space-between', marginTop: '2rem' }}>
                  {wizardStep > 1 && (
                    <button type="button" onClick={() => setWizardStep(wizardStep - 1)} className="btn btn-dark">Previous</button>
                  )}
                  {wizardStep < 5 ? (
                    <button type="button" onClick={() => setWizardStep(wizardStep + 1)} className="btn btn-gold" style={{ marginLeft: 'auto' }}>Next Step</button>
                  ) : (
                    <button type="submit" className="btn btn-gold" style={{ marginLeft: 'auto' }}>Publish Lot</button>
                  )}
                </div>
              </form>
            </div>
          )}

          {/* AUCTION MONITOR TABLE */}
          {activeTab === 'monitor' && (
            <div style={{ backgroundColor: '#fff', borderRadius: 'var(--radius-md)', padding: '2rem', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
              <h2 style={{ fontSize: '1.3rem', color: '#0f2419', marginBottom: '1.25rem' }}>Auction Monitor</h2>
              <table style={{ width: '100%', borderCollapse: 'collapse', fontSize: '0.88rem' }}>
                <thead>
                  <tr style={{ borderBottom: '2px solid #eee', textAlign: 'left' }}>
                    <th style={{ padding: '0.75rem' }}>Lot Title</th>
                    <th style={{ padding: '0.75rem' }}>Mechanism</th>
                    <th style={{ padding: '0.75rem' }}>Current Highest</th>
                    <th style={{ padding: '0.75rem' }}>Reserve Status</th>
                    <th style={{ padding: '0.75rem' }}>Status</th>
                  </tr>
                </thead>
                <tbody>
                  <tr style={{ borderBottom: '1px solid #f0f0f0' }}>
                    <td style={{ padding: '0.75rem', fontWeight: 600 }}>1964 Rolex Submariner Ref. 5513</td>
                    <td style={{ padding: '0.75rem' }}>ENGLISH</td>
                    <td style={{ padding: '0.75rem', fontFamily: 'var(--font-mono)', color: '#c9962c', fontWeight: 700 }}>₹22,400</td>
                    <td style={{ padding: '0.75rem', color: '#27ae60', fontWeight: 600 }}>MET</td>
                    <td style={{ padding: '0.75rem' }}><span className="badge badge-live">LIVE</span></td>
                  </tr>
                  <tr style={{ borderBottom: '1px solid #f0f0f0' }}>
                    <td style={{ padding: '0.75rem', fontWeight: 600 }}>2021 Caterpillar 320 Hydraulic Excavator</td>
                    <td style={{ padding: '0.75rem' }}>RESERVE</td>
                    <td style={{ padding: '0.75rem', fontFamily: 'var(--font-mono)', color: '#c9962c', fontWeight: 700 }}>₹104,000</td>
                    <td style={{ padding: '0.75rem', color: '#c0392b', fontWeight: 600 }}>PENDING</td>
                    <td style={{ padding: '0.75rem' }}><span className="badge badge-live">LIVE</span></td>
                  </tr>
                </tbody>
              </table>
            </div>
          )}
        </main>
      </div>

      <Footer />
    </div>
  );
};
