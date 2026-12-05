import { describe, it, expect, vi } from 'vitest';
import { render, screen, fireEvent, waitFor } from '@testing-library/react';
import { MemoryRouter } from 'react-router-dom';
import { BreedSizeFinder } from '../components/BreedSizeFinder';

const MOCK_BREEDS = [
  {
    id: 1,
    species: 'DOG',
    breedName: 'Pug',
    morphologyCut: 'BARREL',
    defaultSize: 'M',
    neckCmMin: 32,
    neckCmMax: 38,
    chestCmMin: 48,
    chestCmMax: 58,
    backLengthCmMin: 30,
    backLengthCmMax: 36,
    tailorTip: 'Select our BARREL cut.',
  },
  {
    id: 2,
    species: 'CAT',
    breedName: 'Persian Cat',
    morphologyCut: 'FELINE_AGILE',
    defaultSize: 'S',
    neckCmMin: 22,
    neckCmMax: 27,
    chestCmMin: 34,
    chestCmMax: 42,
    backLengthCmMin: 28,
    backLengthCmMax: 35,
    tailorTip: 'Silent resin snaps only.',
  },
];

describe('BreedSizeFinder', () => {
  it('loads breeds, adjusts size for Broad build, and switches to Cat Breeds', async () => {
    vi.stubGlobal(
      'fetch',
      vi.fn().mockResolvedValue(
        new Response(JSON.stringify(MOCK_BREEDS), {
          status: 200,
          headers: { 'Content-Type': 'application/json' },
        })
      )
    );

    render(
      <MemoryRouter>
        <BreedSizeFinder />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(screen.getByText('Select our BARREL cut.')).toBeInTheDocument();
    });
    expect(screen.getByText('M')).toBeInTheDocument();

    fireEvent.click(screen.getByRole('button', { name: 'Broad' }));
    expect(screen.getByText('L')).toBeInTheDocument();

    fireEvent.click(screen.getByRole('button', { name: 'Cat Breeds' }));
    expect(screen.getByText('Silent resin snaps only.')).toBeInTheDocument();
  });
});
