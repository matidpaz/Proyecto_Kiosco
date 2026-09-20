import axiosInstance from '../api/axiosInstance';

// Función para obtener todos los productos del inventario
export const getProductos = async () => {
  try {
    const response = await axiosInstance.get('/productos');
    return response.data;
  } catch (error) {
    console.error('Error al obtener productos:', error);
    throw error;
  }
};

// Función para buscar un producto por su código de barras
export const getProductoPorCodigo = async (codigo) => {
  try {
    const response = await axiosInstance.get(`/productos/codigo/${codigo}`);
    return response.data;
  } catch (error) {
    console.error(`Error al buscar producto con código ${codigo}:`, error);
    throw error;
  }
};