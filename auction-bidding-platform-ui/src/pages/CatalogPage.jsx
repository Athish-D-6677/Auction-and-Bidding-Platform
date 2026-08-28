import React, { useState, useEffect } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { LotCard } from '../components/LotCard';
import { useWatchlist } from '../context/WatchlistContext';
import api from '../services/api';
import { Filter, SlidersHorizontal, CreditCard, Bookmark, Search, RefreshCw } from 'lucide-react';

const MOCK_CATALOG = [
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
  },
  {
    lotId: '5511aa22-bb33-44cc-55dd-667788990011',
    title: 'Commercial Fleet 2022 Volvo FH16 Heavy Haulage Truck',
    categoryId: 'Fleet Vehicles',
    sellerBusinessName: 'TransGlobal Freight Corp',
    auctionType: 'ENGLISH',
    startingBid: 82000,
    currentHighestBid: 91500,
    reservePrice: 90000,
    emdRequired: 4000,
    status: 'ACTIVE'
  },
  {
    lotId: '6622bb33-cc44-55dd-66ee-778899001122',
    title: 'Original Oil Painting on Canvas (19th Century European School)',
    categoryId: 'Fine Art & Antiques',
    sellerBusinessName: 'Sotheby & Fine Assets',
    auctionType: 'RESERVE',
    startingBid: 12000,
    currentHighestBid: 14500,
    reservePrice: 18000,
    emdRequired: 800,
    status: 'ACTIVE'
  }
];

