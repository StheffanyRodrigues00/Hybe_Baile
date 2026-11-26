package com.dest1.Hybe_baile.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class HybeBaile {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String Musica;
    private String Playlist;
    private String Artistas;
    private String Letras;
    private int Usuário_Ouvinte;
    private String Descoberta;

    public HybeBaile(){}

    public HybeBaile(String musica, String playlist, String artistas, String letras, int usuário_Ouvinte, String descoberta) {
        Musica = musica;
        Playlist = playlist;
        Artistas = artistas;
        Letras = letras;
        Usuário_Ouvinte = usuário_Ouvinte;
        Descoberta = descoberta;
    }

    public String getMusica() {
        return Musica;
    }

    public void setMusica(String musica) {
        Musica = musica;
    }

    public String getPlaylist() {
        return Playlist;
    }

    public void setPlaylist(String playlist) {
        Playlist = playlist;
    }

    public String getArtistas() {
        return Artistas;
    }

    public void setArtistas(String artistas) {
        Artistas = artistas;
    }

    public String getLetras() {
        return Letras;
    }

    public void setLetras(String letras) {
        Letras = letras;
    }

    public int getUsuário_Ouvinte() {
        return Usuário_Ouvinte;
    }

    public void setUsuário_Ouvinte(int usuário_Ouvinte) {
        Usuário_Ouvinte = usuário_Ouvinte;
    }

    public String getDescoberta() {
        return Descoberta;
    }

    public void setDescoberta(String descoberta) {
        Descoberta = descoberta;
    }
}
