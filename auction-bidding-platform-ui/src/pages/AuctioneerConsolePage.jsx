import React, { useState } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { Video, Pause, Play, Gavel, Phone, MessageSquare, ArrowRight, ShieldCheck } from 'lucide-react';

export const AuctioneerConsolePage = () => {
  const [sessionStatus, setSessionStatus] = useState('LIVE');
  const [currentLotIndex, setCurrentLotIndex] = useState(1);
  const [phoneBid, setPhoneBid] = useState('');

  const [lotSequence, setLotSequence] = useState([
    { id: 1, title: '1964 Rolex Submariner Ref. 5513', price: 22400, status: 'CURRENT' },
    { id: 2, title: '2021 Caterpillar 320 Next Gen Excavator', price: 104000, status: 'NEXT UP' },
    { id: 3, title: 'Industrial CNC Laser Cutting System 6kW', price: 68000, status: 'QUEUED' }
  ]);

  const [phoneBidsLog, setPhoneBidsLog] = useState([
    { id: 1, operator: 'Phone Line #1', bidder: 'Private Collector A', bid: 22000 }
  ]);

  const handleHammerClose = () => {
    alert('GOING ONCE... GOING TWICE... SOLD! Hammer price recorded.');
  };

  const handlePhoneBidSubmit = (e) => {
    e.preventDefault();
    if (!phoneBid) return;
    setPhoneBidsLog((prev) => [
      { id: Date.now(), operator: 'Phone Line #2', bidder: 'Phone Client', bid: Number(phoneBid) },
      ...prev
    ]);
    setPhoneBid('');
  };

  return (
    <div style={{ backgroundColor: '#0f2419', color: '#f2ead9', minHeight: '100vh', display: 'flex', flexDirection: 'column' }}>
      <Navbar />

      <div style={{ backgroundColor: '#14291d', borderBottom: '1px solid rgba(201,150,44,0.3)', padding: '1rem 2rem' }}>
        <div style={{ maxWidth: '1450px', margin: '0 auto', display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.75rem' }}>
            <span className="badge badge-live">AUCTIONEER CONSOLE</span>
            <div style={{ fontSize: '0.9rem', color: '#c9962c', fontWeight: 600 }}>Room: Premium Fine Asset Auction #104</div>
          </div>
          <div style={{ display: 'flex', gap: '0.75rem' }}>
            <button
              onClick={() => setSessionStatus(sessionStatus === 'LIVE' ? 'PAUSED' : 'LIVE')}
              className="btn btn-dark"
              style={{ fontSize: '0.82rem' }}
            >
              {sessionStatus === 'LIVE' ? <Pause size={14} /> : <Play size={14} />}
              {sessionStatus === 'LIVE' ? 'Pause Auction' : 'Resume Live'}
            </button>
            <button onClick={handleHammerClose} className="btn btn-gold" style={{ fontSize: '0.82rem' }}>
              <Gavel size={14} /> Close Lot &amp; Hammer
            </button>
          </div>
        </div>
      </div>

      <div style={{ maxWidth: '1450px', margin: '0 auto', padding: '2rem', flex: 1, width: '100%' }}>
        <div style={{ display: 'grid', gridTemplateColumns: '300px 1fr 340px', gap: '2rem' }}>
          
          {/* LEFT: LOT SEQUENCE LIST */}
          <div style={{
            backgroundColor: '#14291d',
            borderRadius: 'var(--radius-md)',
            padding: '1.25rem',
            border: '1px solid rgba(201,150,44,0.2)'
          }}>
            <h4 style={{ color: '#c9962c', textTransform: 'uppercase', fontSize: '0.8rem', letterSpacing: '0.05em', marginBottom: '1rem' }}>
              Auction Sequence (3 Lots)
            </h4>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.75rem' }}>
              {lotSequence.map((item, idx) => (
                <div key={item.id} style={{
                  padding: '0.85rem',
                  borderRadius: '4px',
                  backgroundColor: item.status === 'CURRENT' ? 'rgba(201, 150, 44, 0.2)' : 'rgba(0,0,0,0.2)',
                  border: item.status === 'CURRENT' ? '1px solid #c9962c' : '1px solid rgba(255,255,255,0.05)'
                }}>
                  <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.72rem', marginBottom: '0.25rem' }}>
                    <span style={{ color: '#c9962c', fontWeight: 700 }}>LOT #{idx + 1}</span>
                    <span className="badge badge-active" style={{ fontSize: '0.65rem' }}>{item.status}</span>
                  </div>
                  <div style={{ fontSize: '0.85rem', fontWeight: 600, color: '#f2ead9' }}>{item.title}</div>
                  <div style={{ fontFamily: 'var(--font-mono)', color: '#c9962c', fontSize: '0.9rem', marginTop: '0.3rem' }}>
                    ₹{item.price.toLocaleString('en-IN')}
                  </div>
                </div>
              ))}
            </div>
          </div>

          {/* CENTER: STREAM PREVIEW & CONTROLS */}
          <div>
            <div style={{
              height: '380px',
              backgroundColor: '#07140d',
              borderRadius: 'var(--radius-md)',
              border: '1px solid rgba(201,150,44,0.3)',
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center',
              flexDirection: 'column',
              marginBottom: '1.5rem',
              position: 'relative'
            }}>
              <Video size={56} color="#c9962c" />
              <div style={{ marginTop: '0.75rem', fontWeight: 700 }}>AUDIO / VIDEO FEED LIVE</div>

              {/* Status Badge */}
              <div style={{ position: 'absolute', top: '16px', left: '16px' }}>
                <span className="badge badge-live">BROADCASTING</span>
              </div>
            </div>

            {/* Current Lot Card info */}
            <div style={{
              backgroundColor: '#14291d',
              padding: '1.5rem',
              borderRadius: 'var(--radius-md)',
              border: '1px solid rgba(201,150,44,0.2)',
              display: 'flex',
              justifyContent: 'space-between',
              alignItems: 'center'
            }}>
              <div>
                <div className="meta-label" style={{ color: '#c9962c' }}>Currently on Stage</div>
                <h3 style={{ fontSize: '1.3rem', color: '#f2ead9' }}>1964 Rolex Submariner Ref. 5513</h3>
                <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.8rem', fontWeight: 800, color: '#c9962c' }}>
                  ₹22,400.00
                </div>
              </div>

              <div style={{ display: 'flex', gap: '1rem' }}>
                <button onClick={handleHammerClose} className="btn btn-gold" style={{ padding: '0.85rem 1.5rem' }}>
                  <Gavel size={18} /> HAMMER &amp; SELL
                </button>
              </div>
            </div>
          </div>

          {/* RIGHT PANEL: PHONE BIDS & QUESTIONS */}
          <div style={{ display: 'flex', flexDirection: 'column', gap: '1.5rem' }}>
            
            {/* Phone Bid Line */}
            <div style={{
              backgroundColor: '#14291d',
              borderRadius: 'var(--radius-md)',
              padding: '1.25rem',
              border: '1px solid rgba(201,150,44,0.2)'
            }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.75rem', color: '#c9962c', fontSize: '0.85rem', fontWeight: 700 }}>
                <Phone size={16} /> Phone Bid Line Input
              </div>
              <form onSubmit={handlePhoneBidSubmit}>
                <div style={{ display: 'flex', gap: '0.5rem', marginBottom: '0.75rem' }}>
                  <input
                    type="number"
                    className="input-field input-field-dark"
                    placeholder="Enter phone bid ₹"
                    value={phoneBid}
                    onChange={(e) => setPhoneBid(e.target.value)}
                    style={{ flex: 1, fontSize: '0.85rem' }}
                  />
                  <button type="submit" className="btn btn-gold" style={{ padding: '0.4rem 0.75rem' }}>Inject</button>
                </div>
              </form>

              <div style={{ display: 'flex', flexDirection: 'column', gap: '0.4rem', fontSize: '0.8rem' }}>
                {phoneBidsLog.map((pb) => (
                  <div key={pb.id} style={{ display: 'flex', justifyContent: 'space-between', backgroundColor: 'rgba(0,0,0,0.3)', padding: '0.4rem 0.6rem', borderRadius: '4px' }}>
                    <span>{pb.operator}</span>
                    <strong style={{ color: '#c9962c' }}>₹{pb.bid.toLocaleString('en-IN')}</strong>
                  </div>
                ))}
              </div>
            </div>

            {/* Questions Feed */}
            <div style={{
              backgroundColor: '#14291d',
              borderRadius: 'var(--radius-md)',
              padding: '1.25rem',
              border: '1px solid rgba(201,150,44,0.2)',
              flex: 1
            }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem', marginBottom: '0.75rem', color: '#c9962c', fontSize: '0.85rem', fontWeight: 700 }}>
                <MessageSquare size={16} /> Stage Q&amp;A Queue
              </div>
              <div style={{ fontSize: '0.8rem', color: 'rgba(242,234,217,0.7)', fontStyle: 'italic' }}>
                "Does the watch include box and papers?" — Handled by Assistant
              </div>
            </div>
          </div>
        </div>
      </div>

      <Footer />
    </div>
  );
};
