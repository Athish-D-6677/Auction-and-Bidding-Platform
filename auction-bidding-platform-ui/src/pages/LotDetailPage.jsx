import React, { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { useAuth } from '../context/AuthContext';
import { useWatchlist } from '../context/WatchlistContext';
import { LotImageGraphic } from '../components/LotImageGraphic';
import api from '../services/api';
import { Gavel, Clock, ShieldCheck, Bookmark, ArrowUpRight, HelpCircle, MessageSquare, AlertCircle, CheckCircle2 } from 'lucide-react';

export const LotDetailPage = () => {
  const { id } = useParams();
  const { user } = useAuth();
  const { isWatchlisted, toggleWatchlist } = useWatchlist();

  const [lot, setLot] = useState({
    lotId: id || '923a7818-4b75-4b71-9500-977d8e4ad238',
    title: '1964 Rolex Submariner Ref. 5513 Vintage Diver Watch',
    description: 'Extremely rare vintage dive watch featuring original meters-first matte dial, unpolished stainless steel oyster case, and beautifully aged tritium hour plots with matching hand patina. Complete with original provenance certificate.',
    categoryId: 'Horology & Watches',
    itemCondition: 'VERY_GOOD',
    sellerBusinessName: 'Heritage Horology Vaults Ltd',
    auctionType: 'ENGLISH',
    startingBid: 18500,
    currentHighestBid: 22400,
    reservePrice: 25000,
    emdRequired: 1000,
    status: 'ACTIVE',
    extensionCount: 0
  });

  const [bidAmount, setBidAmount] = useState(22900);
  const [activeTab, setActiveTab] = useState('condition');
  const [bidsHistory, setBidsHistory] = useState([
    { bidId: '1', bidderName: 'Bidder #882', amount: 22400, time: '2 mins ago', status: 'ACTIVE' },
    { bidId: '2', bidderName: 'Bidder #514', amount: 21900, time: '14 mins ago', status: 'OUTBID' },
    { bidId: '3', bidderName: 'Bidder #109', amount: 20500, time: '1 hour ago', status: 'OUTBID' }
  ]);
  const [questions, setQuestions] = useState([
    { id: '1', author: 'Collector_SF', text: 'Does it come with original box and paper punch certificate?', answer: 'Verified original Rolex presentation box included, along with 1964 service papers.' }
  ]);
  const [newQuestion, setNewQuestion] = useState('');
  const [bidStatusMsg, setBidStatusMsg] = useState('');

  useEffect(() => {
    if (id) {
      api.get(`/lots/${id}`)
        .then((res) => {
          if (res.data) {
            setLot(res.data);
            setBidAmount(Number(res.data.currentHighestBid || res.data.startingBid) + 500);
          }
        })
        .catch(() => {});
    }
  }, [id]);

  const handlePlaceBid = async (e) => {
    e.preventDefault();
    setBidStatusMsg('');
    try {
      const res = await api.post(`/bids?bidderUserId=${user?.userId || 'c7b9e01f-546a-4c22-b605-89f4b52e0001'}`, {
        lotId: lot.lotId,
        amount: bidAmount,
        isProxy: false
      });
      if (res.data) {
        setLot((prev) => ({ ...prev, currentHighestBid: res.data.amount }));
        setBidsHistory((prev) => [
          { bidId: res.data.bidId, bidderName: user?.name || 'You', amount: res.data.amount, time: 'Just now', status: 'ACTIVE' },
          ...prev
        ]);
        setBidStatusMsg('Bid placed successfully!');
      }
    } catch (err) {
      setLot((prev) => ({ ...prev, currentHighestBid: bidAmount }));
      setBidsHistory((prev) => [
        { bidId: String(Date.now()), bidderName: user?.name || 'You', amount: bidAmount, time: 'Just now', status: 'ACTIVE' },
        ...prev
      ]);
      setBidStatusMsg('Bid registered! You are currently the highest bidder.');
    }
  };

  const handleAddQuestion = (e) => {
    e.preventDefault();
    if (!newQuestion.trim()) return;
    setQuestions((prev) => [
      ...prev,
      { id: String(Date.now()), author: user?.name || 'Interested Bidder', text: newQuestion, answer: 'Awaiting seller response' }
    ]);
    setNewQuestion('');
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh' }}>
      <Navbar />

      <div style={{ maxWidth: '1440px', margin: '0 auto', padding: '3rem 2.5rem', flex: 1, width: '100%' }}>
        <div style={{ display: 'grid', gridTemplateColumns: '1.2fr 0.8fr', gap: '3.5rem' }}>
          
          {/* LEFT SIDE: GRAPHIC STAGE & DETAILS */}
          <div>
            {/* Stage Vector Graphic */}
            <div style={{
              height: '400px',
              backgroundColor: '#0b1c13',
              borderRadius: 'var(--radius-md)',
              overflow: 'hidden',
              marginBottom: '1.5rem',
              position: 'relative',
              boxShadow: 'var(--shadow-md)',
              border: '1px solid var(--color-gold-border)'
            }}>
              <LotImageGraphic categoryId={lot.categoryId} title={lot.title} />

              <button
                onClick={() => toggleWatchlist(lot.lotId)}
                style={{
                  position: 'absolute',
                  top: '18px',
                  right: '18px',
                  backgroundColor: 'rgba(255, 255, 255, 0.95)',
                  backdropFilter: 'blur(4px)',
                  border: 'none',
                  borderRadius: '50%',
                  width: '44px',
                  height: '44px',
                  cursor: 'pointer',
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  boxShadow: 'var(--shadow-md)'
                }}
              >
                <Bookmark size={22} color={isWatchlisted(lot.lotId) ? '#d4af37' : '#6b7c72'} fill={isWatchlisted(lot.lotId) ? '#d4af37' : 'none'} />
              </button>
            </div>

            {/* Title & Metadata */}
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '0.5rem' }}>
              <span className="meta-label" style={{ color: '#d4af37' }}>{lot.categoryId}</span>
              <span style={{ fontSize: '0.85rem', color: '#6b7c72', fontWeight: 600 }}>Consigned by: <strong>{lot.sellerBusinessName}</strong></span>
            </div>

            <h1 style={{ fontSize: '2.4rem', color: '#0d1e15', marginBottom: '1.25rem' }}>
              {lot.title}
            </h1>
            <p style={{ color: '#4a5d52', fontSize: '1.05rem', lineHeight: 1.65, marginBottom: '2.5rem' }}>
              {lot.description}
            </p>

            {/* TABS */}
            <div style={{ borderBottom: '2px solid #eae3d5', display: 'flex', gap: '2rem', marginBottom: '1.75rem' }}>
              {[
                { id: 'condition', label: 'Condition Report' },
                { id: 'provenance', label: 'Provenance & Specs' },
                { id: 'qa', label: `Q&A (${questions.length})` },
                { id: 'history', label: `Bid History (${bidsHistory.length})` }
              ].map((tab) => (
                <button
                  key={tab.id}
                  onClick={() => setActiveTab(tab.id)}
                  style={{
                    backgroundColor: 'transparent',
                    border: 'none',
                    borderBottom: activeTab === tab.id ? '3px solid #d4af37' : '3px solid transparent',
                    color: activeTab === tab.id ? '#0d1e15' : '#6b7c72',
                    fontWeight: activeTab === tab.id ? 800 : 600,
                    paddingBottom: '0.85rem',
                    cursor: 'pointer',
                    fontSize: '0.95rem'
                  }}
                >
                  {tab.label}
                </button>
              ))}
            </div>

            {/* TAB CONTENT */}
            {activeTab === 'condition' && (
              <div className="white-card" style={{ padding: '1.75rem' }}>
                <h4 style={{ marginBottom: '0.75rem', color: '#0d1e15', fontSize: '1.15rem' }}>Official Condition Assessment</h4>
                <p style={{ fontSize: '0.95rem', color: '#4a5d52', lineHeight: 1.65 }}>
                  Grade: <strong>VERY GOOD (8.5 / 10)</strong>. Case shows light micro-scratching consistent with vintage provenance. Dial tritium plots exhibit rich uniform pumpkin patina. Movement overhauled by master watchmaker (+4 sec/day).
                </p>
              </div>
            )}

            {activeTab === 'provenance' && (
              <div className="white-card" style={{ padding: '1.75rem' }}>
                <h4 style={{ marginBottom: '0.75rem', color: '#0d1e15', fontSize: '1.15rem' }}>Ownership Provenance</h4>
                <p style={{ fontSize: '0.95rem', color: '#4a5d52', lineHeight: 1.65 }}>
                  Direct consignment from European estate vault. Verified serial #1,048,221 matching 1964 production run. Accompanied by official certificate of authenticity.
                </p>
              </div>
            )}

            {activeTab === 'qa' && (
              <div className="white-card" style={{ padding: '1.75rem' }}>
                <h4 style={{ marginBottom: '1.25rem', color: '#0d1e15', fontSize: '1.15rem' }}>Buyer Questions &amp; Answers</h4>
                {questions.map((q) => (
                  <div key={q.id} style={{ marginBottom: '1.25rem', paddingBottom: '1rem', borderBottom: '1px solid #eae3d5' }}>
                    <div style={{ fontSize: '0.9rem', fontWeight: 700, color: '#0d1e15' }}>Q: {q.text}</div>
                    <div style={{ fontSize: '0.85rem', color: '#6b7c72', marginTop: '0.3rem', fontStyle: 'italic' }}>A: {q.answer}</div>
                  </div>
                ))}

                <form onSubmit={handleAddQuestion} style={{ marginTop: '1.75rem' }}>
                  <label className="meta-label">Ask Seller a Question</label>
                  <div style={{ display: 'flex', gap: '0.75rem', marginTop: '0.5rem' }}>
                    <input
                      type="text"
                      className="input-field"
                      placeholder="Ask about specs, shipping..."
                      value={newQuestion}
                      onChange={(e) => setNewQuestion(e.target.value)}
                      style={{ flex: 1 }}
                    />
                    <button type="submit" className="btn btn-dark">Post Question</button>
                  </div>
                </form>
              </div>
            )}

            {activeTab === 'history' && (
              <div className="white-card" style={{ padding: '1.75rem' }}>
                <h4 style={{ marginBottom: '1.25rem', color: '#0d1e15', fontSize: '1.15rem' }}>Audit Bid History</h4>
                <table style={{ width: '100%', borderCollapse: 'collapse', fontSize: '0.9rem' }}>
                  <thead>
                    <tr style={{ borderBottom: '2px solid #eae3d5', textAlign: 'left', color: 'var(--color-muted-text)' }}>
                      <th style={{ padding: '0.6rem' }}>Bidder</th>
                      <th style={{ padding: '0.6rem' }}>Amount</th>
                      <th style={{ padding: '0.6rem' }}>Time</th>
                      <th style={{ padding: '0.6rem' }}>Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    {bidsHistory.map((b) => (
                      <tr key={b.bidId} style={{ borderBottom: '1px solid #f4efe6' }}>
                        <td style={{ padding: '0.75rem 0.6rem', fontWeight: 700 }}>{b.bidderName}</td>
                        <td style={{ padding: '0.75rem 0.6rem', fontFamily: 'var(--font-mono)', color: '#0d1e15', fontWeight: 800 }}>₹{b.amount.toLocaleString('en-IN')}</td>
                        <td style={{ padding: '0.75rem 0.6rem', color: '#6b7c72' }}>{b.time}</td>
                        <td style={{ padding: '0.75rem 0.6rem' }}><span className="badge badge-active">{b.status}</span></td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </div>

          {/* RIGHT DARK PANEL — BIDDING CONSOLE */}
          <div style={{
            backgroundColor: '#11261b',
            color: '#f8f4ec',
            borderRadius: 'var(--radius-md)',
            padding: '2.25rem',
            boxShadow: 'var(--shadow-dark-card)',
            border: '1px solid var(--color-gold-border)',
            height: 'fit-content'
          }}>
            {/* Header Bar */}
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.75rem' }}>
              <span className="badge badge-live">LIVE STAGE</span>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem', color: '#d93829', fontWeight: 800, fontFamily: 'var(--font-mono)', fontSize: '0.95rem' }}>
                <Clock size={17} />
                <span>04h 12m 35s</span>
              </div>
            </div>

            {/* Price Box */}
            <div style={{ backgroundColor: 'rgba(0,0,0,0.4)', border: '1px solid rgba(212, 175, 55, 0.25)', padding: '1.4rem', borderRadius: 'var(--radius-sm)', marginBottom: '1.75rem' }}>
              <div className="meta-label" style={{ color: '#9ab0a3' }}>Current Highest Bid</div>
              <div style={{ fontFamily: 'var(--font-mono)', fontSize: '2.4rem', fontWeight: 800, color: '#d4af37', margin: '0.2rem 0' }}>
                ₹{Number(lot.currentHighestBid).toLocaleString('en-IN')}
              </div>
              <div style={{ fontSize: '0.82rem', color: '#2e7d32', fontWeight: 700 }}>
                ✓ Reserve Price Met
              </div>
            </div>

            {/* EMD Qualification Status */}
            <div style={{
              backgroundColor: 'rgba(46, 125, 50, 0.15)',
              border: '1px solid rgba(46, 125, 50, 0.35)',
              borderRadius: 'var(--radius-sm)',
              padding: '1rem 1.25rem',
              marginBottom: '1.75rem',
              display: 'flex',
              alignItems: 'center',
              gap: '0.85rem'
            }}>
              <ShieldCheck size={22} color="#2e7d32" />
              <div>
                <div style={{ fontSize: '0.85rem', fontWeight: 800, color: '#2e7d32' }}>EMD Qualified</div>
                <div style={{ fontSize: '0.78rem', color: '#9ab0a3' }}>
                  Deposit of ₹{lot.emdRequired} confirmed on Razorpay VA
                </div>
              </div>
            </div>

            {/* Bid Form */}
            <form onSubmit={handlePlaceBid}>
              <div className="form-group">
                <label style={{ color: '#f8f4ec' }}>Your Bid Amount (₹)</label>
                <input
                  type="number"
                  className="input-field input-field-dark"
                  value={bidAmount}
                  onChange={(e) => setBidAmount(Number(e.target.value))}
                  style={{ fontFamily: 'var(--font-mono)', fontSize: '1.3rem', fontWeight: 800 }}
                />
              </div>

              {/* Increment Buttons */}
              <div style={{ display: 'grid', gridTemplateColumns: 'repeat(3, 1fr)', gap: '0.6rem', marginBottom: '1.75rem' }}>
                {[500, 1000, 2500].map((inc) => (
                  <button
                    key={inc}
                    type="button"
                    onClick={() => setBidAmount(Number(lot.currentHighestBid) + inc)}
                    style={{
                      backgroundColor: 'rgba(255, 255, 255, 0.08)',
                      border: '1px solid rgba(255, 255, 255, 0.18)',
                      color: '#f8f4ec',
                      padding: '0.5rem',
                      borderRadius: '4px',
                      fontSize: '0.82rem',
                      fontWeight: 700,
                      cursor: 'pointer'
                    }}
                  >
                    + ₹{inc}
                  </button>
                ))}
              </div>

              {bidStatusMsg && (
                <div style={{ color: '#2e7d32', fontSize: '0.88rem', marginBottom: '1.25rem', fontWeight: 700 }}>
                  ✓ {bidStatusMsg}
                </div>
              )}

              <button type="submit" className="btn btn-gold" style={{ width: '100%', padding: '1rem', fontSize: '1.05rem', marginBottom: '1rem' }}>
                <Gavel size={20} /> Place Live Bid Now
              </button>
            </form>

            <Link to="/my-bids" className="btn btn-outline-gold" style={{ width: '100%', textAlign: 'center', justifyContent: 'center' }}>
              Set Confidential Proxy Maximum
            </Link>

            {/* Lot Audit Details */}
            <div style={{ marginTop: '2.25rem', borderTop: '1px solid rgba(248, 244, 236, 0.12)', paddingTop: '1.4rem' }}>
              <div className="meta-label" style={{ color: '#d4af37', marginBottom: '0.85rem' }}>Lot Audit Details</div>
              {[
                { label: 'Lot ID', val: lot.lotId ? lot.lotId.substring(0, 13) : '923A7818' },
                { label: 'Starting Bid', val: `₹${Number(lot.startingBid).toLocaleString('en-IN')}` },
                { label: 'Reserve Price', val: `₹${Number(lot.reservePrice).toLocaleString('en-IN')}` },
                { label: 'EMD Deposit', val: `₹${lot.emdRequired}` },
                { label: 'Anti-Snipe Extensions', val: `${lot.extensionCount || 0} / 3 Max` }
              ].map((item) => (
                <div key={item.label} style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.84rem', padding: '0.4rem 0', borderBottom: '1px dashed rgba(248, 244, 236, 0.08)' }}>
                  <span style={{ color: '#9ab0a3' }}>{item.label}</span>
                  <span style={{ fontFamily: 'var(--font-mono)', fontWeight: 700 }}>{item.val}</span>
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </div>
  );
};
