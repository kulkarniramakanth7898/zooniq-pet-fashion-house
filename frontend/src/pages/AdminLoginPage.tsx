import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { ShieldCheck } from 'lucide-react';
import { apiFetch, setAccessToken } from '../api/client';
import { UserInfo } from '../types';

export function AdminLoginPage() {
  const navigate = useNavigate();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState<string | null>(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError(null);
    setLoading(true);
    try {
      const res = await apiFetch<{ accessToken: string; user: UserInfo }>('/api/auth/login', {
        method: 'POST',
        body: JSON.stringify({ email, password }),
      });
      if (res.user.role !== 'ROLE_ADMIN') {
        throw new Error('Admin access required.');
      }
      setAccessToken(res.accessToken);
      navigate('/admin');
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Login failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <main className="min-h-[75vh] flex items-center justify-center px-4">
      <form
        onSubmit={handleSubmit}
        className="w-full max-w-md bg-champagne/70 border border-goldBurnished/40 rounded-3xl p-8 space-y-5 shadow-lg"
      >
        <div className="flex items-center gap-2 text-emeraldRoyal">
          <ShieldCheck className="w-6 h-6" />
          <h1 className="font-serif text-2xl font-bold">ZOONIQ Admin Atelier</h1>
        </div>
        <p className="text-xs text-espresso/75">
          Sign in with your administrator credentials to manage inventory, bespoke tickets, and orders.
        </p>

        {error && (
          <div className="p-3 rounded-xl bg-maroonRegal/10 border border-maroonRegal/30 text-maroonRegal text-xs">
            {error}
          </div>
        )}

        <input
          type="email"
          required
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          placeholder="Admin Email"
          className="w-full px-4 py-2.5 rounded-xl bg-ivory border border-goldBurnished/30 text-sm"
        />
        <input
          type="password"
          required
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          placeholder="Password"
          className="w-full px-4 py-2.5 rounded-xl bg-ivory border border-goldBurnished/30 text-sm"
        />

        <button
          type="submit"
          disabled={loading}
          className="w-full py-3 rounded-xl bg-emeraldRoyal text-ivory font-semibold text-sm hover:bg-emeraldRoyal/90 disabled:opacity-50"
        >
          {loading ? 'Signing in...' : 'Sign In to Atelier'}
        </button>
      </form>
    </main>
  );
}
