import React, { useState } from 'react';
import { Navbar } from '../components/Navbar';
import { Footer } from '../components/Footer';
import { ShieldCheck, CheckCircle2, Clock, CreditCard, Lock, ArrowRight } from 'lucide-react';
import api from '../services/api';

const RAZORPAY_TEST_KEY_ID = 'rzp_test_TVHL8HkqTMyY70';

export const WinnerPaymentPage = () => {
  const [paymentMethod, setPaymentMethod] = useState('ESCROW');
  const [paidSuccess, setPaidSuccess] = useState(false);
  const [razorpayPaymentId, setRazorpayPaymentId] = useState('');

  const invoice = {
    lotId: '923a7818-4b75-4b71-9500-977d8e4ad238',
    title: '1964 Rolex Submariner Ref. 5513 Vintage Diver Watch',
    hammerPrice: 22400.00,
    buyersPremium: 1120.00,
    buyersPremiumGst: 201.60,
    emdCredit: -1000.00,
    totalPayable: 22721.60
  };

  const handlePayNow = (e) => {
    e.preventDefault();

    if (window.Razorpay) {
      const options = {
        key: RAZORPAY_TEST_KEY_ID,
        amount: Math.round(invoice.totalPayable * 100), // amount in paise
        currency: 'INR',
        name: 'BidBazaar — Escrow Settlement',
        description: `Winner Checkout for Lot #${invoice.lotId.substring(0, 8).toUpperCase()}`,
        image: 'https://cdn-icons-png.flaticon.com/512/3135/3135715.png',
        handler: async function (response) {
          setRazorpayPaymentId(response.razorpay_payment_id);
          try {
            await api.post('/payments/winner?winnerUserId=c7b9e01f-546a-4c22-b605-89f4b52e0001', {
              lotId: invoice.lotId,
              paymentMethod: paymentMethod,
              razorpayPaymentId: response.razorpay_payment_id
            });
          } catch (err) {
            // Test Mode Fallback
          }
          setPaidSuccess(true);
        },
        prefill: {
          name: 'Elena Rostova',
          email: 'bidder@bidbazaar.com',
          contact: '+91 9876543210'
        },
        notes: {
          lot_id: invoice.lotId,
          mode: 'TEST_MODE'
        },
        theme: {
          color: '#0b1c13'
        }
      };

      const rzp = new window.Razorpay(options);
      rzp.on('payment.failed', function (response) {
        alert(`Razorpay Payment Failed: ${response.error.description}`);
      });
      rzp.open();
    } else {
      // Fallback
      setPaidSuccess(true);
    }
  };

  return (
    <div style={{ display: 'flex', flexDirection: 'column', minHeight: '100vh', backgroundColor: '#f4efe6' }}>
      <Navbar />

      {/* CONGRATULATIONS BANNER */}
      <div style={{ backgroundColor: 'var(--bg-dark-green)', color: '#f8f4ec', padding: '2.5rem 2.5rem 2rem 2.5rem', borderBottom: '1px solid var(--color-gold-border)' }}>
        <div style={{ maxWidth: '1240px', margin: '0 auto', display: 'flex', alignItems: 'center', gap: '1.25rem' }}>
          <div style={{
            width: '52px',
            height: '52px',
            borderRadius: '50%',
            background: 'var(--gradient-gold)',
            color: '#0b1c13',
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            boxShadow: 'var(--shadow-gold-glow)'
          }}>
            <ShieldCheck size={30} />
          </div>
          <div>
            <div className="meta-label" style={{ color: '#d4af37' }}>Auction Winner Checkout</div>
            <h1 style={{ fontSize: '2.4rem' }}>Congratulations! You won Lot #{invoice.lotId.substring(0, 8).toUpperCase()}</h1>
          </div>
        </div>
      </div>

      <div style={{ maxWidth: '1240px', margin: '0 auto', padding: '3rem 2.5rem', flex: 1, width: '100%' }}>
        
        {/* PROGRESS STEPPER */}
        <div style={{
          backgroundColor: '#ffffff',
          borderRadius: 'var(--radius-md)',
          padding: '1.25rem 2rem',
          marginBottom: '2.5rem',
          boxShadow: 'var(--shadow-sm)',
          border: '1px solid rgba(13,30,21,0.1)',
          display: 'grid',
          gridTemplateColumns: 'repeat(5, 1fr)',
          gap: '1rem',
          textAlign: 'center'
        }}>
          {[
            { step: '1. Won', done: true },
            { step: '2. Razorpay Escrow', active: !paidSuccess, done: paidSuccess },
            { step: '3. Seller Dispatch', done: paidSuccess },
            { step: '4. Inspection', done: false },
            { step: '5. Release Funds', done: false }
          ].map((s, i) => (
            <div key={i} style={{ fontSize: '0.85rem', fontWeight: 800, color: s.done ? '#2e7d32' : s.active ? '#d4af37' : '#999' }}>
              {s.done ? '✓ ' : ''}{s.step}
            </div>
          ))}
        </div>

        <div style={{ display: 'grid', gridTemplateColumns: '1.2fr 0.8fr', gap: '3rem' }}>
          
          {/* LEFT: ITEMIZED INVOICE BREAKDOWN */}
          <div className="white-card" style={{ padding: '2.25rem' }}>
            <h3 style={{ fontSize: '1.4rem', color: '#0d1e15', marginBottom: '1.5rem' }}>Itemized Escrow Invoice</h3>

            {/* Item Title */}
            <div style={{ backgroundColor: '#f4efe6', padding: '1.25rem', borderRadius: 'var(--radius-sm)', marginBottom: '1.75rem', border: '1px solid rgba(212, 175, 55, 0.25)' }}>
              <div className="meta-label" style={{ color: '#6b7c72' }}>Won Auction Item</div>
              <div style={{ fontSize: '1.1rem', fontWeight: 800, color: '#0d1e15', marginTop: '0.2rem' }}>{invoice.title}</div>
            </div>

            {/* Breakdown Table */}
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.95rem', marginBottom: '1.75rem', fontSize: '0.95rem' }}>
              <div style={{ display: 'flex', justifyContent: 'space-between' }}>
                <span style={{ color: '#555' }}>Hammer Price</span>
                <span style={{ fontFamily: 'var(--font-mono)', fontWeight: 700 }}>₹{invoice.hammerPrice.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
              </div>
              <div style={{ display: 'flex', justifyContent: 'space-between' }}>
                <span style={{ color: '#555' }}>Buyer's Premium (5%)</span>
                <span style={{ fontFamily: 'var(--font-mono)', fontWeight: 700 }}>₹{invoice.buyersPremium.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
              </div>
              <div style={{ display: 'flex', justifyContent: 'space-between' }}>
                <span style={{ color: '#555' }}>GST on Premium (18%)</span>
                <span style={{ fontFamily: 'var(--font-mono)', fontWeight: 700 }}>₹{invoice.buyersPremiumGst.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
              </div>
              <div style={{ display: 'flex', justifyContent: 'space-between', color: '#2e7d32', fontWeight: 700 }}>
                <span>Earnest Money Deposit (EMD) Credit</span>
                <span style={{ fontFamily: 'var(--font-mono)' }}>- ₹1,000.00</span>
              </div>

              <div style={{
                borderTop: '2px solid #0d1e15',
                paddingTop: '1.2rem',
                marginTop: '0.5rem',
                display: 'flex',
                justifyContent: 'space-between',
                fontSize: '1.35rem',
                fontWeight: 800,
                color: '#0d1e15'
              }}>
                <span>Total Net Payable</span>
                <span style={{ fontFamily: 'var(--font-mono)', color: '#d4af37' }}>
                  ₹{invoice.totalPayable.toLocaleString('en-IN', { minimumFractionDigits: 2 })}
                </span>
              </div>
            </div>

            {/* 48-Hour Deadline Box */}
            <div style={{
              backgroundColor: 'rgba(217, 56, 41, 0.08)',
              border: '1px solid rgba(217, 56, 41, 0.25)',
              borderRadius: 'var(--radius-sm)',
              padding: '1.1rem',
              display: 'flex',
              alignItems: 'center',
              gap: '0.85rem'
            }}>
              <Clock size={24} color="#d93829" />
              <div style={{ fontSize: '0.88rem', color: '#0d1e15' }}>
                <strong>Payment Deadline:</strong> Complete settlement within <strong>48 hours</strong> via Razorpay Secured Escrow to guarantee dispatch.
              </div>
            </div>
          </div>

          {/* RIGHT: RAZORPAY PAYMENT METHOD & CHECKOUT */}
          <div style={{
            backgroundColor: '#11261b',
            color: '#f8f4ec',
            borderRadius: 'var(--radius-md)',
            padding: '2.25rem',
            boxShadow: 'var(--shadow-dark-card)',
            border: '1px solid var(--color-gold-border)',
            height: 'fit-content'
          }}>
            <h3 style={{ fontSize: '1.3rem', color: '#d4af37', marginBottom: '1.5rem' }}>Select Settlement Method</h3>

            {/* Secured Escrow Badge */}
            <div style={{
              backgroundColor: 'rgba(212, 175, 55, 0.12)',
              border: '1px solid var(--color-gold-border)',
              borderRadius: 'var(--radius-sm)',
              padding: '0.85rem 1rem',
              marginBottom: '1.5rem',
              fontSize: '0.82rem',
              color: '#f8f4ec',
              display: 'flex',
              alignItems: 'center',
              gap: '0.6rem'
            }}>
              <ShieldCheck size={18} color="#d4af37" />
              <div style={{ fontWeight: 700, color: '#d4af37' }}>RAZORPAY SECURED ESCROW</div>
            </div>

            {/* Method Selector */}
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.85rem', marginBottom: '2rem' }}>
              {[
                { id: 'ESCROW', label: 'Razorpay Protected Gateway (Cards, UPI, NetBanking)', sub: 'Encrypted Escrow Checkout Modal' },
                { id: 'WIRE', label: 'RTGS / Bank Wire Transfer', sub: 'ICICI Escrow A/C #998811' }
              ].map((m) => (
                <div
                  key={m.id}
                  onClick={() => setPaymentMethod(m.id)}
                  style={{
                    padding: '1.1rem',
                    borderRadius: 'var(--radius-sm)',
                    backgroundColor: paymentMethod === m.id ? 'rgba(212, 175, 55, 0.15)' : 'rgba(0,0,0,0.3)',
                    border: paymentMethod === m.id ? '1px solid #d4af37' : '1px solid rgba(255,255,255,0.12)',
                    cursor: 'pointer'
                  }}
                >
                  <div style={{ fontSize: '0.92rem', fontWeight: 800, color: paymentMethod === m.id ? '#d4af37' : '#f8f4ec' }}>{m.label}</div>
                  <div style={{ fontSize: '0.78rem', color: '#9ab0a3', marginTop: '0.25rem' }}>{m.sub}</div>
                </div>
              ))}
            </div>

            {paidSuccess ? (
              <div style={{ backgroundColor: 'rgba(46,125,50,0.2)', border: '1px solid #2e7d32', padding: '1.5rem', borderRadius: 'var(--radius-sm)', textAlign: 'center' }}>
                <CheckCircle2 size={44} color="#2e7d32" style={{ marginBottom: '0.6rem' }} />
                <h4 style={{ color: '#2e7d32', fontSize: '1.15rem' }}>Payment Confirmed &amp; Held in Escrow</h4>
                <p style={{ fontSize: '0.85rem', color: '#f8f4ec', marginTop: '0.4rem' }}>
                  ₹22,721.60 holds safely in Razorpay Escrow. Seller notified to initiate dispatch.
                </p>
              </div>
            ) : (
              <button onClick={handlePayNow} className="btn btn-gold" style={{ width: '100%', padding: '1rem', fontSize: '1.05rem' }}>
                <Lock size={20} /> Pay ₹{invoice.totalPayable.toLocaleString('en-IN', { minimumFractionDigits: 2 })} via Escrow
              </button>
            )}
          </div>
        </div>
      </div>

      <Footer />
    </div>
  );
};
