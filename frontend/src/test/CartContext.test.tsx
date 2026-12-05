import { describe, it, expect } from 'vitest';
import { render, screen, fireEvent } from '@testing-library/react';
import { CartProvider, useCart } from '../context/CartContext';

function CartHarness() {
  const { items, totalInr, itemCount, addItem, updateQty, removeItem, clearCart } = useCart();
  return (
    <div>
      <span data-testid="count">{itemCount}</span>
      <span data-testid="total">{totalInr}</span>
      <span data-testid="items">{JSON.stringify(items)}</span>
      <button
        onClick={() =>
          addItem({
            variantId: 1,
            productId: 10,
            productName: 'Maharaja Sherwani',
            imageUrl: '/img.jpg',
            size: 'M',
            color: 'Emerald',
            priceInr: 3000,
            quantity: 1,
            maxStock: 2,
          })
        }
      >
        Add
      </button>
      <button onClick={() => updateQty(1, 5)}>SetQty5</button>
      <button onClick={() => removeItem(1)}>Remove</button>
      <button onClick={() => clearCart()}>Clear</button>
    </div>
  );
}

describe('CartContext', () => {
  it('adds items, clamps to maxStock, updates totals, and clears', () => {
    render(
      <CartProvider>
        <CartHarness />
      </CartProvider>
    );

    expect(screen.getByTestId('count')).toHaveTextContent('0');
    expect(screen.getByTestId('total')).toHaveTextContent('0');

    fireEvent.click(screen.getByText('Add'));
    expect(screen.getByTestId('count')).toHaveTextContent('1');
    expect(screen.getByTestId('total')).toHaveTextContent('3000');

    // Clamp to maxStock = 2
    fireEvent.click(screen.getByText('SetQty5'));
    expect(screen.getByTestId('count')).toHaveTextContent('2');
    expect(screen.getByTestId('total')).toHaveTextContent('6000');

    fireEvent.click(screen.getByText('Remove'));
    expect(screen.getByTestId('count')).toHaveTextContent('0');

    fireEvent.click(screen.getByText('Add'));
    fireEvent.click(screen.getByText('Clear'));
    expect(screen.getByTestId('count')).toHaveTextContent('0');
  });
});
