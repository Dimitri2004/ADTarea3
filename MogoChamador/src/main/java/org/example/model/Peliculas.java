package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Document(collection = "peliculas")
public class Peliculas {

    @Id
    private String id; // ID para MongoDB

    private Long idpelicula; // ID de PostgreSQL
    private String titulo;
    private String xenero;
    private int ano;
    private List<Actores> actores;

    // Getters y Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Long getIdpelicula() {
        return idpelicula;
    }

    public void setIdpelicula(Long idpelicula) {
        this.idpelicula = idpelicula;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getXenero() {
        return xenero;
    }

    public void setXenero(String xenero) {
        this.xenero = xenero;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public List<Actores> getActores() {
        return actores;
    }

    public void setActores(List<Actores> actores) {
        this.actores = actores;
    }

    @Override
    public String toString() {
        return "Peliculas{" +
                "id='" + id + '\'' +
                ", idpelicula=" + idpelicula +
                ", titulo='" + titulo + '\'' +
                ", xenero='" + xenero + '\'' +
                ", ano=" + ano +
                ", actores=" + (actores != null ? actores.size() : 0) + " actores" +
                '}';
    }
}
