import { useEffect, useState } from 'react';
import { Sparkles, ArrowRight } from 'lucide-react';

const SPLASH_KEY = 'zooniq_splash_seen';

export function SplashOverlay() {
  const [visible, setVisible] = useState(() => !sessionStorage.getItem(SPLASH_KEY));
  const [fading, setFading] = useState(false);

  const dismiss = () => {
    setFading(true);
    sessionStorage.setItem(SPLASH_KEY, '1');
    setTimeout(() => setVisible(false), 450);
  };

  useEffect(() => {
    if (!visible) return;
    const timer = setTimeout(dismiss, 2600);
    return () => clearTimeout(timer);
  }, [visible]);

  if (!visible) return null;

  return (
    <div
      className={`fixed inset-0 z-50 flex items-center justify-center p-4 bg-gradient-to-br from-emeraldRoyal via-[#092920] to-espresso transition-opacity duration-500 no-print ${
        fading ? 'opacity-0 pointer-events-none' : 'opacity-100'
      }`}
    >
      {/* Decorative ambient gold & maroon glows */}
      <div className="absolute inset-0 overflow-hidden pointer-events-none">
        <div className="absolute -top-24 -left-24 w-96 h-96 rounded-full bg-goldBurnished/15 blur-3xl" />
        <div className="absolute -bottom-24 -right-24 w-96 h-96 rounded-full bg-maroonRegal/25 blur-3xl" />
      </div>

      <div className="relative max-w-xl w-full bg-ivory rounded-[2rem] p-5 sm:p-7 shadow-2xl border-2 border-goldBurnished/70 text-center space-y-5 transform transition-transform duration-500">
        <Sparkles className="w-6 h-6 text-goldBurnished absolute top-5 left-5 animate-sparkle" />
        <Sparkles className="w-5 h-5 text-maroonRegal absolute top-6 right-6 animate-sparkle" />

        <div className="overflow-hidden rounded-2xl border border-goldBurnished/40 bg-ivory shadow-inner">
          <img
            src="/zooniq-splash.jpg"
            alt="ZOONIQ Pet Couture — Every Paw Deserves Glam"
            className="w-full h-auto object-contain max-h-[55vh] mx-auto"
          />
        </div>

        <div className="space-y-3">
          <div className="h-1 w-48 mx-auto rounded-full bg-champagne overflow-hidden">
            <div className="h-full bg-gradient-to-r from-emeraldRoyal via-goldBurnished to-maroonRegal animate-splash-progress" />
          </div>
          <div className="flex items-center justify-center">
            <button
              type="button"
              onClick={dismiss}
              className="inline-flex items-center gap-2 px-5 py-2 rounded-full bg-emeraldRoyal text-ivory text-xs font-semibold tracking-wide hover:bg-emeraldRoyal/90 transition-colors shadow-md"
            >
              Enter Atelier <ArrowRight className="w-3.5 h-3.5 text-goldBurnished" />
            </button>
          </div>
        </div>
      </div>
    </div>
  );
}
