import React, { useState } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { LotImageGraphic } from '../components/LotImageGraphic';
import { Video, Users, Clock, Gavel, Send, AlertTriangle, ShieldCheck } from 'lucide-react';

export const LiveAuctionRoomPage = () => {
  const [currentPrice, setCurrentPrice] = useState(22400);
  const [chatInput, setChatInput] = useState('');
  const [chatMessages, setChatMessages] = useState([
    { id: 1, user: 'Bidder_88', text: 'Stunning dial patina on this reference!' },
    { id: 2, user: 'Horology_Collector', text: 'Is the movement timing certificate included?' },
    { id: 3, user: 'Auctioneer_Marcus', text: 'Yes, certified timing report is in the provenance folder.' }
  ]);
  const [liveBids, setLiveBids] = useState([
    { id: 1, bidder: 'Bidder #882', amount: 22400, time: '23:04:12', status: 'WINNING' },
    { id: 2, bidder: 'Bidder #514', amount: 21900, time: '23:03:45', status: 'OUTBID' },
    { id: 3, bidder: 'Bidder #109', amount: 20500, time: '23:02:10', status: 'OUTBID' }
  ]);

  const handleQuickBid = (increment) => {
    const newPrice = currentPrice + increment;
    setCurrentPrice(newPrice);
    setLiveBids((prev) => [
      { id: Date.now(), bidder: 'You (Bidder #991)', amount: newPrice, time: new Date().toLocaleTimeString(), status: 'WINNING' },
      ...prev
    ]);
  };

  const handleSendChat = (e) => {
    e.preventDefault();
    if (!chatInput.trim()) return;
    setChatMessages((prev) => [...prev, { id: Date.now(), user: 'You', text: chatInput }]);
    setChatInput('');
  };

  return (
    <div style={{ backgroundColor: 'var(--bg-dark-green)', color: '#f8f4ec', minHeight: '100vh', display: 'flex', flexDirection: 'column' }}>
      <Navbar />

      {/* TICKER BAR */}
      <div style={{
        backgroundColor: '#11261b',
        borderBottom: '1px solid var(--color-gold-border)',
        padding: '0.65rem 1.5rem',
        overflow: 'hidden',
        whiteSpace: 'nowrap'
      }}>
        <div style={{
          display: 'inline-flex',
          gap: '3rem',
          fontSize: '0.82rem',
          fontFamily: 'var(--font-mono)',
          color: '#d4af37',
          fontWeight: 700
        }}>
          <span>🔥 LOT #923A7818 — CURRENT HIGH: ₹22,400</span>
          <span>⚡ 3-MIN ANTI-SNIPE EXTENSION ENGINE ACTIVE</span>
          <span>🏆 LOT #39876AED HAMMERED FOR ₹104,000</span>
          <span>⚡ 1,482 BIDDERS STREAMING STAGE</span>
        </div>
      </div>

      {/* MAIN LIVE ROOM GRID */}
      <div style={{ maxWidth: '1480px', margin: '0 auto', padding: '2.5rem 2.5rem', flex: 1, width: '100%' }}>
        <div style={{ display: 'grid', gridTemplateColumns: '1fr 400px', gap: '2.5rem' }}>
          
          {/* CENTER STAGE */}
          <div>
            {/* Live Video Stage Container */}
            <div style={{
              height: '440px',
              backgroundColor: '#07140d',
              borderRadius: 'var(--radius-md)',
              border: '1px solid var(--color-gold-border)',
              position: 'relative',
              boxShadow: 'var(--shadow-dark-card)',
              marginBottom: '1.75rem',
              overflow: 'hidden'
            }}>
              <LotImageGraphic categoryId="Horology & Watches" title="1964 Rolex Submariner Ref. 5513 Vintage Diver Watch" />

              {/* Stage Overlay Badges */}
              <div style={{ position: 'absolute', top: '18px', left: '18px', display: 'flex', gap: '0.85rem' }}>
                <span className="badge badge-live">LIVE STAGE BROADCAST</span>
                <span style={{
                  backgroundColor: 'rgba(0,0,0,0.75)',
                  color: '#f8f4ec',
                  fontSize: '0.78rem',
                  padding: '0.3rem 0.75rem',
                  borderRadius: '4px',
                  display: 'flex',
                  alignItems: 'center',
                  gap: '0.4rem',
                  border: '1px solid rgba(255,255,255,0.15)'
                }}>
                  <Users size={14} color="#d4af37" /> 1,482 Stage Attendees
                </span>
              </div>

              <div style={{
                position: 'absolute',
                top: '18px',
                right: '18px',
                backgroundColor: 'rgba(0,0,0,0.75)',
                color: '#d93829',
                fontFamily: 'var(--font-mono)',
                fontWeight: 800,
                fontSize: '0.9rem',
                padding: '0.35rem 0.85rem',
                borderRadius: '4px',
                border: '1px solid rgba(217, 56, 41, 0.4)',
                display: 'flex',
                alignItems: 'center',
                gap: '0.4rem'
              }}>
                <Clock size={15} /> 00:02:45
              </div>
            </div>

            {/* LIVE PRICE & QUICK BID ACTIONS */}
            <div style={{
              backgroundColor: '#11261b',
              borderRadius: 'var(--radius-md)',
              padding: '1.75rem 2rem',
              border: '1px solid var(--color-gold-border)',
              display: 'flex',
              justifyContent: 'space-between',
              alignItems: 'center',
              flexWrap: 'wrap',
              gap: '1.5rem',
              boxShadow: 'var(--shadow-dark-card)'
            }}>
              <div>
                <div className="meta-label" style={{ color: '#9ab0a3' }}>Current Price</div>
                <div style={{ fontFamily: 'var(--font-mono)', fontSize: '2.8rem', fontWeight: 800, color: '#d4af37' }}>
                  ₹{currentPrice.toLocaleString('en-IN')}
                </div>
              </div>

              <div style={{ display: 'flex', gap: '1rem' }}>
                <button
                  onClick={() => handleQuickBid(500)}
                  className="btn btn-gold"
                  style={{ padding: '1rem 1.75rem', fontSize: '1.05rem' }}
                >
                  <Gavel size={20} /> Bid + ₹500
                </button>
                <button
                  onClick={() => handleQuickBid(1000)}
                  className="btn btn-gold"
                  style={{ padding: '1rem 1.75rem', fontSize: '1.05rem' }}
                >
                  <Gavel size={20} /> Bid + ₹1,000
                </button>
              </div>
            </div>

            <div style={{
              marginTop: '1.25rem',
              fontSize: '0.85rem',
              color: '#9ab0a3',
              display: 'flex',
              alignItems: 'center',
              gap: '0.6rem'
            }}>
              <AlertTriangle size={16} color="#d4af37" />
              <span>Anti-Snipe Protection Active: Bids placed within the final 3 minutes automatically extend the countdown clock by +3 minutes.</span>
            </div>
          </div>

          {/* RIGHT SIDEBAR: LIVE FEED & CHAT */}
          <div style={{ display: 'flex', flexDirection: 'column', gap: '1.75rem' }}>
            
            {/* Live Bid Feed */}
            <div style={{
              backgroundColor: '#11261b',
              borderRadius: 'var(--radius-md)',
              padding: '1.5rem',
              border: '1px solid var(--color-gold-border)',
              height: '270px',
              display: 'flex',
              flexDirection: 'column'
            }}>
              <div style={{ fontSize: '0.85rem', fontWeight: 800, textTransform: 'uppercase', letterSpacing: '0.08em', color: '#d4af37', marginBottom: '0.85rem' }}>
                Live Bid Feed
              </div>
              <div style={{ flex: 1, overflowY: 'auto', display: 'flex', flexDirection: 'column', gap: '0.6rem' }}>
                {liveBids.map((b) => (
                  <div key={b.id} style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    alignItems: 'center',
                    padding: '0.6rem 0.85rem',
                    backgroundColor: 'rgba(0,0,0,0.35)',
                    borderRadius: '4px',
                    fontSize: '0.85rem',
                    borderLeft: b.status === 'WINNING' ? '3px solid #d4af37' : 'none'
                  }}>
                    <div>
                      <div style={{ fontWeight: 700 }}>{b.bidder}</div>
                      <div style={{ fontSize: '0.72rem', color: '#9ab0a3' }}>{b.time}</div>
                    </div>
                    <div style={{ fontFamily: 'var(--font-mono)', fontWeight: 800, color: '#d4af37', fontSize: '0.95rem' }}>
                      ₹{b.amount.toLocaleString('en-IN')}
                    </div>
                  </div>
                ))}
              </div>
            </div>

            {/* Room Chat */}
            <div style={{
              backgroundColor: '#11261b',
              borderRadius: 'var(--radius-md)',
              padding: '1.5rem',
              border: '1px solid var(--color-gold-border)',
              height: '320px',
              display: 'flex',
              flexDirection: 'column'
            }}>
              <div style={{ fontSize: '0.85rem', fontWeight: 800, textTransform: 'uppercase', letterSpacing: '0.08em', color: '#d4af37', marginBottom: '0.85rem' }}>
                Room Chat
              </div>
              <div style={{ flex: 1, overflowY: 'auto', display: 'flex', flexDirection: 'column', gap: '0.7rem', marginBottom: '0.85rem' }}>
                {chatMessages.map((msg) => (
                  <div key={msg.id} style={{ fontSize: '0.82rem', backgroundColor: 'rgba(255,255,255,0.04)', padding: '0.5rem 0.75rem', borderRadius: '4px' }}>
                    <strong style={{ color: '#d4af37' }}>{msg.user}: </strong>
                    <span>{msg.text}</span>
                  </div>
                ))}
              </div>

              <form onSubmit={handleSendChat} style={{ display: 'flex', gap: '0.5rem' }}>
                <input
                  type="text"
                  className="input-field input-field-dark"
                  placeholder="Chat with room..."
                  value={chatInput}
                  onChange={(e) => setChatInput(e.target.value)}
                  style={{ flex: 1, padding: '0.55rem 0.85rem', fontSize: '0.85rem' }}
                />
                <button type="submit" className="btn btn-gold" style={{ padding: '0.55rem 0.85rem' }}>
                  <Send size={15} />
                </button>
              </form>
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </div>
  );
};
