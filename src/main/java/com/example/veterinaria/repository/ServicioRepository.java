package com.example.veterinaria.repository;

import com.example.veterinaria.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
    // Solo los servicios activos, ordenados por nombre.
    List<Servicio> findByActivoTrueOrderByNombreAsc();
}
