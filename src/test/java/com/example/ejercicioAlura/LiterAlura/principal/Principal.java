package com.example.ejercicioAlura.LiterAlura.principal;

import com.example.ejercicioAlura.LiterAlura.model.DatosLibro;
import com.example.ejercicioAlura.LiterAlura.service.ConsumoAPI;
import com.example.ejercicioAlura.LiterAlura.service.ConvierteDatos;
import java.util.Scanner;

public class Principal {
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private Scanner teclado = new Scanner(System.in);
    private final String URL_BASE = "https://gutendex.com/books/?search=";
    private ConvierteDatos conversor = new ConvierteDatos();

    // Método que llamaremos desde la clase principal de Spring
    public void muestraElMenu() {
        var datos = getDatosLibros();
        System.out.println(datos);
    }

    private DatosLibro getDatosLibros() {
        System.out.println("Escribe el nombre del libro que deseas buscar:");
        var nombreLibro = teclado.nextLine();
        // Concatenamos la URL con el nombre del libro formateado
        var json = consumoApi.obtenerDatos(URL_BASE + nombreLibro.replace(" ", "+"));
        DatosLibro datos = conversor.obtenerDatos(json, DatosLibro.class);
        return datos;
    }
}