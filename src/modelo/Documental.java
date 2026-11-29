package modelo;

import java.util.ArrayList;
import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private List<Investigador> investigadores = new ArrayList<>();

    public Documental(String titulo, int duracionMinutos, String genero, String tema) {
        super(titulo, duracionMinutos, genero);
        this.tema = (tema == null || tema.trim().isEmpty()) ? "General" : tema.trim();
    }

    public String getTema() {
        return tema;
    }

    public List<Investigador> getInvestigadores() {
        return investigadores;
    }

    public void agregarInvestigador(Investigador investigador) {
        if (investigador != null) {
            investigadores.add(investigador);
        }
    }

    @Override
    public String getTipo() {
        return "DOCUMENTAL";
    }

    @Override
    public String detallesEspecificos() {
        return "Tema: " + tema + " | Investigadores: " + investigadores;
    }

    @Override
    public String toCsvLine() {
        String tituloLimpio = getTitulo().replace(",", ";");
        String generoLimpio = getGenero().replace(",", ";");
        String temaLimpio = tema.replace(",", ";");
        String actoresStr = SerializadorCsv.unirActores(getActores()).replace(",", ";");
        String invsStr = SerializadorCsv.unirInvestigadores(investigadores).replace(",", ";");

        return getTipo() + "," + tituloLimpio + "," + getDuracionMinutos() + ","
                + generoLimpio + "," + temaLimpio + "," + actoresStr + "," + invsStr;
    }
}