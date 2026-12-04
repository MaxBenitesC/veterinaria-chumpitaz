package com.example.veterinaria.formulario;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.time.LocalTime;

// Reune los campos de la pagina; no es una tabla adicional.
public class CitaFormulario {
    @NotBlank(message = "Escribe el nombre del tutor.")
    @Size(min = 2, max = 100, message = "El nombre del tutor debe tener entre 2 y 100 caracteres.")
    private String nombreTutor;

    @NotBlank(message = "Escribe el telefono.")
    @Pattern(regexp = "[0-9]{9}", message = "El telefono debe tener exactamente nueve digitos.")
    private String telefono;

    @Email(message = "El correo no tiene un formato valido.")
    @Size(max = 255, message = "El correo es demasiado largo.")
    private String correo;

    @NotBlank(message = "Escribe el nombre de la mascota.")
    @Size(max = 80, message = "El nombre de la mascota admite hasta 80 caracteres.")
    private String nombreMascota;

    @NotBlank(message = "Selecciona una especie.")
    @Pattern(regexp = "canino|felino|exotico", message = "Selecciona una especie permitida.")
    private String especie;

    @NotNull(message = "Selecciona un servicio.")
    @Positive(message = "Selecciona un servicio valido.")
    private Long servicioId;

    @NotNull(message = "Selecciona la fecha.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fecha;

    @NotNull(message = "Selecciona la hora solicitada.")
    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime hora;

    public CitaFormulario() { }
    public String getNombreTutor() { return nombreTutor; }
    public void setNombreTutor(String nombreTutor) { this.nombreTutor = nombreTutor; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getNombreMascota() { return nombreMascota; }
    public void setNombreMascota(String nombreMascota) { this.nombreMascota = nombreMascota; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public Long getServicioId() { return servicioId; }
    public void setServicioId(Long servicioId) { this.servicioId = servicioId; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
}
