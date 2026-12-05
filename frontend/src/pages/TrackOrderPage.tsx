import { useState } from 'react';
import { Search, PackageCheck, Scissors } from 'lucide-react';
import { apiFetch } from '../api/client';
import { CustomOrderDto, OrderDto } from '../types';

const STANDARD_STEPS = ['PLACED', 'CONFIRMED', 'PACKED', 'SHIPPED', 'DELIVERED'];
const BESPOKE_STEPS = ['PENDING_REVIEW', 'FABRIC_CUTTING', 'EMBROIDERY', 'STITCHING', 'READY_TO_SHIP'];

export function TrackOrderPage() {
  const [mode, setMode] = useState<'STANDARD' | 'BESPOKE'>('STANDARD');
  const [code, setCode] = useState('');
  const [phone, setPhone] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [order, setOrder] = useState<OrderDto | null>(null);
  const [customOrder, setCustomOrder] = useState<CustomOrderDto | null>(null);
  const [loading, setLoading] = useState(false);

  const handleTrack = async (e: React.FormEvent) => {
    e.preventDefault();
    setError(null);
    setOrder(null);
    setCustomOrder(null);
    setLoading(true);
    try {
      if (mode === 'STANDARD') {
        const res = await apiFetch<OrderDto>(
          `/api/orders/track?orderNumber=${encodeURIComponent(code)}&phone=${encodeURIComponent(phone)}`
        );
        setOrder(res);
      } else {
        const res = await apiFetch<CustomOrderDto>(
          `/api/custom-orders/track?ticketNumber=${encodeURIComponent(code)}&phone=${encodeURIComponent(phone)}`
        );
        setCustomOrder(res);
      }
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Order not found');
    } finally {
      setLoading(false);
    }
  };

  return (
    <main className="max-w-3xl mx-auto px-4 sm:px-6 lg:px-8 py-12 space-y-8">
      <div className="text-center space-y-2">
        <h1 className="font-serif text-3xl md:text-4xl font-bold text-emeraldRoyal">
          Track Your Atelier Order
        </h1>
        <p className="text-sm text-espresso/75">
          Check live stitching milestones or shipping status with your order/ticket number and phone.
        </p>
      </div>

      <div className="flex justify-center">
        <div className="inline-flex rounded-full bg-champagne p-1 border border-goldBurnished/30">
          <button
            type="button"
            onClick={() => setMode('STANDARD')}
            className={`px-4 py-1.5 rounded-full text-xs font-semibold ${
              mode === 'STANDARD' ? 'bg-emeraldRoyal text-ivory' : 'text-espresso/70'
            }`}
          >
            Standard Order (ZNQ-YYYY-XXXX)
          </button>
          <button
            type="button"
            onClick={() => setMode('BESPOKE')}
            className={`px-4 py-1.5 rounded-full text-xs font-semibold ${
              mode === 'BESPOKE' ? 'bg-maroonRegal text-ivory' : 'text-espresso/70'
            }`}
          >
            Bespoke Ticket (ZNQ-BSP-...)
          </button>
        </div>
      </div>

      <form
        onSubmit={handleTrack}
        className="bg-champagne/60 border border-goldBurnished/30 rounded-2xl p-6 grid grid-cols-1 sm:grid-cols-3 gap-3"
      >
        <input
          required
          value={code}
          onChange={(e) => setCode(e.target.value)}
          placeholder={mode === 'STANDARD' ? 'ZNQ-2026-1234' : 'ZNQ-BSP-2026-1234'}
          className="px-3.5 py-2.5 rounded-xl bg-ivory border border-goldBurnished/30 text-sm"
        />
        <input
          required
          value={phone}
          onChange={(e) => setPhone(e.target.value)}
          placeholder="Phone Number"
          className="px-3.5 py-2.5 rounded-xl bg-ivory border border-goldBurnished/30 text-sm"
        />
        <button
          type="submit"
          disabled={loading}
          className="px-5 py-2.5 rounded-xl bg-emeraldRoyal text-ivory text-sm font-semibold inline-flex items-center justify-center gap-2"
        >
          <Search className="w-4 h-4" />
          {loading ? 'Searching...' : 'Track'}
        </button>
      </form>

      {error && (
        <div className="p-4 rounded-xl bg-maroonRegal/10 border border-maroonRegal/30 text-maroonRegal text-sm text-center">
          {error}
        </div>
      )}

      {order && (
        <div className="bg-champagne/60 border border-goldBurnished/40 rounded-3xl p-6 space-y-6">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2 text-emeraldRoyal">
              <PackageCheck className="w-5 h-5" />
              <h2 className="font-serif text-xl font-bold">{order.orderNumber}</h2>
            </div>
            <span className="px-3 py-1 rounded-full bg-emeraldRoyal text-ivory text-xs font-semibold">
              {order.orderStatus}
            </span>
          </div>

          <div className="grid grid-cols-5 gap-2">
            {STANDARD_STEPS.map((step, idx) => {
              const activeIdx = STANDARD_STEPS.indexOf(order.orderStatus);
              const done = activeIdx >= idx;
              return (
                <div
                  key={step}
                  className={`p-2 rounded-xl text-center text-[10px] font-bold ${
                    done ? 'bg-emeraldRoyal text-ivory' : 'bg-ivory text-espresso/40 border border-goldBurnished/20'
                  }`}
                >
                  {step}
                </div>
              );
            })}
          </div>

          <div className="text-sm space-y-1">
            <p><strong>Customer:</strong> {order.customerName} · {order.city}</p>
            <p><strong>Total:</strong> ₹{order.totalInr.toLocaleString('en-IN')} ({order.paymentStatus})</p>
          </div>
        </div>
      )}

      {customOrder && (
        <div className="bg-champagne/60 border border-goldBurnished/40 rounded-3xl p-6 space-y-6">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2 text-maroonRegal">
              <Scissors className="w-5 h-5" />
              <h2 className="font-serif text-xl font-bold">{customOrder.ticketNumber}</h2>
            </div>
            <span className="px-3 py-1 rounded-full bg-maroonRegal text-ivory text-xs font-semibold">
              {customOrder.stitchingStatus}
            </span>
          </div>

          <div className="grid grid-cols-5 gap-2">
            {BESPOKE_STEPS.map((step, idx) => {
              const activeIdx = BESPOKE_STEPS.indexOf(customOrder.stitchingStatus);
              const done = activeIdx >= idx;
              return (
                <div
                  key={step}
                  className={`p-2 rounded-xl text-center text-[10px] font-bold ${
                    done ? 'bg-maroonRegal text-ivory' : 'bg-ivory text-espresso/40 border border-goldBurnished/20'
                  }`}
                >
                  {step.replace('_', ' ')}
                </div>
              );
            })}
          </div>

          <div className="text-sm space-y-1">
            <p><strong>Pet:</strong> {customOrder.petName} ({customOrder.breed})</p>
            <p><strong>Garment:</strong> {customOrder.clothStyleName} · {customOrder.fabricColorPreference}</p>
            {customOrder.tailorNotes && (
              <p><strong>Atelier Tailor Notes:</strong> {customOrder.tailorNotes}</p>
            )}
          </div>
        </div>
      )}
    </main>
  );
}
