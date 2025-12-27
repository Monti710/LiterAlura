package com.example.ejercicioAlura.LiterAlura.repository;

import com.example.ejercicioAlura.LiterAlura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByIdioma(String idioma);

    // Agrega este método para evitar los duplicados y los errores de transacción
    Optional<Libro> findByTituloContainsIgnoreCase(String titulo);
}