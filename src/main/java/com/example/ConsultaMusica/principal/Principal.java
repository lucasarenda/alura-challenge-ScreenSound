package com.example.ConsultaMusica.principal;

import com.example.ConsultaMusica.model.Artista;
import com.example.ConsultaMusica.model.Musica;
import com.example.ConsultaMusica.model.Tipo;
import com.example.ConsultaMusica.repository.ArtistaRepository;
import com.example.ConsultaMusica.repository.MusicaRepository;
import org.springframework.stereotype.Component;


import java.util.*;
@Component
public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ArtistaRepository artistaRepository;
    private MusicaRepository musicaRepository;
    List<Artista> artistas = new ArrayList<>();
    private Optional<Artista>artistaBusca;
    List<Musica>musicas = new ArrayList<>();

    public Principal(ArtistaRepository artistaRepository, MusicaRepository musicaRepository) {
        this.artistaRepository = artistaRepository;
        this.musicaRepository = musicaRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Cadastrar artista
                    2 - Cadastrar músicas
                    3 - Listar músicas
                    4 - Buscar músicas por artista
                    
                    0 - Sair                                 
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();
            switch (opcao) {
                case 1:
                    cadastrarArtista();
                    break;
                case 2:
                    cadastrarMusica();
                    break;
                case 3:
                    listarMusicas();
                    break;
                case 4:
                    buscarMusicasPorArtista();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");

            }
        }
    }

    private void cadastrarArtista() {
        System.out.println("digite o nome do artista: ");
        var nomeArtista = leitura.nextLine();
        System.out.println("digite o tipo (solo, dupla ou banda): ");
        String nomeTipo  = leitura.nextLine();
        Tipo tipo = Tipo.fromString(nomeTipo);
        Artista artista = new Artista(nomeArtista,tipo);
        artistaRepository.save(artista);
    }

    private void cadastrarMusica() {
        var todosArtistas = artistaRepository.findAll();
        todosArtistas.forEach(a -> System.out.println("nome do artista : " + a.getNome()));
        System.out.println("Escolha o artista: ");
        var nomeArtista = leitura.nextLine();
        Optional<Artista> artistaBuscado = artistaRepository.findByNomeContainingIgnoreCase(nomeArtista);
        if (artistaBuscado.isPresent()){
            var artistaEncontrado = artistaBuscado.get();
            System.out.println("digite o nome da música: ");
            var nomeMusica = leitura.nextLine();
            System.out.println("digite o álbum dessa música: ");
            String nomeAlbum  = leitura.nextLine();
            Musica musica = new Musica(nomeMusica , nomeAlbum);
            musicas.add(musica);
            musica.setArtista(artistaEncontrado);
            artistaEncontrado.getMusicas().add(musica);
            artistaRepository.save(artistaEncontrado);
        }else {
            System.out.println("artista não encontrado");
        }
    }

    private void listarMusicas() {
        musicas = musicaRepository.findAll();
        musicas.forEach(m -> System.out.println("nome da música : "+
                m.getNome() + " nome do albúm : "
                + m.getAlbum() + " nome do artista : "
                + m.getArtista().getNome()));
    }

    private void buscarMusicasPorArtista() {
        var todosArtistas = artistaRepository.findAll();
        todosArtistas.forEach(a -> System.out.println("nome do artista : " + a.getNome()));
        System.out.println("Escolha o artista que vc deseja encontrar as musicas: ");
        var nomeArtista = leitura.nextLine();
        Optional<Artista> artistaBuscado = artistaRepository.findByNomeContainingIgnoreCase(nomeArtista);
        if (artistaBuscado.isPresent()){
            var artistaMusica = artistaBuscado.get().getNome();
            musicas = musicaRepository.findByArtistaNomeContainingIgnoreCase(artistaMusica);
            musicas.forEach(m -> System.out.println("nome da música : "+
                    m.getNome() + " nome do albúm : "
                    + m.getAlbum() + " nome do artista : "
                    + m.getArtista().getNome()));
        }else {
            System.out.println("artista não encontrado");
        }
    }

}
