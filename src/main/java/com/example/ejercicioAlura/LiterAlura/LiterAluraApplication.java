package com.example.ejercicioAlura.LiterAlura;

import com.example.ejercicioAlura.LiterAlura.principal.Principal;
import com.example.ejercicioAlura.LiterAlura.repository.AutorRepository;
import com.example.ejercicioAlura.LiterAlura.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository libroRepository;

	@Autowired
	private AutorRepository autorRepository;

	public static void main(String[] args) {
		SpringApplication.run(LiterAluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// 2. Pasa AMBOS repositorios al constructor
		Principal principal = new Principal(libroRepository, autorRepository);
		principal.muestraElMenu();
	}
}