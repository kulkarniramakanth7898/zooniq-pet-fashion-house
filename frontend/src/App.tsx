import { BrowserRouter, Route, Routes } from 'react-router-dom';
import { CartProvider } from './context/CartContext';
import { Navbar } from './components/Navbar';
import { CartDrawer } from './components/CartDrawer';
import { SplashOverlay } from './components/SplashOverlay';
import { StorefrontPage } from './pages/StorefrontPage';
import { BespokePage } from './pages/BespokePage';
import { TrackOrderPage } from './pages/TrackOrderPage';
import { AdminLoginPage } from './pages/AdminLoginPage';
import { AdminDashboardPage } from './pages/AdminDashboardPage';

export function App() {
  return (
    <CartProvider>
      <BrowserRouter>
        <SplashOverlay />
        <div className="min-h-screen flex flex-col text-espresso">
          <Navbar />
          <CartDrawer />
          <div className="flex-1">
            <Routes>
              <Route path="/" element={<StorefrontPage />} />
              <Route path="/bespoke" element={<BespokePage />} />
              <Route path="/track-order" element={<TrackOrderPage />} />
              <Route path="/admin/login" element={<AdminLoginPage />} />
              <Route path="/admin" element={<AdminDashboardPage />} />
            </Routes>
          </div>
          <footer className="border-t border-goldBurnished/25 bg-champagne/60 py-6 text-center text-xs text-espresso/70 no-print">
            © {new Date().getFullYear()} ZOONIQ — PET FASHION HOUSE · Paws. Pose. Slay.
          </footer>
        </div>
      </BrowserRouter>
    </CartProvider>
  );
}

export default App;
