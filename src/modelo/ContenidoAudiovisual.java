package modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class ContenidoAudiovisual {
    private String titulo;
    private int duracionMinutos;
    private String genero;
    private List<Actor> actores = new ArrayList<>();

    public ContenidoAudiovisual(String titulo, int duracionMinutos, String genero) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a 0");
        }
        this.titulo = titulo.trim();
        this.duracionMinutos = duracionMinutos;
        this.genero = (genero == null || genero.trim().isEmpty()) ? "General" : genero.trim();
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public List<Actor> getActores() {
        return actores;
    }

    public void agregarActor(Actor actor) {
        if (actor != null) {
            actores.add(actor);
        }
    }

    public abstract String getTipo();

    public abstract String toCsvLine();

    public abstract String detallesEspecificos();

    public String resumenBasico() {
        return "[" + getTipo() + "] " + titulo + " (" + duracionMinutos + " min) - "
                + genero + " | Actores: " + actores;
    }
}