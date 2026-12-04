package com.example.veterinaria.controller;

import com.example.veterinaria.formulario.CitaFormulario;
import com.example.veterinaria.formulario.EdicionCitaFormulario;
import com.example.veterinaria.interfaceService.ICitaService;
import com.example.veterinaria.model.Cita;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

// Rutas de las paginas web. Las rutas /admin/** se protegen en SecurityConfig.
@Controller
public class InicioVeterinaria {
    private static final Logger log = LoggerFactory.getLogger(InicioVeterinaria.class);
    @Autowired private ICitaService service;

    // Datos que necesita el formulario: servicios y fecha minima.
    private void cargarServicios(Model model) {
        model.addAttribute("servicios", service.listarServicios());
        model.addAttribute("fechaMinima", LocalDate.now(ZoneId.of("America/Lima")));
    }

    private String error(Model model, HttpServletResponse response, int estado, String mensaje) {
        response.setStatus(estado);
        model.addAttribute("mensaje", mensaje);
        return "error/recurso";
    }

    // Muestra un mensaje sencillo si falla la base de datos.
    @ExceptionHandler({DataAccessException.class, IllegalStateException.class})
    public String errorDeDatos(Exception exception, Model model, HttpServletResponse response) {
        log.error("No fue posible completar la operacion de datos", exception);
        return error(model, response, 503, "No pudimos completar la operacion. Intentalo nuevamente mas tarde.");
    }

    @GetMapping({"/", "/Inicio", "/inicio"})
    public String inicio(Model model) {
        model.addAttribute("citaFormulario", new CitaFormulario());
        cargarServicios(model);
        return "index";
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    // Si hay errores vuelve al formulario; si no, guarda y muestra el comprobante.
    @PostMapping("/guardarCita")
    public String guardarCita(@Valid @ModelAttribute("citaFormulario") CitaFormulario formulario,
                              BindingResult errores, Model model) {
        if (!errores.hasErrors()) {
            try {
                Cita cita = service.registrar(formulario);
                return "redirect:/comprobante/" + cita.getIdCita();
            } catch (IllegalArgumentException ex) {
                errores.reject("regla", ex.getMessage());
            }
        }
        cargarServicios(model);
        model.addAttribute("abrirModal", true);
        return "index";
    }

    @GetMapping("/comprobante/{id}")
    public String comprobante(@PathVariable Long id, Model model, HttpServletResponse response) {
        Cita cita = service.buscarPorId(id).orElse(null);
        if (cita == null) return error(model, response, 404, "La cita solicitada no existe.");
        model.addAttribute("cita", cita);
        return "comprobante";
    }

    @GetMapping({"/confirmacion", "/confirmacion.html"})
    public String confirmacionAnterior() { return "redirect:/"; }

    // Panel: lista las citas guardadas.
    @GetMapping("/admin/citas")
    public String listarCitas(Model model) {
        model.addAttribute("citas", service.listar());
        return "admin/listaCitas";
    }

    private void cargarEdicion(Model model, Cita cita) {
        model.addAttribute("cita", cita);
        model.addAttribute("estados", List.of("PENDIENTE", "CONFIRMADA", "CANCELADA", "REPROGRAMADA"));
        cargarServicios(model);
    }

    @GetMapping("/admin/editar/{id}")
    public String editarCita(@PathVariable Long id, Model model, HttpServletResponse response) {
        Cita cita = service.buscarPorId(id).orElse(null);
        if (cita == null) return error(model, response, 404, "La cita que deseas editar no existe.");
        EdicionCitaFormulario formulario = new EdicionCitaFormulario();
        formulario.setServicioId(cita.getServicio().getIdServicio());
        formulario.setFecha(cita.getFecha());
        formulario.setHora(cita.getHora());
        formulario.setEstado(cita.getEstado());
        model.addAttribute("edicion", formulario);
        cargarEdicion(model, cita);
        return "admin/editarCita";
    }

    // Guarda los cambios si los datos son correctos.
    @PostMapping("/admin/actualizar/{id}")
    public String actualizarCita(@PathVariable Long id,
                                 @Valid @ModelAttribute("edicion") EdicionCitaFormulario formulario,
                                 BindingResult errores, Model model, RedirectAttributes avisos,
                                 HttpServletResponse response) {
        Cita cita = service.buscarPorId(id).orElse(null);
        if (cita == null) return error(model, response, 404, "La cita que deseas actualizar no existe.");
        if (!errores.hasErrors()) {
            try {
                service.actualizar(id, formulario);
                avisos.addFlashAttribute("mensaje", "Cita actualizada correctamente.");
                return "redirect:/admin/citas";
            } catch (IllegalArgumentException ex) {
                errores.reject("regla", ex.getMessage());
            }
        }
        cargarEdicion(model, cita);
        return "admin/editarCita";
    }

    @PostMapping("/admin/eliminar/{id}")
    public String eliminarCita(@PathVariable Long id, RedirectAttributes avisos,
                               Model model, HttpServletResponse response) {
        if (service.buscarPorId(id).isEmpty()) return error(model, response, 404, "La cita que deseas eliminar no existe.");
        service.eliminar(id);
        avisos.addFlashAttribute("mensaje", "Cita eliminada. Se conservaron el propietario y la mascota.");
        return "redirect:/admin/citas";
    }
}
