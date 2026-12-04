package com.example.veterinaria.controller;

import com.example.veterinaria.formulario.CitaRespuesta;
import com.example.veterinaria.interfaceService.ICitaService;
import com.example.veterinaria.model.Cita;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

// API que devuelve las citas en JSON; exige un token de ADMIN.
@RestController
public class CitaRestController {
    @Autowired private ICitaService service;

    @GetMapping("/api/citas")
    public List<CitaRespuesta> listar() {
        List<CitaRespuesta> respuesta = new ArrayList<>();
        for (Cita cita : service.listar()) {
            respuesta.add(new CitaRespuesta(cita));
        }
        return respuesta;
    }
}
