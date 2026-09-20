import { useState } from 'react';
import { getProductos, getProductoPorCodigo } from '../services/productoService';

export function VentasPage() {
  const [busqueda, setBusqueda] = useState('');
  const [productos, setProductos] = useState([]);
  const [cargando, setCargando] = useState(false);

  // Maneja la búsqueda de productos
  const handleBuscar = async (e) => {
    e.preventDefault();
    if (!busqueda.trim()) return;

    setCargando(true);
    try {
      // Si la búsqueda es puramente numérica, intentamos buscar por código de barra
      if (!isNaN(busqueda)) {
        const producto = await getProductoPorCodigo(busqueda);
        setProductos(producto ? [producto] : []);
      } else {
        // Si no, traemos el listado general (o filtro por nombre si tu backend lo soporta)
        const todos = await getProductos();
        const filtrados = todos.filter((p) =>
          p.nombre.toLowerCase().includes(busqueda.toLowerCase())
        );
        setProductos(filtrados);
      }
    } catch (error) {
      console.error('Error al buscar productos:', error);
    } finally {
      setCargando(false);
    }
  };

  return (
    <div style={{ display: 'grid', gridTemplateColumns: '2fr 1fr', gap: '20px', padding: '20px' }}>
      {/* Columna Izquierda: Buscador y Lista de Productos */}
      <div>
        <h2 style={{ fontSize: '1.5rem', fontWeight: 'bold', marginBottom: '10px' }}>
          Buscar Productos
        </h2>

        <form onSubmit={handleBuscar} style={{ display: 'flex', gap: '10px', marginBottom: '20px' }}>
          <input
            type="text"
            placeholder="Escribí el nombre o escaneá el código de barras..."
            value={busqueda}
            onChange={(e) => setBusqueda(e.target.value)}
            style={{ flex: 1, padding: '10px', fontSize: '1rem' }}
          />
          <button type="submit" style={{ padding: '10px 20px', cursor: 'pointer' }}>
            {cargando ? 'Buscando...' : 'Buscar'}
          </button>
        </form>

        {/* Resultados de Búsqueda */}
        <div style={{ border: '1px solid #ccc', borderRadius: '5px', padding: '10px' }}>
          <h3>Resultados ({productos.length})</h3>
          {productos.length === 0 ? (
            <p style={{ color: '#666' }}>No hay resultados aún.</p>
          ) : (
            <ul style={{ listStyle: 'none', padding: 0 }}>
              {productos.map((prod) => (
                <li
                  key={prod.id || prod.codigoBarra}
                  style={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    padding: '10px',
                    borderBottom: '1px solid #eee',
                  }}
                >
                  <div>
                    <strong>{prod.nombre}</strong> — ${prod.precio}
                  </div>
                  <button style={{ cursor: 'pointer' }}>+ Agregar</button>
                </li>
              ))}
            </ul>
          )}
        </div>
      </div>

      {/* Columna Derecha: Resumen del Carrito (Maquetado previo) */}
      <div style={{ border: '1px solid #aaa', borderRadius: '5px', padding: '15px', backgroundColor: '#f9f9f9' }}>
        <h2 style={{ fontSize: '1.2rem', fontWeight: 'bold' }}>Carrito de Venta</h2>
        <hr />
        <p style={{ marginTop: '10px', color: '#666' }}>Mañana conectamos los productos acá.</p>
      </div>
    </div>
  );
}