package com.prueba1.controller;

import com.prueba1.model.Producto;
import com.prueba1.service.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Producto registrar(@RequestBody Producto producto) {
        return service.guardar(producto);
    }

    // Caso especial 2
    @GetMapping("/total")
    public Map<String, Double> obtenerValorTotal() {
        return Map.of("valorTotalInventario", service.calcularValorTotalInventario());
    }
}
