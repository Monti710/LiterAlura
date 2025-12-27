package com.example.ejercicioAlura.LiterAlura.principal;

import com.example.ejercicioAlura.LiterAlura.model.*;
import com.example.ejercicioAlura.LiterAlura.repository.AutorRepository;
import com.example.ejercicioAlura.LiterAlura.repository.LibroRepository;
import com.example.ejercicioAlura.LiterAlura.service.*;
import java.util.*;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();
    private final String URL_BASE = "https://gutendex.com/books/";
    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepo, AutorRepository autorRepo) {
        this.libroRepository = libroRepo;
        this.autorRepository = autorRepo;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    ***************************************************
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en determinado año
                    5 - Listar libros por idioma
                    6 - Listar y guardar libros de la URL base
                    7 - Estadísticas de libros por idioma (en y es)
                    0 - Salir
                    ***************************************************
                    """;
            System.out.println(menu);
            try {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Por favor, ingrese un número válido.");
                teclado.nextLine();
                continue;
            }

            switch (opcion) {
                case 1 -> buscarLibroWeb();
                case 2 -> mostrarLibros();
                case 3 -> mostrarAutores();
                case 4 -> mostrarAutoresVivosEnAnio();
                case 5 -> buscarPorIdioma();
                case 6 -> listarYGuardarLibrosBase();
                case 7 -> mostrarEstadisticasPorIdioma();
                case 0 -> System.out.println("Cerrando...");
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private void buscarLibroWeb() {
        System.out.println("Ingrese el título del libro:");
        var nombreLibro = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE + "?search=" + nombreLibro.replace(" ", "%20"));
        var datosRespuesta = conversor.obtenerDatos(json, DatosRespuesta.class);

        Optional<DatosLibro> libroBusqueda = datosRespuesta.resultados().stream()
                .filter(l -> l.titulo().toUpperCase().contains(nombreLibro.toUpperCase()))
                .findFirst();

        if (libroBusqueda.isPresent()) {
            procesarYGuardarLibro(libroBusqueda.get());
        } else {
            System.out.println("Libro no encontrado.");
        }
    }

    private void listarYGuardarLibrosBase() {
        System.out.println("Consultando URL base: " + URL_BASE);
        var json = consumoApi.obtenerDatos(URL_BASE);
        var datosRespuesta = conversor.obtenerDatos(json, DatosRespuesta.class);

        System.out.println("Guardando libros encontrados...");
        datosRespuesta.resultados().forEach(this::procesarYGuardarLibro);
    }

    // Método auxiliar para centralizar la lógica de guardado y evitar repetición
    private void procesarYGuardarLibro(DatosLibro d) {
        // Validamos que exista al menos un autor para evitar errores de lista vacía
        Autor autor = null;
        if (d.autor() != null && !d.autor().isEmpty()) {
            DatosAutor datosAutor = d.autor().get(0);
            autor = autorRepository.findByNombreContainsIgnoreCase(datosAutor.nombre())
                    .orElseGet(() -> autorRepository.save(new Autor(datosAutor)));
        }

        Libro libro = new Libro(d);
        if (autor != null) {
            libro.setAutor(autor);
        }

        try {
            libroRepository.save(libro);
            System.out.println("Procesado: " + libro.getTitulo());
        } catch (Exception e) {
            // Silenciamos el error de duplicados para no interrumpir el flujo
        }
    }

    private void mostrarAutores() {
        autorRepository.findAll().forEach(System.out::println);
    }

    private void mostrarAutoresVivosEnAnio() {
        System.out.println("Ingrese el año que desea consultar:");
        try {
            var anio = teclado.nextInt();
            teclado.nextLine(); // Limpiar el buffer

            // En las derived queries, pasamos el mismo año para ambas comparaciones
            // nacimiento <= anio AND fallecimiento >= anio
            List<Autor> autoresVivos = autorRepository
                    .findByFechaDeNacimientoLessThanEqualAndFechaDeFallecimientoGreaterThanEqual(anio, anio);

            if (autoresVivos.isEmpty()) {
                System.out.println("No se encontraron autores vivos registrados en el año " + anio);
            } else {
                System.out.println("----- AUTORES VIVOS EN EL AÑO " + anio + " -----");
                autoresVivos.forEach(a -> System.out.println(
                        "Autor: " + a.getNombre() + " (" + a.getFechaDeNacimiento() + " - " + a.getFechaDeFallecimiento() + ")"
                ));
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Por favor ingrese el año en formato numérico (ej: 1850).");
            teclado.nextLine(); // Limpiar el buffer tras el error
        }
    }

    private void mostrarLibros() {
        libroRepository.findAll().forEach(System.out::println);
    }

    private void buscarPorIdioma() {
        System.out.println("Ingrese idioma (es, en, fr, pt):");
        var idioma = teclado.nextLine();
        libroRepository.findByIdioma(idioma).forEach(System.out::println);
    }

    private void mostrarEstadisticasPorIdioma() {
        // Definimos los idiomas a consultar (mínimo dos según el desafío)
        List<String> idiomasBusqueda = List.of("en", "es");

        System.out.println("----- ESTADÍSTICAS POR IDIOMA -----");

        idiomasBusqueda.forEach(idioma -> {
            List<Libro> libros = libroRepository.findByIdioma(idioma);

            // Uso de Streams para contar elementos
            long cantidad = libros.stream().count();

            String nombreIdioma = idioma.equals("en") ? "Inglés" : "Español";
            System.out.println("Idioma: " + nombreIdioma + " (" + idioma + ")");
            System.out.println("Cantidad de libros: " + cantidad);
            System.out.println("-----------------------------------");
        });
    }
}