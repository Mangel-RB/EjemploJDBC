package com.jdbc.model;

/**
 * @author manana
 **/

public class Libro {
    private int id, disponible, annio;
    private String titulo, autor;

    public Libro() {
    }

    public Libro(int id, int disponible, int annio, String titulo, String autor) {
        this.id = id;
        this.disponible = disponible;
        this.annio = annio;
        this.titulo = titulo;
        this.autor = autor;
    }

    public Libro(int anInt, String titulo, String autor, int disponible, int annio) {
        this.disponible = disponible;
        this.annio = annio;
        this.titulo = titulo;
        this.autor = autor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDisponible() {
        return disponible;
    }

    public void setDisponible(int disponible) {
        this.disponible = disponible;
    }

    public int getAnnio() {
        return annio;
    }

    public void setAnnio(int annio) {
        this.annio = annio;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", disponible=" + disponible +
                ", annio=" + annio +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                '}';
    }
}
