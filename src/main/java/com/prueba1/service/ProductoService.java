package com.prueba1.service;

import com.prueba1.model.Producto;
import com.prueba1.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<Producto> listarTodos() { return repo.findAll(); }
    public Producto guardar(Producto producto) { return repo.save(producto); }

    // Suma de precio * stock
    public Double calcularValorTotalInventario() {
        return repo.findAll().stream()
                .mapToDouble(p -> (p.getPrecio() != null && p.getStock() != null)
                        ? p.getPrecio() * p.getStock()
                        : 0.0)
                .sum();
    }
}