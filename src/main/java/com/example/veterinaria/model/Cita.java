package com.example.veterinaria.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

// Entidad de la tabla cita.
@Entity
@Table(name = "cita")
public class Cita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cita")
    private Long idCita;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_propietario", nullable = false)
    private Propietario propietario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_mascota", nullable = false)
    private Mascota mascota;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_servicio", nullable = false)
    private Servicio servicio;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_usuario_gestor", nullable = false)
    private Usuario usuarioGestor;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    @Column(nullable = false, length = 24)
    private String estado;

    public Cita() { }

    public Long getIdCita() { return idCita; }
    public void setIdCita(Long idCita) { this.idCita = idCita; }
    public Propietario getPropietario() { return propietario; }
    public void setPropietario(Propietario propietario) { this.propietario = propietario; }
    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }
    public Servicio getServicio() { return servicio; }
    public void setServicio(Servicio servicio) { this.servicio = servicio; }
    public Usuario getUsuarioGestor() { return usuarioGestor; }
    public void setUsuarioGestor(Usuario usuarioGestor) { this.usuarioGestor = usuarioGestor; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // Estos metodos no son columnas; se calculan para mostrarlos en las paginas.
    public String getCodigo() { return idCita == null ? "" : "CHUMP-" + idCita; }
    public String getNombreTutor() { return propietario == null ? "" : propietario.getNombre(); }
    public String getTelefono() { return propietario == null ? "" : propietario.getTelefono(); }
    public String getNombreMascota() { return mascota == null ? "" : mascota.getNombre(); }
    public String getEspecie() { return mascota == null ? "" : mascota.getEspecie(); }
}
