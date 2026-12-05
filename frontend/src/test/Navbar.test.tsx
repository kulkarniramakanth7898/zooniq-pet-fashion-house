import { describe, it, expect } from 'vitest';
import { render, screen } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { CartProvider } from '../context/CartContext';
import { Navbar } from '../components/Navbar';

function renderNav(initialEntry: string) {
  return render(
    <CartProvider>
      <MemoryRouter initialEntries={[initialEntry]}>
        <Navbar />
      </MemoryRouter>
    </CartProvider>
  );
}

describe('Navbar active tab highlighting', () => {
  it('highlights Utsav Ethnic when ethnicOnly=true', () => {
    renderNav('/?ethnicOnly=true');
    const links = screen.getAllByRole('link', { name: /Utsav Ethnic/i });
    expect(links[0].className).toContain('from-maroonRegal');
  });

  it('highlights Bespoke when on /bespoke', () => {
    renderNav('/bespoke');
    const links = screen.getAllByRole('link', { name: /Bespoke/i });
    expect(links[0].className).toContain('from-emeraldRoyal');
  });

  it('highlights Shop Dogs when species=DOG', () => {
    renderNav('/?species=DOG');
    const links = screen.getAllByRole('link', { name: /Shop Dogs/i });
    expect(links[0].className).toContain('from-emeraldRoyal');
  });
});
