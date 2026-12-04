package com.example.veterinaria.formulario;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalTime;

// Reune los campos de la pagina; no es una tabla adicional.
public class EdicionCitaFormulario {
    @NotNull(message = "Selecciona un servicio.")
    @Positive(message = "Selecciona un servicio valido.")
    private Long servicioId;

    @NotBlank(message = "Selecciona un estado.")
    @Pattern(regexp = "PENDIENTE|CONFIRMADA|CANCELADA|REPROGRAMADA", message = "Selecciona un estado permitido.")
    private String estado;

    @NotNull(message = "Selecciona la fecha.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha;

    @NotNull(message = "Selecciona la hora solicitada.")
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime hora;

    public EdicionCitaFormulario() { }
    public Long getServicioId() { return servicioId; }
    public void setServicioId(Long servicioId) { this.servicioId = servicioId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
}
