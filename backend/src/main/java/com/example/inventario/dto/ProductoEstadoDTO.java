package com.example.inventario.dto;

public class ProductoEstadoDTO {
    private Long id;
    private String nombre;
    private String sku;
    private Integer totalRestante;
    private String estado;
    private String fechaVencimiento;

    public ProductoEstadoDTO() {}

    public ProductoEstadoDTO(Long id, String nombre, String sku, Integer totalRestante, String estado, String fechaVencimiento) {
        this.id = id; this.nombre = nombre; this.sku = sku; this.totalRestante = totalRestante; this.estado = estado; this.fechaVencimiento = fechaVencimiento;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public Integer getTotalRestante() { return totalRestante; }
    public void setTotalRestante(Integer totalRestante) { this.totalRestante = totalRestante; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
}
