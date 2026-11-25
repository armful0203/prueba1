package com.prueba1.service;

import com.prueba1.model.Libro;
import com.prueba1.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    private final LibroRepository repo;

    public LibroService(LibroRepository repo) {
        this.repo = repo;
    }

    public List<Libro> listarTodos() { return repo.findAll(); }
    public Optional<Libro> buscarPorId(Long id) { return repo.findById(id); }
    public Libro guardar(Libro libro) { return repo.save(libro); }
    public void eliminar(Long id) { repo.deleteById(id); }

    // Caso especial 1
    public List<Libro> buscarPorAutor(String autor) {
        return repo.findByAutorIgnoreCase(autor);
    }
}