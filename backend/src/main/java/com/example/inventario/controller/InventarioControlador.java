package com.example.inventario.controller;

import com.example.inventario.model.Producto;
import com.example.inventario.model.EntradaInventario;
import com.example.inventario.dto.*;
import com.example.inventario.repository.ProductoRepositorio;
import com.example.inventario.service.InventarioServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InventarioControlador {

    private final InventarioServicio servicio;
    private final ProductoRepositorio productoRepo;

    public InventarioControlador(InventarioServicio servicio, ProductoRepositorio productoRepo) {
        this.servicio = servicio;
        this.productoRepo = productoRepo;
    }

    @PostMapping("/productos")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto p) {
        return ResponseEntity.ok(servicio.crearProducto(p));
    }

    @GetMapping("/productos")
    public List<Producto> listarProductos() {
        return productoRepo.findAll();
    }

    @PostMapping("/entradas")
    public ResponseEntity<EntradaInventario> crearEntrada(@RequestBody EntradaDTO dto) {
        EntradaInventario e = servicio.crearEntrada(dto.getProductoId(), dto.getCantidad(), dto.getFechaVencimiento());
        return ResponseEntity.ok(e);
    }

    @PostMapping("/salidas")
    public ResponseEntity<?> crearSalida(@RequestBody SalidaDTO dto) {
        servicio.crearSalida(dto.getProductoId(), dto.getCantidad(), dto.getNota());
        return ResponseEntity.ok(java.util.Map.of("status", "ok"));
    }

    @GetMapping("/productos/estado")
    public List<ProductoEstadoDTO> productosConEstado() {
        return servicio.listarProductosConEstado();
    }
}