export const CatalogPage = () => {
  const { watchlistCount, emdBalance } = useWatchlist();
  const [lots, setLots] = useState(MOCK_CATALOG);
  const [selectedType, setSelectedType] = useState('ALL');
  const [maxPrice, setMaxPrice] = useState(150000);
  const [requireEmd, setRequireEmd] = useState(false);
  const [searchQuery, setSearchQuery] = useState('');

  useEffect(() => {
    api.get('/lots')
      .then((res) => {
        if (res.data && res.data.length > 0) {
          setLots(res.data);
        }
      })
      .catch(() => {});
  }, []);

  const filteredLots = lots.filter((lot) => {
    if (selectedType !== 'ALL' && lot.auctionType !== selectedType) return false;
    if (Number(lot.currentHighestBid || lot.startingBid) > maxPrice) return false;
    if (requireEmd && (!lot.emdRequired || lot.emdRequired === 0)) return false;
    if (searchQuery && !lot.title.toLowerCase().includes(searchQuery.toLowerCase())) return false;
    return true;
  });

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh' }}>
      <Navbar />

      {/* CATALOG HEADER BAR */}
      <div style={{ backgroundColor: 'var(--bg-dark-green)', color: '#f8f4ec', padding: '2.5rem 2.5rem 2rem 2.5rem', borderBottom: '1px solid var(--color-gold-border)' }}>
        <div style={{
          maxWidth: '1440px',
          margin: '0 auto',
          display: 'flex',
          justifyContent: 'space-between',
          alignItems: 'center',
          flexWrap: 'wrap',
          gap: '1.25rem'
        }}>
          <div>
            <div className="meta-label" style={{ color: '#d4af37' }}>Public Bidding Marketplace</div>
            <h1 style={{ fontSize: '2.4rem' }}>Auction Catalog ({filteredLots.length} Active Lots)</h1>
          </div>

          {/* Top Right Action & Balance Bar */}
          <div style={{ display: 'flex', alignItems: 'center', gap: '1.25rem' }}>
            <div style={{
              backgroundColor: 'rgba(255, 255, 255, 0.08)',
              padding: '0.65rem 1.2rem',
              borderRadius: 'var(--radius-sm)',
              border: '1px solid rgba(255, 255, 255, 0.15)',
              display: 'flex',
              alignItems: 'center',
              gap: '0.6rem',
              fontSize: '0.88rem'
            }}>
              <Bookmark size={17} color="#d4af37" />
              <span>Watchlist: <strong style={{ color: '#d4af37' }}>{watchlistCount} Items</strong></span>
            </div>

            <button className="btn btn-gold">
              <CreditCard size={18} />
              EMD Balance: ₹{emdBalance.toLocaleString('en-IN', { minimumFractionDigits: 2 })}
            </button>
          </div>
        </div>
      </div>

      {/* MAIN CATALOG CONTENT */}
      <div style={{ maxWidth: '1440px', margin: '0 auto', padding: '3rem 2.5rem', flex: 1, width: '100%' }}>
        <div style={{ display: 'grid', gridTemplateColumns: '300px 1fr', gap: '3rem' }}>
          
          {/* LEFT SIDEBAR FILTERS */}
          <aside style={{
            backgroundColor: '#ffffff',
            borderRadius: 'var(--radius-md)',
            padding: '1.75rem',
            border: '1px solid rgba(13, 30, 21, 0.1)',
            boxShadow: 'var(--shadow-md)',
            height: 'fit-content'
          }}>
            <div style={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: '1.75rem', borderBottom: '1px solid #eae3d5', paddingBottom: '0.85rem' }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '0.6rem' }}>
                <Filter size={19} color="#0d1e15" />
                <h3 style={{ fontSize: '1.15rem', color: '#0d1e15' }}>Filter Marketplace</h3>
              </div>
              <button
                onClick={() => {
                  setSelectedType('ALL');
                  setMaxPrice(150000);
                  setRequireEmd(false);
                  setSearchQuery('');
                }}
                style={{ background: 'none', border: 'none', color: '#d4af37', fontSize: '0.78rem', fontWeight: 700, cursor: 'pointer', display: 'flex', alignItems: 'center', gap: '0.2rem' }}
              >
                <RefreshCw size={12} /> Reset
              </button>
            </div>

            {/* Keyword Search */}
            <div className="form-group">
              <label>Search Inventory</label>
              <div style={{ position: 'relative' }}>
                <input
                  type="text"
                  className="input-field"
                  placeholder="Rolex, Excavator, CNC..."
                  value={searchQuery}
                  onChange={(e) => setSearchQuery(e.target.value)}
                  style={{ width: '100%', paddingRight: '2.5rem' }}
                />
                <Search size={17} color="#6b7c72" style={{ position: 'absolute', right: '12px', top: '13px' }} />
              </div>
            </div>

            {/* Auction Type Radio Filter */}
            <div className="form-group" style={{ marginTop: '1.25rem' }}>
              <label>Auction Mechanism</label>
              {['ALL', 'ENGLISH', 'DUTCH', 'SEALED', 'RESERVE'].map((type) => (
                <label key={type} style={{
                  display: 'flex',
                  alignItems: 'center',
                  gap: '0.6rem',
                  fontSize: '0.88rem',
                  fontWeight: selectedType === type ? 700 : 500,
                  cursor: 'pointer',
                  padding: '0.4rem 0.6rem',
                  borderRadius: '4px',
                  backgroundColor: selectedType === type ? 'rgba(212, 175, 55, 0.12)' : 'transparent',
                  color: selectedType === type ? '#d4af37' : '#0d1e15',
                  margin: '0.15rem 0'
                }}>
                  <input
                    type="radio"
                    name="auctionType"
                    checked={selectedType === type}
                    onChange={() => setSelectedType(type)}
                    accentColor="#d4af37"
                  />
                  {type}
                </label>
              ))}
            </div>

            {/* Price Slider */}
            <div className="form-group" style={{ marginTop: '1.5rem' }}>
              <label style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                <span>Max Price Threshold</span>
                <span style={{ color: '#d4af37', fontFamily: 'var(--font-mono)', fontWeight: 800 }}>₹{maxPrice.toLocaleString('en-IN')}</span>
              </label>
              <input
                type="range"
                min="10000"
                max="200000"
                step="5000"
                value={maxPrice}
                onChange={(e) => setMaxPrice(Number(e.target.value))}
                style={{ width: '100%', accentColor: '#d4af37', marginTop: '0.4rem' }}
              />
            </div>

            {/* EMD Checkbox */}
            <div className="form-group" style={{ marginTop: '1.5rem' }}>
              <label style={{ display: 'flex', alignItems: 'center', gap: '0.6rem', cursor: 'pointer', textTransform: 'none', fontSize: '0.88rem', color: '#0d1e15', fontWeight: 600 }}>
                <input
                  type="checkbox"
                  checked={requireEmd}
                  onChange={(e) => setRequireEmd(e.target.checked)}
                  accentColor="#d4af37"
                />
                Require EMD Qualification
              </label>
            </div>
          </aside>

          {/* RIGHT LOTS GRID */}
          <main>
            {filteredLots.length === 0 ? (
              <div style={{
                textAlign: 'center',
                padding: '5rem 2rem',
                backgroundColor: '#ffffff',
                borderRadius: 'var(--radius-md)',
                color: 'var(--color-muted-text)',
                boxShadow: 'var(--shadow-sm)'
              }}>
                <h3 style={{ fontSize: '1.3rem', color: '#0d1e15' }}>No auction lots matched your selected criteria.</h3>
                <p style={{ marginTop: '0.5rem' }}>Try expanding max price or clearing search filters.</p>
              </div>
            ) : (
              <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(300px, 1fr))', gap: '2rem' }}>
                {filteredLots.map((lot, idx) => (
                  <LotCard key={lot.lotId} lot={lot} index={idx} />
                ))}
              </div>
            )}
          </main>
        </div>
      </div>

      <Footer />
    </div>
  );
};
