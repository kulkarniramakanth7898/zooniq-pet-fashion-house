/** @type {import('tailwindcss').Config} */
export default {
  content: ['./index.html', './src/**/*.{js,ts,jsx,tsx}'],
  theme: {
    extend: {
      colors: {
        ivory: '#FBF8F3',
        champagne: '#F3ECE1',
        emeraldRoyal: '#0D3B2E',
        maroonRegal: '#6B1D2F',
        goldBurnished: '#C9A24B',
        espresso: '#1C1613',
      },
      fontFamily: {
        serif: ['"Playfair Display"', 'Georgia', 'serif'],
        sans: ['"Plus Jakarta Sans"', 'system-ui', 'sans-serif'],
      },
    },
  },
  plugins: [],
};
