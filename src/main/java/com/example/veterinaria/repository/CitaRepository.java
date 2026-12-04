package com.example.veterinaria.repository;

import com.example.veterinaria.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
    // Lista las citas de la mas nueva a la mas antigua.
    List<Cita> findAllByOrderByIdCitaDesc();
}
