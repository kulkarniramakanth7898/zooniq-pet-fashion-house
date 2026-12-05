import { describe, it, expect, vi } from 'vitest';
import { apiFetch } from '../api/client';

describe('apiFetch', () => {
  it('handles 204 No Content and empty 200 OK responses without JSON parse error', async () => {
    vi.stubGlobal(
      'fetch',
      vi.fn().mockResolvedValueOnce(new Response(null, { status: 204 }))
    );
    const res204 = await apiFetch<void>('/api/auth/logout', { method: 'POST' });
    expect(res204).toBeUndefined();

    vi.stubGlobal(
      'fetch',
      vi.fn().mockResolvedValueOnce(new Response('', { status: 200 }))
    );
    const resEmpty200 = await apiFetch<void>('/api/auth/logout', { method: 'POST' });
    expect(resEmpty200).toBeUndefined();
  });

  it('throws ProblemDetail detail message on error responses', async () => {
    vi.stubGlobal(
      'fetch',
      vi.fn().mockResolvedValueOnce(
        new Response(JSON.stringify({ title: 'Conflict', detail: 'Insufficient stock' }), {
          status: 409,
          headers: { 'Content-Type': 'application/problem+json' },
        })
      )
    );

    await expect(apiFetch('/api/orders', { method: 'POST' })).rejects.toThrow('Insufficient stock');
  });
});
