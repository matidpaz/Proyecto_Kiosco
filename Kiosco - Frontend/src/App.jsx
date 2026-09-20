import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import { VentasPage } from './pages/VentasPage';

const StockPage = () => <h1 style={{ padding: '20px' }}>Gestión de Inventario / Stock</h1>;

function App() {
  return (
    <Router>
      <div style={{ fontFamily: 'sans-serif' }}>
        <nav style={{ background: '#2563eb', padding: '15px', display: 'flex', gap: '15px' }}>
          <Link to="/" style={{ color: 'white', textDecoration: 'none', fontWeight: 'bold' }}>Ventas</Link>
          <Link to="/stock" style={{ color: 'white', textDecoration: 'none', fontWeight: 'bold' }}>Stock / Inventario</Link>
        </nav>

        <main>
          <Routes>
            <Route path="/" element={<VentasPage />} />
            <Route path="/stock" element={<StockPage />} />
          </Routes>
        </main>
      </div>
    </Router>
  );
}

export default App;