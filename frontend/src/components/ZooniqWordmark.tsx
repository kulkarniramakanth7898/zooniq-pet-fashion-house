export function ZooniqWordmark({
  compact = false,
  light = false,
}: {
  compact?: boolean;
  light?: boolean;
}) {
  const textColor = light ? '#FBF8F3' : '#3A2010';
  const accentGold = '#C9A24B';

  return (
    <div className="inline-flex flex-col items-center select-none leading-none">
      <div className="relative inline-flex items-baseline">
        {/* Gold Crown over Z */}
        <svg
          viewBox="0 0 32 22"
          className={`${compact ? 'w-4 h-3 -top-2.5 -left-1' : 'w-6 h-4 -top-3.5 -left-1.5'} absolute -rotate-12`}
          fill="none"
          aria-hidden="true"
        >
          <path
            d="M3 18L1 5L9 11L16 2L23 11L31 5L29 18H3Z"
            fill={accentGold}
            stroke="#9A762B"
            strokeWidth="1.2"
          />
          <circle cx="1" cy="4.5" r="1.5" fill={accentGold} />
          <circle cx="16" cy="2" r="1.6" fill={accentGold} />
          <circle cx="31" cy="4.5" r="1.5" fill={accentGold} />
        </svg>

        <span
          className={`font-serif font-bold tracking-[0.06em] inline-flex items-center ${
            compact ? 'text-xl sm:text-2xl' : 'text-3xl sm:text-4xl'
          }`}
          style={{ color: textColor }}
        >
          <span>Z</span>
          {/* O with paw print inside */}
          <span className="relative inline-flex items-center justify-center mx-[0.02em]">
            <span>O</span>
            <svg
              viewBox="0 0 24 24"
              className={`${compact ? 'w-2.5 h-2.5' : 'w-3.5 h-3.5'} absolute`}
              fill={light ? accentGold : textColor}
              aria-hidden="true"
            >
              <ellipse cx="12" cy="15.5" rx="4.2" ry="3.4" />
              <circle cx="7" cy="9.5" r="1.7" />
              <circle cx="10.3" cy="7.3" r="1.7" />
              <circle cx="13.8" cy="7.3" r="1.7" />
              <circle cx="17" cy="9.5" r="1.7" />
            </svg>
          </span>
          <span>ONIQ</span>
          {/* Tiny paw accent beside Q */}
          <svg
            viewBox="0 0 24 24"
            className={`${compact ? 'w-2.5 h-2.5 ml-0.5' : 'w-3.5 h-3.5 ml-1'} self-end mb-1`}
            fill={light ? accentGold : textColor}
            aria-hidden="true"
          >
            <ellipse cx="12" cy="15.5" rx="4.2" ry="3.4" />
            <circle cx="7" cy="9.5" r="1.7" />
            <circle cx="10.3" cy="7.3" r="1.7" />
            <circle cx="13.8" cy="7.3" r="1.7" />
            <circle cx="17" cy="9.5" r="1.7" />
          </svg>
        </span>
      </div>

      {/* Gold swash + PET FASHION HOUSE subtitle */}
      <div className={`flex items-center gap-1.5 ${compact ? 'mt-0.5' : 'mt-1'}`}>
        <span className="h-[1px] w-4 sm:w-6 bg-goldBurnished/80" />
        <span
          className={`uppercase font-semibold tracking-[0.22em] ${
            compact ? 'text-[7px] sm:text-[8px]' : 'text-[9px] sm:text-[10px]'
          }`}
          style={{ color: light ? accentGold : textColor }}
        >
          Pet Fashion House
        </span>
        <span className="h-[1px] w-4 sm:w-6 bg-goldBurnished/80" />
      </div>
    </div>
  );
}
