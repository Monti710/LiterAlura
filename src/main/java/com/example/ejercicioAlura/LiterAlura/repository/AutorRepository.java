package com.example.ejercicioAlura.LiterAlura.repository;

import com.example.ejercicioAlura.LiterAlura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    // Para buscar si el autor ya existe antes de registrar un nuevo libro
    Optional<Autor> findByNombreContainsIgnoreCase(String nombre);
    // Consulta obligatoria para listar autores vivos en un año específico
    @Query("SELECT a FROM Autor a WHERE a.fechaDeNacimiento <= :anio AND (a.fechaDeFallecimiento IS NULL OR a.fechaDeFallecimiento >= :anio)")
    List<Autor> buscarAutoresVivosEnAnio(Integer anio);
    // Derived query: busca autores donde nacimiento <= año Y (fallecimiento >= año O es nulo)
    List<Autor> findByFechaDeNacimientoLessThanEqualAndFechaDeFallecimientoGreaterThanEqual(Integer fechaNacimiento, Integer fechaFallecimiento);

}