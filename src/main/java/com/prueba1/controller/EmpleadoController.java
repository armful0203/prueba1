package com.prueba1.controller;

import com.prueba1.model.Empleado;
import com.prueba1.service.EmpleadoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {
    private final EmpleadoService service;

    public EmpleadoController(EmpleadoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Empleado> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Empleado registrar(@RequestBody Empleado empleado) {
        return service.guardar(empleado);
    }

    // Caso especial 3: GET /api/empleados/salario?min=...
    @GetMapping("/salario")
    public List<Empleado> listarPorSalario(@RequestParam Double min) {
        return service.listarSalarioMayorA(min);
    }
}
