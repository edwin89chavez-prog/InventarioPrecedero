import React, { useState } from "react";

export default function FormularioEntrada() {
  const [productoId, setProductoId] = useState("");
  const [cantidad, setCantidad] = useState("");
  const [fechaVencimiento, setFechaVencimiento] = useState("");

  const enviar = async (e) => {
    e.preventDefault();
    const res = await fetch("http://localhost:8080/api/entradas", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        productoId: Number(productoId),
        cantidad: Number(cantidad),
        fechaVencimiento
      }),
    });
    if (res.ok) {
      alert("Entrada registrada");
      setProductoId(""); setCantidad(""); setFechaVencimiento("");
    } else {
      const txt = await res.text();
      alert("Error: " + txt);
    }
  };

  return (
    <form onSubmit={enviar} style={{ marginBottom: 20 }}>
      <h3>Registrar Entrada (lote)</h3>
      <input value={productoId} onChange={(e)=>setProductoId(e.target.value)} placeholder="ID Producto" required />
      <br />
      <input type="number" value={cantidad} onChange={(e)=>setCantidad(e.target.value)} placeholder="Cantidad" required />
      <br />
      <input type="date" value={fechaVencimiento} onChange={(e)=>setFechaVencimiento(e.target.value)} required />
      <br />
      <button type="submit">Registrar Entrada</button>
    </form>
  );
}
