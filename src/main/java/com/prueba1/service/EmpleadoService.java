package com.prueba1.service;

import com.prueba1.model.Empleado;
import com.prueba1.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmpleadoService {
    private final EmpleadoRepository repo;

    public EmpleadoService(EmpleadoRepository repo) {
        this.repo = repo;
    }

    public List<Empleado> listarTodos() { return repo.findAll(); }
    public Empleado guardar(Empleado empleado) { return repo.save(empleado); }

    // Caso especial 3
    public List<Empleado> listarSalarioMayorA(Double min) {
        return repo.findBySalarioGreaterThan(min);
    }
}
