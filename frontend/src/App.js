import React from "react";
import FormularioProducto from "./components/FormularioProducto";
import FormularioEntrada from "./components/FormularioEntrada";
import FormularioSalida from "./components/FormularioSalida";
import ListaProductos from "./components/ListaProductos";

function App() {
  return (
    <div style={{ padding: 20, fontFamily: "Arial, sans-serif" }}>
      <h1>Inventario Perecederos</h1>
      <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 20 }}>
        <div>
          <FormularioProducto />
          <FormularioEntrada />
          <FormularioSalida />
        </div>
        <div>
          <ListaProductos />
        </div>
      </div>
    </div>
  );
}

export default App;
