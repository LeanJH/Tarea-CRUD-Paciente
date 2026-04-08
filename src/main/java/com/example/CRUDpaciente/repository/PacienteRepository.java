package com.example.CRUDpaciente.repository;

import com.example.CRUDpaciente.model.Paciente;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PacienteRepository {

    private List<Paciente> lista = new ArrayList<>();

    public void guardar(Paciente paciente) {
        lista.add(paciente);
    }

    public List<Paciente> listar() {
        return lista;
    }

    public Paciente buscar(int id) {
        for (Paciente p : lista) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void eliminar(int id) {
        Paciente p = buscar(id);
        if (p != null) {
            lista.remove(p);
        }
    }
}