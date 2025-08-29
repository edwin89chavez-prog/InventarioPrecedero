package com.example.inventario.repository;

import com.example.inventario.model.SalidaInventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalidaInventarioRepositorio extends JpaRepository<SalidaInventario, Long> {
}
