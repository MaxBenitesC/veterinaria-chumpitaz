package com.example.veterinaria.formulario;

import com.example.veterinaria.model.Cita;
import java.time.LocalDate;
import java.time.LocalTime;

// Datos de la cita para el JSON. No incluye al usuario gestor ni su clave.
public class CitaRespuesta {
    private final String codigo;
    private final String tutor;
    private final String mascota;
    private final String servicio;
    private final LocalDate fecha;
    private final LocalTime hora;
    private final String estado;

    public CitaRespuesta(Cita cita) {
        this.codigo = cita.getCodigo();
        this.tutor = cita.getNombreTutor();
        this.mascota = cita.getNombreMascota();
        this.servicio = cita.getServicio().getNombre();
        this.fecha = cita.getFecha();
        this.hora = cita.getHora();
        this.estado = cita.getEstado();
    }

    public String getCodigo() { return codigo; }
    public String getTutor() { return tutor; }
    public String getMascota() { return mascota; }
    public String getServicio() { return servicio; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public String getEstado() { return estado; }
}
