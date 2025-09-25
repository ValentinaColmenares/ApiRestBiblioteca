package com.evolution.management.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.evolution.management.entity.Autor;
import com.evolution.management.entity.Libro;
import com.evolution.management.repository.AutorRepository;
import com.evolution.management.repository.LibroRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LibroService {

    private final AutorRepository autorRepository;
    private final LibroRepository libroRepository;

    public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }

    public ResponseEntity<?> agregarLibro(Libro libro) {
        
        if (libro.getTitulo() == null || libro.getTitulo().isBlank()) {
            return ResponseEntity.badRequest().body("El título es obligatorio");
        }
        
        if (libro.getAutor() == null || libro.getAutor().getId() == null) {
            return ResponseEntity.badRequest().body("El autor es obligatorio");
        }
        
        Autor autor = autorRepository.findById(libro.getAutor().getId()).orElse(null);
        if (autor == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Autor no encontrado por id: " + libro.getAutor().getId());
        }

        libro.setAutor(autor);

        return ResponseEntity.ok(libroRepository.save(libro));
    }
}
