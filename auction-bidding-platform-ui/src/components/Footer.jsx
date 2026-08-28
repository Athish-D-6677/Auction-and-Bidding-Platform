import React from 'react';
import { useLocation } from 'react-router-dom';

const BREADCRUMB_MAP = {
  '/': '01 — Home / Featured Live Auctions',
  '/catalog': '02 — Catalog / Live & Upcoming Lots',
  '/lot': '03 — Lot Detail / Live Bidding Room',
  '/live': '04 — Live Auction Room / Video Stream',
  '/my-bids': '05 — Proxy Bidding / My Active Bids',
  '/seller': '06 — Seller Dashboard / Lot Creation Wizard',
  '/auctioneer': '07 — Auctioneer Console / Streaming Control',
  '/admin': '08 — Admin Console / Lot Approvals & Disputes',
  '/checkout': '09 — Winner Payment / Escrow Checkout',
  '/analytics': '10 — Platform Analytics / GMV & Revenue Scorecards'
};

export const Footer = () => {
  const location = useLocation();
  const currentKey = Object.keys(BREADCRUMB_MAP).find(path => location.pathname === path || (path !== '/' && location.pathname.startsWith(path))) || '/';
  const breadcrumbText = BREADCRUMB_MAP[currentKey] || '01 — Home / Featured Live Auctions';

  return (
    <footer style={{
      backgroundColor: '#0f2419',
      borderTop: '1px solid rgba(201, 150, 44, 0.2)',
      padding: '1.25rem 2rem',
      color: '#f2ead9',
      marginTop: 'auto'
    }}>
      <div style={{
        maxWidth: '1400px',
        margin: '0 auto',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'space-between',
        flexWrap: 'wrap',
        gap: '1rem',
        fontSize: '0.8rem'
      }}>
        {/* Small breadcrumb label bottom-left */}
        <div style={{
          display: 'flex',
          alignItems: 'center',
          gap: '0.5rem',
          fontFamily: 'var(--font-mono)',
          color: '#c9962c',
          letterSpacing: '0.05em'
        }}>
          <span style={{
            width: '6px',
            height: '6px',
            backgroundColor: '#c9962c',
            borderRadius: '50%'
          }} />
          <span>{breadcrumbText}</span>
        </div>

        {/* System credit bottom-right */}
        <div style={{
          color: 'rgba(242, 234, 217, 0.6)',
          fontFamily: 'var(--font-sans)',
          letterSpacing: '0.02em'
        }}>
          Auction &amp; Bidding Platform System · UI/UX Concept
        </div>
      </div>
    </footer>
  );
};
