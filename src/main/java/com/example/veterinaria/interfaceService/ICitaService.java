package com.example.veterinaria.interfaceService;

import com.example.veterinaria.formulario.CitaFormulario;
import com.example.veterinaria.formulario.EdicionCitaFormulario;
import com.example.veterinaria.model.Cita;
import com.example.veterinaria.model.Servicio;
import java.util.List;
import java.util.Optional;

// Metodos que implementa CitaService.
public interface ICitaService {
    List<Cita> listar();
    Optional<Cita> buscarPorId(Long id);
    List<Servicio> listarServicios();
    Cita registrar(CitaFormulario formulario);
    Cita actualizar(Long id, EdicionCitaFormulario formulario);
    void eliminar(Long id);
}
