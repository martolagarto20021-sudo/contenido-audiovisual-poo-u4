package modelo;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;

    public Pelicula(String titulo, int duracionMinutos, String genero, String estudio) {
        super(titulo, duracionMinutos, genero);
        this.estudio = (estudio == null || estudio.isBlank()) ? "Independiente" : estudio.trim();
    }

    public String getEstudio() {
        return estudio;
    }

    @Override
    public String getTipo() {
        return "PELICULA";
    }

    @Override
    public String detallesEspecificos() {
        return "Estudio: " + estudio;
    }

    @Override
    public String toCsvLine() {
        String actoresStr = SerializadorCsv.unirActores(getActores());
        return String.join(",",
                getTipo(),
                escapar(getTitulo()),
                String.valueOf(getDuracionMinutos()),
                escapar(getGenero()),
                escapar(estudio),
                escapar(actoresStr)
        );
    }

    private String escapar(String texto) {
        return texto.replace(",", ";");
    }
}