package com.example.CRUDpaciente.controller;

import com.example.CRUDpaciente.model.Paciente;
import com.example.CRUDpaciente.service.PacienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    private final PacienteService service;

    public PacienteController(PacienteService service) {
        this.service = service;
    }

    @PostMapping
    public void save(@RequestBody Paciente paciente) {
        service.registrar(paciente);
    }

    @GetMapping
    public List<Paciente> getPacientes() {
        return service.obtenerTodos();
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        service.eliminar(id);
    }

    @PutMapping
    public void actualizar(@RequestBody Paciente paciente) {
        service.actualizarCompleto(paciente);
    }

    @PatchMapping("/{id}")
    public void actualizarParcial(@PathVariable int id, @RequestBody Paciente datos) {
        service.actualizarParcial(id, datos);
    }
}