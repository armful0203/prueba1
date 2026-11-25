package com.prueba1.repository;

import com.prueba1.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    // Buscar por autor
    List<Libro> findByAutorIgnoreCase(String autor);
}
