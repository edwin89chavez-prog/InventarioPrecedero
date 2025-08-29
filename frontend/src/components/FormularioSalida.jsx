import React, { useState } from "react";

export default function FormularioSalida() {
  const [productoId, setProductoId] = useState("");
  const [cantidad, setCantidad] = useState("");
  const [nota, setNota] = useState("");

  const enviar = async (e) => {
    e.preventDefault();
    const res = await fetch("http://localhost:8080/api/salidas", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        productoId: Number(productoId),
        cantidad: Number(cantidad),
        nota
      }),
    });
    if (res.ok) {
      alert("Salida registrada");
      setProductoId(""); setCantidad(""); setNota("");
    } else {
      const txt = await res.text();
      alert("Error: " + txt);
    }
  };

  return (
    <form onSubmit={enviar} style={{ marginBottom: 20 }}>
      <h3>Registrar Salida (consumo FEFO)</h3>
      <input value={productoId} onChange={(e)=>setProductoId(e.target.value)} placeholder="ID Producto" required />
      <br />
      <input type="number" value={cantidad} onChange={(e)=>setCantidad(e.target.value)} placeholder="Cantidad" required />
      <br />
      <input value={nota} onChange={(e)=>setNota(e.target.value)} placeholder="Nota (opcional)" />
      <br />
      <button type="submit">Registrar Salida</button>
    </form>
  );
}
