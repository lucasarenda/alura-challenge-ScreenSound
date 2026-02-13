package com.example.ConsultaMusica;

import com.example.ConsultaMusica.repository.MusicaRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import com.example.ConsultaMusica.principal.Principal;
import com.example.ConsultaMusica.repository.ArtistaRepository;


@SpringBootApplication
public class ConsultaMusicaApplication implements CommandLineRunner {
	@Autowired
	private ArtistaRepository artistaRepository;
	@Autowired
	private MusicaRepository musicaRepository;

	public static void main(String[] args) {
		SpringApplication.run(ConsultaMusicaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(artistaRepository,musicaRepository );
		principal.exibeMenu();
	}
}
