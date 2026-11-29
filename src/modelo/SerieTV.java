package modelo;

import java.util.ArrayList;
import java.util.List;

public class SerieTV extends ContenidoAudiovisual {
    private List<Temporada> temporadas = new ArrayList<>();

    public SerieTV(String titulo, int duracionMinutos, String genero) {
        super(titulo, duracionMinutos, genero);
    }

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    public void agregarTemporada(Temporada temporada) {
        if (temporada != null) {
            temporadas.add(temporada);
        }
    }

    @Override
    public String getTipo() {
        return "SERIE";
    }

    @Override
    public String detallesEspecificos() {
        return "Temporadas: " + temporadas;
    }

    @Override
    public String toCsvLine() {
        // Evitamos comas en los textos para no romper las columnas del CSV
        String tituloLimpio = getTitulo().replace(",", ";");
        String generoLimpio = getGenero().replace(",", ";");
        String actoresStr = SerializadorCsv.unirActores(getActores()).replace(",", ";");
        String tempsStr = SerializadorCsv.unirTemporadas(temporadas).replace(",", ";");

        return getTipo() + "," + tituloLimpio + "," + getDuracionMinutos() + ","
                + generoLimpio + "," + actoresStr + "," + tempsStr;
    }
}