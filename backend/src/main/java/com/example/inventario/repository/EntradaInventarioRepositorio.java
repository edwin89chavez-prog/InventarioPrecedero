package com.example.inventario.repository;

import com.example.inventario.model.EntradaInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EntradaInventarioRepositorio extends JpaRepository<EntradaInventario, Long> {
    List<EntradaInventario> findByProductoIdOrderByFechaVencimientoAsc(Long productoId);

    @Query("SELECT e FROM EntradaInventario e WHERE e.producto.id = :pid AND e.cantidadRestante > 0 ORDER BY e.fechaVencimiento ASC")
    List<EntradaInventario> findDisponiblesPorProductoOrderByVencimiento(@Param("pid") Long productoId);
}
