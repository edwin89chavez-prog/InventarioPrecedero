import React, { useState } from "react";

export default function FormularioProducto() {
  const [nombre, setNombre] = useState("");
  const [sku, setSku] = useState("");
  const [descripcion, setDescripcion] = useState("");

  const enviar = async (e) => {
    e.preventDefault();
    const res = await fetch("http://localhost:8080/api/productos", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ nombre, sku, descripcion }),
    });
    if (res.ok) {
      alert("Producto creado");
      setNombre(""); setSku(""); setDescripcion("");
    } else alert("Error al crear producto");
  };

  return (
    <form onSubmit={enviar} style={{ marginBottom: 20 }}>
      <h3>Crear Producto</h3>
      <input value={nombre} onChange={(e)=>setNombre(e.target.value)} placeholder="Nombre" required />
      <br />
      <input value={sku} onChange={(e)=>setSku(e.target.value)} placeholder="SKU" />
      <br />
      <textarea value={descripcion} onChange={(e)=>setDescripcion(e.target.value)} placeholder="Descripción" />
      <br />
      <button type="submit">Crear</button>
    </form>
  );
}
