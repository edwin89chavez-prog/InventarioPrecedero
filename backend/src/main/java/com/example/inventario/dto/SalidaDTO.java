package com.example.inventario.dto;

public class SalidaDTO {
    private Long productoId;
    private Integer cantidad;
    private String nota;

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public String getNota() { return nota; }
    public void setNota(String nota) { this.nota = nota; }
}
