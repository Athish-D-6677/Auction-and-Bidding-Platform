import React, { useState, useEffect } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { TrendingUp, DollarSign, Users, Award, Percent, AlertTriangle } from 'lucide-react';
import api from '../services/api';

export const AnalyticsDashboardPage = () => {
  const [analytics, setAnalytics] = useState({
    lotSoldPercentage: 88.5,
    totalGmv: 4850000,
    commissionRevenue: 194000,
    activeBiddersCount: 5280,
    disputeRate: 1.2,
    gmvByCategory: {
      'Industrial Machinery': 1850000,
      'Heavy Machinery': 1420000,
      'Horology & Watches': 880000,
      'Commercial Assets': 700000
    },
    lotOutcomeSplit: {
      SOLD: 340,
      ACTIVE: 62,
      UNSOLD: 26
    }
  });

  useEffect(() => {
    api.get('/analytics/platform')
      .then((res) => {
        if (res.data) setAnalytics(res.data);
      })
      .catch(() => {});
  }, []);

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh', backgroundColor: '#f2ead9' }}>
      <Navbar />

      {/* DASHBOARD HEADER */}
      <div style={{ backgroundColor: '#0f2419', color: '#f2ead9', padding: '2rem 2rem 1.5rem 2rem' }}>
        <div style={{ maxWidth: '1400px', margin: '0 auto' }}>
          <div className="meta-label" style={{ color: '#c9962c' }}>Executive Intelligence</div>
          <h1 style={{ fontSize: '2.2rem' }}>Platform GMV &amp; Revenue Analytics</h1>
        </div>
      </div>

      <div style={{ maxWidth: '1400px', margin: '0 auto', padding: '2.5rem 2rem', flex: 1, width: '100%' }}>
        
        {/* TOP 5 KPI CARDS */}
        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(5, 1fr)', gap: '1.25rem', marginBottom: '2.5rem' }}>
          <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
            <div className="meta-label">Lot Sell-Through</div>
            <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.7rem', fontWeight: 800, color: '#27ae60', margin: '0.2rem 0' }}>
              {analytics.lotSoldPercentage}%
            </div>
            <div style={{ fontSize: '0.72rem', color: '#6b7c72' }}>Clearance Target: 85%</div>
          </div>

          <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
            <div className="meta-label">Total Platform GMV</div>
            <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.7rem', fontWeight: 800, color: '#c9962c', margin: '0.2rem 0' }}>
              ₹{(analytics.totalGmv / 1000000).toFixed(2)}M
            </div>
            <div style={{ fontSize: '0.72rem', color: '#27ae60', fontWeight: 600 }}>+24% YoY Growth</div>
          </div>

          <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
            <div className="meta-label">Commission Take</div>
            <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.7rem', fontWeight: 800, color: '#0f2419', margin: '0.2rem 0' }}>
              ₹{(analytics.commissionRevenue / 1000).toFixed(0)}K
            </div>
            <div style={{ fontSize: '0.72rem', color: '#6b7c72' }}>4% Net Commission</div>
          </div>

          <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
            <div className="meta-label">Active Bidders</div>
            <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.7rem', fontWeight: 800, color: '#0f2419', margin: '0.2rem 0' }}>
              {analytics.activeBiddersCount.toLocaleString()}
            </div>
            <div style={{ fontSize: '0.72rem', color: '#27ae60', fontWeight: 600 }}>KYC Verified</div>
          </div>

          <div style={{ backgroundColor: '#fff', padding: '1.25rem', borderRadius: 'var(--radius-md)', border: '1px solid rgba(15,36,25,0.1)', boxShadow: 'var(--shadow-sm)' }}>
            <div className="meta-label">Dispute Rate</div>
            <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.7rem', fontWeight: 800, color: '#27ae60', margin: '0.2rem 0' }}>
              {analytics.disputeRate}%
            </div>
            <div style={{ fontSize: '0.72rem', color: '#27ae60', fontWeight: 600 }}>Industry Low</div>
          </div>
        </div>

        {/* CHARTS GRID */}
        <div style={{ display: 'grid', gridTemplateColumns: '1.2fr 0.8fr', gap: '2.5rem', marginBottom: '2.5rem' }}>
          
          {/* Bar Chart Visualization (GMV by Category) */}
          <div style={{
            backgroundColor: '#fff',
            borderRadius: 'var(--radius-md)',
            padding: '2rem',
            border: '1px solid rgba(15,36,25,0.1)',
            boxShadow: 'var(--shadow-sm)'
          }}>
            <h3 style={{ fontSize: '1.2rem', color: '#0f2419', marginBottom: '1.5rem' }}>Gross Merchandise Value (GMV) by Category</h3>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '1.25rem' }}>
              {Object.entries(analytics.gmvByCategory).map(([cat, val]) => {
                const maxVal = 2000000;
                const widthPct = Math.min(100, Math.max(15, (val / maxVal) * 100));
                return (
                  <div key={cat}>
                    <div style={{ display: 'flex', justifyContent: 'space-between', fontSize: '0.85rem', marginBottom: '0.35rem', fontWeight: 600 }}>
                      <span style={{ color: '#0f2419' }}>{cat}</span>
                      <span style={{ fontFamily: 'var(--font-mono)', color: '#c9962c', fontWeight: 700 }}>₹{val.toLocaleString('en-IN')}</span>
                    </div>
                    <div style={{ height: '12px', backgroundColor: '#f0e8db', borderRadius: '6px', overflow: 'hidden' }}>
                      <div style={{ height: '100%', width: `${widthPct}%`, backgroundColor: '#0f2419', borderRadius: '6px', transition: 'width 1s ease-out' }} />
                    </div>
                  </div>
                );
              })}
            </div>
          </div>

          {/* Lot Outcome Split (Pie / Donut Breakdown) */}
          <div style={{
            backgroundColor: '#fff',
            borderRadius: 'var(--radius-md)',
            padding: '2rem',
            border: '1px solid rgba(15,36,25,0.1)',
            boxShadow: 'var(--shadow-sm)'
          }}>
            <h3 style={{ fontSize: '1.2rem', color: '#0f2419', marginBottom: '1.5rem' }}>Lot Outcome Breakdown</h3>
            <div style={{ display: 'flex', flexDirection: 'column', gap: '1rem', justifyContent: 'center' }}>
              {[
                { label: 'SOLD & HAMMERED', count: analytics.lotOutcomeSplit.SOLD || 340, color: '#27ae60', pct: '79.4%' },
                { label: 'CURRENTLY ACTIVE', count: analytics.lotOutcomeSplit.ACTIVE || 62, color: '#c9962c', pct: '14.5%' },
                { label: 'UNSOLD (PASSED)', count: analytics.lotOutcomeSplit.UNSOLD || 26, color: '#c0392b', pct: '6.1%' }
              ].map((item) => (
                <div key={item.label} style={{
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'space-between',
                  padding: '1rem',
                  backgroundColor: '#f8f5ee',
                  borderRadius: 'var(--radius-sm)',
                  borderLeft: `4px solid ${item.color}`
                }}>
                  <div>
                    <div style={{ fontSize: '0.8rem', fontWeight: 700, color: '#0f2419' }}>{item.label}</div>
                    <div style={{ fontSize: '0.75rem', color: '#6b7c72' }}>{item.count} Total Lots</div>
                  </div>
                  <div style={{ fontFamily: 'var(--font-mono)', fontSize: '1.2rem', fontWeight: 800, color: item.color }}>
                    {item.pct}
                  </div>
                </div>
              ))}
            </div>
          </div>
        </div>

        {/* AUCTIONEER PERFORMANCE SCORECARD TABLE */}
        <div style={{
          backgroundColor: '#fff',
          borderRadius: 'var(--radius-md)',
          padding: '2rem',
          border: '1px solid rgba(15,36,25,0.1)',
          boxShadow: 'var(--shadow-sm)'
        }}>
          <h3 style={{ fontSize: '1.2rem', color: '#0f2419', marginBottom: '1.25rem' }}>Auctioneer Clearance &amp; Performance Scorecard</h3>
          <table style={{ width: '100%', borderCollapse: 'collapse', fontSize: '0.88rem' }}>
            <thead>
              <tr style={{ borderBottom: '2px solid #eee', textAlign: 'left', color: 'var(--color-muted-text)' }}>
                <th style={{ padding: '0.75rem 0.5rem' }}>Auctioneer</th>
                <th style={{ padding: '0.75rem 0.5rem' }}>Lots Hammered</th>
                <th style={{ padding: '0.75rem 0.5rem' }}>Total Clearance GMV</th>
                <th style={{ padding: '0.75rem 0.5rem' }}>Avg Clearance Rate</th>
                <th style={{ padding: '0.75rem 0.5rem' }}>Bidder Rating</th>
              </tr>
            </thead>
            <tbody>
              {[
                { name: 'Captain Marcus Sterling', lots: 184, gmv: 2850000, rate: '94.2%', rating: '4.95 / 5.0' },
                { name: 'Victoria Vance', lots: 112, gmv: 1420000, rate: '91.8%', rating: '4.88 / 5.0' },
                { name: 'Arthur Pendelton', lots: 44, gmv: 580000, rate: '88.5%', rating: '4.80 / 5.0' }
              ].map((row, i) => (
                <tr key={i} style={{ borderBottom: '1px solid #f5f5f5' }}>
                  <td style={{ padding: '0.85rem 0.5rem', fontWeight: 700, color: '#0f2419' }}>{row.name}</td>
                  <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)' }}>{row.lots}</td>
                  <td style={{ padding: '0.85rem 0.5rem', fontFamily: 'var(--font-mono)', fontWeight: 700, color: '#c9962c' }}>
                    ₹{row.gmv.toLocaleString('en-IN')}
                  </td>
                  <td style={{ padding: '0.85rem 0.5rem', color: '#27ae60', fontWeight: 600 }}>{row.rate}</td>
                  <td style={{ padding: '0.85rem 0.5rem', fontWeight: 600 }}>★ {row.rating}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      <Footer />
    </div>
  );
};
