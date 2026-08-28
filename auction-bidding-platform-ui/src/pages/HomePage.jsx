import React from 'react';
import { Link } from 'react-router-dom';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { LotCard } from '../components/LotCard';
import { LotImageGraphic } from '../components/LotImageGraphic';
import { Zap, ShieldCheck, Clock, Users, ArrowRight, Gavel, Award, Layers, Lock, FileText } from 'lucide-react';

const FEATURED_LOTS = [
  {
    lotId: '923a7818-4b75-4b71-9500-977d8e4ad238',
    title: '1964 Rolex Submariner Ref. 5513 Vintage Diver Watch',
    categoryId: 'Horology & Watches',
    sellerBusinessName: 'Heritage Horology Vaults',
    auctionType: 'ENGLISH',
    startingBid: 18500,
    currentHighestBid: 22400,
    reservePrice: 25000,
    emdRequired: 1000,
    status: 'ACTIVE'
  },
  {
    lotId: '39876aed-cdfc-48a6-8589-68aca0ee52c1',
    title: '2021 Caterpillar 320 Next Gen Hydraulic Excavator',
    categoryId: 'Heavy Machinery',
    sellerBusinessName: 'Apex Heavy Industries Ltd',
    auctionType: 'RESERVE',
    startingBid: 95000,
    currentHighestBid: 104000,
    reservePrice: 110000,
    emdRequired: 5000,
    status: 'ACTIVE'
  },
  {
    lotId: '80329f87-8ef7-4c18-9160-a6a0fc6f534a',
    title: 'Industrial CNC Laser Cutting System 6kW Fiber',
    categoryId: 'Industrial Machinery',
    sellerBusinessName: 'TechnoFab Precision',
    auctionType: 'DUTCH',
    startingBid: 68000,
    currentHighestBid: 68000,
    reservePrice: 50000,
    emdRequired: 2500,
    status: 'ACTIVE'
  },
  {
    lotId: 'fca8c7c1-668f-45b2-98ab-ee70e94bc5cd',
    title: 'Lot of 500 Modern Ergonomic Task Chairs (Herman Miller Aeron)',
    categoryId: 'Commercial Assets',
    sellerBusinessName: 'Corporate Surplus Liquidation',
    auctionType: 'SEALED',
    startingBid: 45000,
    currentHighestBid: 52000,
    reservePrice: 55000,
    emdRequired: 2000,
    status: 'EXTENDED'
  }
];

