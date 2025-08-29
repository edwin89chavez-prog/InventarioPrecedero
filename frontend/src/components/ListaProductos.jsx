import React, { useEffect, useState } from "react";

export default function ListaProductos() {
  const [productos, setProductos] = useState([]);

  const cargar = () => {
    fetch("http://localhost:8080/api/productos/estado")
      .then(res => res.json())
      .then(setProductos)
      .catch(err => console.error(err));
  };

  useEffect(() => { cargar(); }, []);

  return (
    <div>
      <h3>Productos y Estado</h3>
      <button onClick={cargar}>Refrescar</button>
      <table border="1" cellPadding="6" style={{ marginTop: 8 }}>
        <thead>
          <tr><th>ID</th><th>Nombre</th><th>SKU</th><th>Stock</th><th>Estado</th><th>Fecha Vencimiento</th></tr>
        </thead>
        <tbody>
          {productos.map(p => (
            <tr key={p.id}>
              <td>{p.id}</td>
              <td>{p.nombre}</td>
              <td>{p.sku}</td>
              <td>{p.totalRestante}</td>
              <td>{p.estado}</td>
              <td>{p.fechaVencimiento}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
