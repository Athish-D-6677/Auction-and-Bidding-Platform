import React from 'react';
import { Watch, Truck, Cpu, Armchair, Image, Shield, Zap } from 'lucide-react';

export const LotImageGraphic = ({ categoryId, title }) => {
  const isHorology = title.includes('Rolex') || categoryId?.includes('Horology');
  const isExcavator = title.includes('Caterpillar') || title.includes('Excavator');
  const isCnc = title.includes('CNC') || title.includes('Laser');
  const isChairs = title.includes('Chairs') || title.includes('Herman Miller');
  const isTruck = title.includes('Volvo') || title.includes('Fleet');
  const isArt = title.includes('Painting') || title.includes('Fine Art');

  if (isHorology) {
    return (
      <svg width="100%" height="100%" viewBox="0 0 400 220" preserveAspectRatio="xMidYMid slice" xmlns="http://www.w3.org/2000/svg">
        <defs>
          <linearGradient id="horologyBg" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stopColor="#1a2e22" />
            <stop offset="100%" stopColor="#0b1a11" />
          </linearGradient>
          <linearGradient id="goldDial" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stopColor="#f3e5ab" />
            <stop offset="50%" stopColor="#d4af37" />
            <stop offset="100%" stopColor="#aa8624" />
          </linearGradient>
        </defs>
        <rect width="400" height="220" fill="url(#horologyBg)" />
        <circle cx="200" cy="110" r="75" fill="none" stroke="url(#goldDial)" strokeWidth="6" opacity="0.9" />
        <circle cx="200" cy="110" r="62" fill="#0b1710" stroke="url(#goldDial)" strokeWidth="2" />
        {/* Dial Hour Markers */}
        <circle cx="200" cy="58" r="4" fill="#f3e5ab" />
        <circle cx="200" cy="162" r="4" fill="#f3e5ab" />
        <circle cx="148" cy="110" r="4" fill="#f3e5ab" />
        <circle cx="252" cy="110" r="4" fill="#f3e5ab" />
        {/* Watch Hands */}
        <line x1="200" y1="110" x2="200" y2="72" stroke="#f3e5ab" strokeWidth="4" strokeLinecap="round" />
        <line x1="200" y1="110" x2="235" y2="110" stroke="#f3e5ab" strokeWidth="3" strokeLinecap="round" />
        <line x1="200" y1="110" x2="175" y2="135" stroke="#d93829" strokeWidth="1.5" strokeLinecap="round" />
        <circle cx="200" cy="110" r="5" fill="url(#goldDial)" />
        <text x="200" y="92" fill="#d4af37" fontSize="10" fontFamily="sans-serif" textAnchor="middle" letterSpacing="1">SUBMARINER</text>
        <text x="200" y="132" fill="#9ab0a3" fontSize="8" fontFamily="sans-serif" textAnchor="middle">1000ft = 300m</text>
      </svg>
    );
  }

  if (isExcavator) {
    return (
      <svg width="100%" height="100%" viewBox="0 0 400 220" preserveAspectRatio="xMidYMid slice" xmlns="http://www.w3.org/2000/svg">
        <defs>
          <linearGradient id="heavyBg" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stopColor="#252419" />
            <stop offset="100%" stopColor="#12120b" />
          </linearGradient>
          <linearGradient id="catYellow" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stopColor="#ffcc00" />
            <stop offset="100%" stopColor="#d49e00" />
          </linearGradient>
        </defs>
        <rect width="400" height="220" fill="url(#heavyBg)" />
        {/* Crawler Tracks */}
        <rect x="90" y="150" width="220" height="35" rx="10" fill="#1c1c1c" stroke="#d49e00" strokeWidth="2" />
        <circle cx="110" cy="167" r="10" fill="#333" />
        <circle cx="150" cy="167" r="10" fill="#333" />
        <circle cx="190" cy="167" r="10" fill="#333" />
        <circle cx="230" cy="167" r="10" fill="#333" />
        <circle cx="270" cy="167" r="10" fill="#333" />
        {/* Body & Cabin */}
        <rect x="110" y="100" width="120" height="50" rx="5" fill="url(#catYellow)" />
        <rect x="120" y="70" width="55" height="40" rx="3" fill="#1f2c38" stroke="#ffcc00" strokeWidth="2" />
        {/* Boom Arm */}
        <path d="M 210 110 L 280 60 L 320 110 L 335 125" stroke="url(#catYellow)" strokeWidth="12" strokeLinecap="round" fill="none" />
        {/* Bucket */}
        <path d="M 330 120 L 350 140 L 330 155 Z" fill="#222" stroke="#ffcc00" strokeWidth="2" />
        <text x="170" y="130" fill="#111" fontSize="14" fontWeight="bold" fontFamily="sans-serif">CAT 320</text>
      </svg>
    );
  }

  if (isCnc) {
    return (
      <svg width="100%" height="100%" viewBox="0 0 400 220" preserveAspectRatio="xMidYMid slice" xmlns="http://www.w3.org/2000/svg">
        <defs>
          <linearGradient id="cncBg" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stopColor="#14222e" />
            <stop offset="100%" stopColor="#081017" />
          </linearGradient>
        </defs>
        <rect width="400" height="220" fill="url(#cncBg)" />
        {/* Laser Grid */}
        <line x1="50" y1="170" x2="350" y2="170" stroke="#2c4d6b" strokeWidth="4" />
        <rect x="80" y="80" width="240" height="80" fill="#1a2d3e" stroke="#4a90e2" strokeWidth="2" rx="4" />
        {/* Laser Beam */}
        <line x1="200" y1="40" x2="200" y2="130" stroke="#d93829" strokeWidth="3" />
        <circle cx="200" cy="130" r="12" fill="rgba(217,56,41,0.3)" />
        <circle cx="200" cy="130" r="4" fill="#ffffff" />
        <text x="200" y="65" fill="#4a90e2" fontSize="12" fontFamily="monospace" textAnchor="middle" fontWeight="bold">6kW FIBER LASER</text>
      </svg>
    );
  }

  if (isChairs) {
    return (
      <svg width="100%" height="100%" viewBox="0 0 400 220" preserveAspectRatio="xMidYMid slice" xmlns="http://www.w3.org/2000/svg">
        <defs>
          <linearGradient id="chairBg" x1="0%" y1="0%" x2="100%" y2="100%">
            <stop offset="0%" stopColor="#2b231d" />
            <stop offset="100%" stopColor="#17120e" />
          </linearGradient>
        </defs>
        <rect width="400" height="220" fill="url(#chairBg)" />
        <circle cx="200" cy="110" r="60" fill="none" stroke="#d4af37" strokeWidth="1" strokeDasharray="4 4" />
        <path d="M 175 60 C 175 60, 200 50, 225 60 L 220 120 C 220 120, 200 125, 180 120 Z" fill="#222" stroke="#d4af37" strokeWidth="2" />
        <rect x="165" y="120" width="70" height="20" rx="5" fill="#333" stroke="#d4af37" strokeWidth="1.5" />
        <line x1="200" y1="140" x2="200" y2="175" stroke="#888" strokeWidth="6" />
        <line x1="160" y1="180" x2="240" y2="180" stroke="#888" strokeWidth="4" />
        <text x="200" y="200" fill="#d4af37" fontSize="11" fontFamily="sans-serif" textAnchor="middle" letterSpacing="1">HERMAN MILLER AERON</text>
      </svg>
    );
  }

  // Generic Luxury Asset SVG
  return (
    <svg width="100%" height="100%" viewBox="0 0 400 220" preserveAspectRatio="xMidYMid slice" xmlns="http://www.w3.org/2000/svg">
      <defs>
        <linearGradient id="genBg" x1="0%" y1="0%" x2="100%" y2="100%">
          <stop offset="0%" stopColor="#172b20" />
          <stop offset="100%" stopColor="#0b1710" />
        </linearGradient>
      </defs>
      <rect width="400" height="220" fill="url(#genBg)" />
      <circle cx="200" cy="100" r="45" fill="none" stroke="#d4af37" strokeWidth="2" opacity="0.5" />
      <polygon points="200,65 235,125 165,125" fill="none" stroke="#d4af37" strokeWidth="2" />
      <text x="200" y="160" fill="#d4af37" fontSize="12" fontFamily="sans-serif" textAnchor="middle" letterSpacing="1">{categoryId || 'LUXURY ASSET'}</text>
    </svg>
  );
};
