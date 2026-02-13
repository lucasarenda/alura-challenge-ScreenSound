package com.example.ConsultaMusica.repository;

import com.example.ConsultaMusica.model.Artista;
import com.example.ConsultaMusica.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MusicaRepository extends JpaRepository<Musica,Long> {
    List<Musica> findByArtistaNomeContainingIgnoreCase(String nome);
}
