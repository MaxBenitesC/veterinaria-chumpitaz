package com.example.veterinaria.service;

import com.example.veterinaria.formulario.CitaFormulario;
import com.example.veterinaria.formulario.EdicionCitaFormulario;
import com.example.veterinaria.interfaceService.ICitaService;
import com.example.veterinaria.model.*;
import com.example.veterinaria.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.List;
import java.util.Optional;

// Reglas de las citas: registrar, consultar, editar y eliminar.
@Service
public class CitaService implements ICitaService {
    @Autowired private CitaRepository citas;
    @Autowired private PropietarioRepository propietarios;
    @Autowired private MascotaRepository mascotas;
    @Autowired private ServicioRepository servicios;
    @Autowired private UsuarioRepository usuarios;

    @Override
    public List<Cita> listar() { return citas.findAllByOrderByIdCitaDesc(); }

    @Override
    public Optional<Cita> buscarPorId(Long id) { return citas.findById(id); }

    @Override
    public List<Servicio> listarServicios() { return servicios.findByActivoTrueOrderByNombreAsc(); }

    // No permite fechas pasadas; usa la hora de Lima.
    private void validarFecha(LocalDate fecha, LocalTime hora) {
        if (fecha == null || hora == null) {
            throw new IllegalArgumentException("Selecciona fecha y hora.");
        }
        LocalDateTime ahora = LocalDateTime.now(ZoneId.of("America/Lima"));
        if (LocalDateTime.of(fecha, hora).isBefore(ahora)) {
            throw new IllegalArgumentException("La fecha y hora solicitadas no pueden estar en el pasado.");
        }
    }

    // El servicio debe existir en la base de datos y estar activo.
    private Servicio buscarServicio(Long id) {
        Servicio servicio = id == null ? null : servicios.findById(id).orElse(null);
        if (servicio == null || !servicio.isActivo()) {
            throw new IllegalArgumentException("Selecciona un servicio existente y activo.");
        }
        return servicio;
    }

    // Guarda propietario, mascota y cita juntos; si algo falla, no se guarda nada.
    @Override
    @Transactional
    public Cita registrar(CitaFormulario formulario) {
        validarFecha(formulario.getFecha(), formulario.getHora());
        Servicio servicio = buscarServicio(formulario.getServicioId());
        String nombreTutor = formulario.getNombreTutor().trim();
        String nombreMascota = formulario.getNombreMascota().trim();
        if (nombreTutor.length() < 2 || nombreMascota.isEmpty()) {
            throw new IllegalArgumentException("Completa los nombres del tutor y de la mascota.");
        }
        Usuario gestor = usuarios.findFirstByRolOrderByIdUsuarioAsc("ADMIN").orElse(null);
        if (gestor == null) {
            throw new IllegalStateException("Falta cargar el usuario gestor de los datos iniciales.");
        }

        Propietario propietario = new Propietario();
        propietario.setNombre(nombreTutor);
        propietario.setTelefono(formulario.getTelefono());
        String correo = formulario.getCorreo();
        propietario.setCorreo(correo == null || correo.isBlank() ? null : correo.trim());
        propietarios.save(propietario);

        Mascota mascota = new Mascota();
        mascota.setNombre(nombreMascota);
        mascota.setEspecie(formulario.getEspecie());
        mascota.setPropietario(propietario);
        mascotas.save(mascota);

        Cita cita = new Cita();
        cita.setPropietario(propietario);
        cita.setMascota(mascota);
        cita.setServicio(servicio);
        cita.setUsuarioGestor(gestor);
        cita.setFecha(formulario.getFecha());
        cita.setHora(formulario.getHora());
        cita.setEstado("PENDIENTE");
        return citas.save(cita);
    }

    // Cambia solo servicio, fecha, hora y estado de una cita existente.
    @Override
    @Transactional
    public Cita actualizar(Long id, EdicionCitaFormulario formulario) {
        Cita cita = citas.findById(id).orElse(null);
        if (cita == null) {
            throw new IllegalArgumentException("La cita no existe.");
        }
        // Cambiar la fecha/hora es reprogramar; exige un momento futuro.
        if (!cita.getFecha().equals(formulario.getFecha()) || !cita.getHora().equals(formulario.getHora())) {
            validarFecha(formulario.getFecha(), formulario.getHora());
        }
        String estado = formulario.getEstado();
        if (!List.of("PENDIENTE", "CONFIRMADA", "CANCELADA", "REPROGRAMADA").contains(estado)) {
            throw new IllegalArgumentException("El estado no esta permitido.");
        }
        cita.setServicio(buscarServicio(formulario.getServicioId()));
        cita.setFecha(formulario.getFecha());
        cita.setHora(formulario.getHora());
        cita.setEstado(estado);
        return citas.save(cita);
    }

    // Elimina la cita; el propietario y la mascota se conservan.
    @Override
    @Transactional
    public void eliminar(Long id) {
        Cita cita = citas.findById(id).orElse(null);
        if (cita == null) {
            throw new IllegalArgumentException("La cita no existe.");
        }
        citas.delete(cita);
    }
}