export const HomePage = () => {
  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh' }}>
      <Navbar />

      {/* LUXURY HERO SECTION */}
      <section style={{
        background: 'var(--gradient-dark-emerald)',
        color: '#f8f4ec',
        padding: '4.5rem 2.5rem 5.5rem 2.5rem',
        borderBottom: '1px solid var(--color-gold-border)',
        position: 'relative'
      }}>
        <div style={{
          maxWidth: '1440px',
          margin: '0 auto',
          display: 'grid',
          gridTemplateColumns: '1.15fr 0.85fr',
          gap: '3.5rem',
          alignItems: 'center'
        }}>
          {/* Hero Left Content */}
          <div>
            {/* Auction Mechanism Pills */}
            <div style={{ display: 'flex', gap: '0.5rem', flexWrap: 'wrap', marginBottom: '1.5rem' }}>
              {['ENGLISH', 'DUTCH', 'SEALED BID', 'RESERVE PRICE', 'REVERSE RFQ'].map((tag) => (
                <span key={tag} style={{
                  backgroundColor: 'rgba(212, 175, 55, 0.12)',
                  color: '#d4af37',
                  border: '1px solid var(--color-gold-border)',
                  fontSize: '0.72rem',
                  fontWeight: 800,
                  letterSpacing: '0.08em',
                  padding: '0.3rem 0.75rem',
                  borderRadius: 'var(--radius-sm)'
                }}>
                  {tag}
                </span>
              ))}
            </div>

            {/* Headline */}
            <h1 style={{
              fontSize: '3.8rem',
              lineHeight: 1.08,
              marginBottom: '1.4rem',
              color: '#f8f4ec'
            }}>
              Five ways to <span className="gold-gradient-text" style={{ fontStyle: 'italic' }}>win a lot.</span>
            </h1>

            <p style={{
              fontSize: '1.18rem',
              color: '#9ab0a3',
              maxWidth: '620px',
              marginBottom: '2.5rem',
              lineHeight: 1.65
            }}>
              BidBazaar is the premier enterprise bidding platform featuring live auctioneer stage streams, automated 3-minute anti-snipe extensions, confidential proxy bidding, and escrow-backed settlements.
            </p>

            {/* CTA Action Buttons */}
            <div style={{ display: 'flex', gap: '1.25rem', flexWrap: 'wrap', marginBottom: '3.5rem' }}>
              <Link to="/catalog" className="btn btn-gold" style={{ padding: '1rem 2rem', fontSize: '1rem' }}>
                Browse 428 Live Lots <ArrowRight size={18} />
              </Link>
              <Link to="/my-bids" className="btn btn-dark" style={{ padding: '1rem 1.75rem', fontSize: '0.95rem' }}>
                How Proxy Bidding Works
              </Link>
            </div>

            {/* Stat Row */}
            <div style={{
              display: 'grid',
              gridTemplateColumns: 'repeat(3, 1fr)',
              gap: '1.75rem',
              paddingTop: '2.25rem',
              borderTop: '1px solid rgba(248, 244, 236, 0.12)'
            }}>
              <div>
                <div style={{ fontFamily: 'var(--font-mono)', fontSize: '2rem', fontWeight: 800, color: '#d4af37' }}>
                  5,000+
                </div>
                <div style={{ fontSize: '0.75rem', color: '#9ab0a3', textTransform: 'uppercase', letterSpacing: '0.08em', fontWeight: 700 }}>
                  Bidders / Live Room
                </div>
              </div>
              <div>
                <div style={{ fontFamily: 'var(--font-mono)', fontSize: '2rem', fontWeight: 800, color: '#d4af37' }}>
                  &lt; 200ms
                </div>
                <div style={{ fontSize: '0.75rem', color: '#9ab0a3', textTransform: 'uppercase', letterSpacing: '0.08em', fontWeight: 700 }}>
                  Stream Latency
                </div>
              </div>
              <div>
                <div style={{ fontFamily: 'var(--font-mono)', fontSize: '2rem', fontWeight: 800, color: '#d4af37' }}>
                  99.99%
                </div>
                <div style={{ fontSize: '0.75rem', color: '#9ab0a3', textTransform: 'uppercase', letterSpacing: '0.08em', fontWeight: 700 }}>
                  Escrow Uptime
                </div>
              </div>
            </div>
          </div>

          {/* Hero Right Featured Live Stage Card */}
          <div className="glass-card" style={{ padding: '2rem' }}>
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.25rem' }}>
              <span className="badge badge-live">
                <span style={{ width: '6px', height: '6px', backgroundColor: '#fff', borderRadius: '50%', display: 'inline-block' }} />
                FEATURED LIVE STAGE
              </span>
              <div style={{ fontFamily: 'var(--font-mono)', color: '#d93829', fontWeight: 800, fontSize: '0.92rem' }}>
                ENDS IN 03:42:15
              </div>
            </div>

            {/* Graphic Artwork */}
            <div style={{ height: '220px', borderRadius: 'var(--radius-sm)', overflow: 'hidden', marginBottom: '1.4rem' }}>
              <LotImageGraphic categoryId="Horology & Watches" title="1964 Rolex Submariner Ref. 5513 Vintage Diver Watch" />
            </div>

            <h3 style={{ fontSize: '1.4rem', color: '#f8f4ec', marginBottom: '1.1rem' }}>
              1964 Rolex Submariner Ref. 5513 Vintage Diver Watch
            </h3>

            <div style={{
              backgroundColor: 'rgba(0, 0, 0, 0.45)',
              border: '1px solid rgba(212, 175, 55, 0.25)',
              padding: '1rem 1.25rem',
              borderRadius: 'var(--radius-sm)',
              display: 'flex',
              justifyContent: 'space-between',
              alignItems: 'center',
              marginBottom: '1.4rem'
            }}>
              <div>
                <div className="meta-label" style={{ color: '#9ab0a3' }}>Current Price</div>
                <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.65rem', fontWeight: 800, color: '#d4af37' }}>
                  ₹22,400.00
                </div>
              </div>
              <div style={{ textAlign: 'right' }}>
                <div className="meta-label" style={{ color: '#9ab0a3' }}>Reserve Status</div>
                <div style={{ fontSize: '0.88rem', fontWeight: 800, color: '#2e7d32' }}>
                  ✓ RESERVE MET
                </div>
              </div>
            </div>

            <Link to="/live" className="btn btn-gold" style={{ width: '100%', justifyContent: 'center', padding: '0.95rem' }}>
              Enter Live Auction Stage <Zap size={18} />
            </Link>
          </div>
        </div>
      </section>

      {/* 5 AUCTION MECHANISMS EXPLAINER SECTION */}
      <section style={{ backgroundColor: '#11261b', padding: '3.5rem 2.5rem', borderBottom: '1px solid var(--color-gold-border)' }}>
        <div style={{ maxWidth: '1440px', margin: '0 auto' }}>
          <div style={{ textAlign: 'center', marginBottom: '2.5rem' }}>
            <div className="meta-label" style={{ color: '#d4af37' }}>Engine Versatility</div>
            <h2 style={{ fontSize: '2.2rem', color: '#f8f4ec' }}>Supported Bidding Mechanisms</h2>
          </div>

          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(5, 1fr)', gap: '1.25rem' }}>
            {[
              { title: 'English Auction', desc: 'Standard ascending price live clock with anti-snipe extensions.', icon: Gavel },
              { title: 'Dutch Auction', desc: 'Price drops periodically until the first bidder claims the lot.', icon: Clock },
              { title: 'Sealed Bid', desc: 'Confidential sealed bids submitted before deadline for procurement.', icon: Lock },
              { title: 'Reserve Price', desc: 'Lot only hammers if highest bid exceeds seller reserve threshold.', icon: Award },
              { title: 'Reverse RFQ', desc: 'Suppliers bid downwards to win enterprise procurement contracts.', icon: FileText }
            ].map((m, i) => {
              const Icon = m.icon;
              return (
                <div key={i} style={{
                  backgroundColor: 'rgba(255, 255, 255, 0.04)',
                  border: '1px solid rgba(212, 175, 55, 0.2)',
                  padding: '1.4rem 1.1rem',
                  borderRadius: 'var(--radius-sm)',
                  textAlign: 'left'
                }}>
                  <Icon size={26} color="#d4af37" style={{ marginBottom: '0.75rem' }} />
                  <h4 style={{ color: '#f8f4ec', fontSize: '1.05rem', marginBottom: '0.4rem' }}>{m.title}</h4>
                  <p style={{ color: '#9ab0a3', fontSize: '0.82rem', lineHeight: 1.5 }}>{m.desc}</p>
                </div>
              );
            })}
          </div>
        </div>
      </section>

      {/* CREAM SECTION — CLOSING IN THE NEXT HOUR */}
      <section style={{ padding: '4.5rem 2.5rem', backgroundColor: '#f4efe6', flex: 1 }}>
        <div style={{ maxWidth: '1440px', margin: '0 auto' }}>
          <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-end', marginBottom: '2.5rem' }}>
            <div>
              <div className="meta-label" style={{ color: '#d4af37' }}>Urgent Auction Lots</div>
              <h2 style={{ fontSize: '2.4rem', color: '#0d1e15' }}>Closing in the next hour</h2>
            </div>
            <Link to="/catalog" className="btn btn-outline-gold" style={{ color: '#0d1e15', borderColor: '#0d1e15' }}>
              View All 428 Lots
            </Link>
          </div>

          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(310px, 1fr))', gap: '2rem' }}>
            {FEATURED_LOTS.map((lot, idx) => (
              <LotCard key={lot.lotId} lot={lot} index={idx} />
            ))}
          </div>
        </div>
      </section>

      <Footer />
    </div>
  );
};
