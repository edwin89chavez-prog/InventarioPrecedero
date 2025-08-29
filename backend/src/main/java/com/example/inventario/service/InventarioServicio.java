package com.example.inventario.service;

import com.example.inventario.model.*;
import com.example.inventario.repository.*;
import com.example.inventario.dto.ProductoEstadoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class InventarioServicio {

    private final ProductoRepositorio productoRepo;
    private final EntradaInventarioRepositorio entradaRepo;
    private final SalidaInventarioRepositorio salidaRepo;

    @Autowired
    public InventarioServicio(ProductoRepositorio productoRepo, EntradaInventarioRepositorio entradaRepo, SalidaInventarioRepositorio salidaRepo) {
        this.productoRepo = productoRepo;
        this.entradaRepo = entradaRepo;
        this.salidaRepo = salidaRepo;
    }

    public Producto crearProducto(Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nombre obligatorio");
        }
        return productoRepo.save(producto);
    }

    @Transactional
    public EntradaInventario crearEntrada(Long productoId, int cantidad, LocalDate fechaVencimiento) {
        Producto productoEncontrado = productoRepo.findById(productoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        if (cantidad <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cantidad debe ser > 0");
        if (fechaVencimiento == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Fecha vencimiento obligatoria");

        EntradaInventario entrada = new EntradaInventario();
        entrada.setProducto(productoEncontrado);
        entrada.setCantidad(cantidad);
        entrada.setCantidadRestante(cantidad);
        entrada.setFechaVencimiento(fechaVencimiento);

        return entradaRepo.save(entrada);
    }

    @Transactional
    public void crearSalida(Long productoId, int cantidad, String nota) {
        if (cantidad <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cantidad debe ser > 0");
        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        List<EntradaInventario> disponibles = entradaRepo.findDisponiblesPorProductoOrderByVencimiento(productoId);
        int porConsumir = cantidad;

        for (EntradaInventario entrada : disponibles) {
            if (porConsumir <= 0) break;
            int tomar = Math.min(entrada.getCantidadRestante(), porConsumir);
            entrada.setCantidadRestante(entrada.getCantidadRestante() - tomar);
            entradaRepo.save(entrada);
            porConsumir -= tomar;
        }

        if (porConsumir > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock insuficiente para el producto " + producto.getNombre());
        }

        SalidaInventario salida = new SalidaInventario();
        salida.setProducto(producto);
        salida.setCantidad(cantidad);
        salida.setNota(nota);
        salidaRepo.save(salida);
    }

    public List<ProductoEstadoDTO> listarProductosConEstado() {
        List<Producto> productos = productoRepo.findAll();
        List<ProductoEstadoDTO> resultado = new ArrayList<>();

        LocalDate hoy = LocalDate.now();
        LocalDate umbral = hoy.plusDays(3); // por vencer si vence en <= 3 días

        for (Producto producto : productos) {
            List<EntradaInventario> entradas = entradaRepo.findByProductoIdOrderByFechaVencimientoAsc(producto.getId());
            int totalRestante = entradas.stream().mapToInt(entrada -> entrada.getCantidadRestante() == null ? 0 : entrada.getCantidadRestante()).sum();

            String estado = "SIN STOCK";
            Optional<EntradaInventario> primeraDisponible = entradas.stream().filter(entrada -> entrada.getCantidadRestante() != null && entrada.getCantidadRestante() > 0).findFirst();
            if (primeraDisponible.isPresent()) {
                LocalDate venc = primeraDisponible.get().getFechaVencimiento();
                if (venc.isBefore(hoy)) estado = "VENCIDO";
                else if (!venc.isAfter(umbral)) estado = "POR VENCER";
                else estado = "VIGENTE";
                resultado.add(new ProductoEstadoDTO(producto.getId(), producto.getNombre(), producto.getSku(), totalRestante, estado, primeraDisponible.get().getFechaVencimiento().toString()));
            }
            
        }

        return resultado;
    }
}
