import React from 'react';
import { Link } from 'react-router-dom';
import { Bookmark, Clock, Gavel, ShieldCheck, ArrowUpRight } from 'lucide-react';
import { useWatchlist } from '../context/WatchlistContext';
import { LotImageGraphic } from './LotImageGraphic';

export const LotCard = ({ lot, index = 0 }) => {
  const { isWatchlisted, toggleWatchlist } = useWatchlist();
  const watchlisted = isWatchlisted(lot.lotId);

  return (
    <div className="white-card" style={{
      display: 'flex',
      flexDirection: 'column',
      overflow: 'hidden',
      position: 'relative'
    }}>
      {/* High-Resolution Graphic Stage */}
      <div style={{
        height: '210px',
        position: 'relative',
        backgroundColor: '#0b1c13',
        overflow: 'hidden'
      }}>
        <LotImageGraphic categoryId={lot.categoryId} title={lot.title} />

        {/* Lot ID Badge */}
        <div style={{
          position: 'absolute',
          top: '14px',
          left: '14px',
          backgroundColor: 'rgba(11, 28, 19, 0.85)',
          backdropFilter: 'blur(8px)',
          color: '#f8f4ec',
          fontFamily: 'var(--font-mono)',
          fontSize: '0.72rem',
          fontWeight: 700,
          padding: '0.25rem 0.6rem',
          borderRadius: '4px',
          border: '1px solid rgba(212, 175, 55, 0.3)',
          letterSpacing: '0.05em'
        }}>
          LOT #{lot.lotId ? lot.lotId.substring(0, 8).toUpperCase() : '001'}
        </div>

        {/* Status Badge */}
        <div style={{
          position: 'absolute',
          top: '14px',
          right: '14px'
        }}>
          {lot.status === 'EXTENDED' ? (
            <span className="badge badge-extended">EXTENDED (+3M)</span>
          ) : lot.status === 'CLOSED' || lot.status === 'SOLD' ? (
            <span className="badge badge-closed">CLOSED</span>
          ) : (
            <span className="badge badge-live">
              <span style={{ width: '6px', height: '6px', backgroundColor: '#fff', borderRadius: '50%', display: 'inline-block' }} />
              LIVE
            </span>
          )}
        </div>

        {/* Watchlist Toggle Button */}
        <button
          onClick={(e) => {
            e.preventDefault();
            toggleWatchlist(lot.lotId);
          }}
          style={{
            position: 'absolute',
            bottom: '14px',
            right: '14px',
            width: '36px',
            height: '36px',
            borderRadius: '50%',
            backgroundColor: 'rgba(255, 255, 255, 0.95)',
            backdropFilter: 'blur(4px)',
            border: 'none',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            cursor: 'pointer',
            boxShadow: '0 4px 12px rgba(0,0,0,0.2)',
            transition: 'var(--transition-fast)'
          }}
        >
          <Bookmark size={17} color={watchlisted ? '#d4af37' : '#6b7c72'} fill={watchlisted ? '#d4af37' : 'none'} />
        </button>
      </div>

      {/* Card Content Body */}
      <div style={{ padding: '1.4rem', display: 'flex', flexDirection: 'column', flex: 1, gap: '0.85rem' }}>
        
        {/* Category & Seller info */}
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
          <span className="meta-label" style={{ color: '#d4af37' }}>{lot.categoryId || 'General Lot'}</span>
          <span style={{ fontSize: '0.75rem', color: '#6b7c72', fontWeight: 600 }}>{lot.sellerBusinessName || 'Apex Heavy Industries'}</span>
        </div>

        <Link to={`/lot/${lot.lotId || 'demo'}`} style={{ textDecoration: 'none', color: 'var(--color-dark-text)' }}>
          <h3 style={{
            fontSize: '1.1rem',
            lineHeight: 1.4,
            display: '-webkit-box',
            WebkitLineClamp: 2,
            WebkitBoxOrient: 'vertical',
            overflow: 'hidden',
            height: '3em',
            color: '#0d1e15'
          }}>
            {lot.title}
          </h3>
        </Link>

        {/* Price & Auction Type Panel */}
        <div style={{
          backgroundColor: '#f4efe6',
          padding: '0.9rem 1.1rem',
          borderRadius: 'var(--radius-sm)',
          border: '1px solid rgba(212, 175, 55, 0.2)',
          display: 'flex',
          justifyContent: 'space-between',
          alignItems: 'center',
          marginTop: 'auto'
        }}>
          <div>
            <div className="meta-label" style={{ fontSize: '0.68rem', color: '#6b7c72' }}>Current Highest Bid</div>
            <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.35rem', fontWeight: 800, color: '#0d1e15' }}>
              ₹{Number(lot.currentHighestBid || lot.startingBid || 10000).toLocaleString('en-IN')}
            </div>
          </div>
          <div style={{ textAlign: 'right' }}>
            <div className="meta-label" style={{ fontSize: '0.68rem', color: '#6b7c72' }}>Auction Type</div>
            <div style={{ fontSize: '0.82rem', fontWeight: 800, color: '#d4af37' }}>
              {lot.auctionType || 'ENGLISH'}
            </div>
          </div>
        </div>

        {/* EMD & Timer Row */}
        <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', fontSize: '0.82rem' }}>
          <div style={{ display: 'flex', alignItems: 'center', gap: '0.4rem', color: '#d93829', fontWeight: 700, fontFamily: 'var(--font-mono)' }}>
            <Clock size={15} />
            <span>04h 12m 35s</span>
          </div>
          <div style={{ color: '#6b7c72' }}>
            EMD: <strong style={{ color: '#0d1e15' }}>₹{lot.emdRequired || 500}</strong>
          </div>
        </div>

        {/* CTA Button */}
        <Link to={`/lot/${lot.lotId || 'demo'}`} className="btn btn-gold" style={{ width: '100%', marginTop: '0.35rem', fontSize: '0.88rem' }}>
          <Gavel size={16} /> Place Bid &amp; Join Auction
        </Link>
      </div>
    </div>
  );
};
