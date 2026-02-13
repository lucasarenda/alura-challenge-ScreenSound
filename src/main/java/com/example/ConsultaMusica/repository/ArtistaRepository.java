package com.example.ConsultaMusica.repository;
import com.example.ConsultaMusica.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ConsultaMusica.model.Artista;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository<Artista,Long> {

    Optional<Artista> findByNomeContainingIgnoreCase(String nomeArtista);

}
