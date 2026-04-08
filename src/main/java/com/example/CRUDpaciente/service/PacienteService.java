package com.example.CRUDpaciente.service;

import com.example.CRUDpaciente.model.Paciente;
import com.example.CRUDpaciente.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public void registrar(Paciente paciente) {
        repository.guardar(paciente);
    }

    public List<Paciente> obtenerTodos() {
        return repository.listar();
    }

    public void eliminar(int id) {
        repository.eliminar(id);
    }

    public void actualizarCompleto(Paciente paciente) {
        Paciente p = repository.buscar(paciente.getId());

        if (p != null) {
            p.setNombre(paciente.getNombre());
            p.setEdad(paciente.getEdad());
            p.setDiagnostico(paciente.getDiagnostico());
            p.setAtendido(paciente.isAtendido());
        }
    }

    public void actualizarParcial(int id, Paciente datos) {
        Paciente p = repository.buscar(id);

        if (p != null) {
            if (datos.getNombre() != null) {
                p.setNombre(datos.getNombre());
            }
            if (datos.getEdad() != 0) {
                p.setEdad(datos.getEdad());
            }
            if (datos.getDiagnostico() != null) {
                p.setDiagnostico(datos.getDiagnostico());
            }

            p.setAtendido(datos.isAtendido());
        }
    }
}
