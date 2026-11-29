package modelo;

import java.util.List;

public class SerializadorCsv {

    public static String unirActores(List<Actor> actores) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < actores.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(actores.get(i).toCsv());
        }
        return sb.toString();
    }

    public static String unirTemporadas(List<Temporada> temporadas) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < temporadas.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(temporadas.get(i).toCsv());
        }
        return sb.toString();
    }

    public static String unirInvestigadores(List<Investigador> investigadores) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < investigadores.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(investigadores.get(i).toCsv());
        }
        return sb.toString();
    }

    public static ContenidoAudiovisual parsearLinea(String linea) {
        if (linea == null || linea.trim().isEmpty()) {
            throw new IllegalArgumentException("La línea del CSV está vacía");
        }

        String[] partes = linea.split(",", -1);
        String tipo = partes[0].trim().toUpperCase();

        if (tipo.equals("PELICULA")) {
            return parsearPelicula(partes);
        } else if (tipo.equals("SERIE")) {
            return parsearSerie(partes);
        } else if (tipo.equals("DOCUMENTAL")) {
            return parsearDocumental(partes);
        } else {
            throw new IllegalArgumentException("Tipo no reconocido: " + tipo);
        }
    }

    private static Pelicula parsearPelicula(String[] campos) {
        if (campos.length < 5) {
            throw new IllegalArgumentException("Faltan datos en la línea de película");
        }
        String titulo = campos[1].trim();
        int duracion = Integer.parseInt(campos[2].trim());
        String genero = campos[3].trim();
        String estudio = campos[4].trim();

        Pelicula p = new Pelicula(titulo, duracion, genero, estudio);
        if (campos.length > 5 && !campos[5].trim().isEmpty()) {
            for (String item : campos[5].split(";")) {
                p.agregarActor(Actor.fromCsv(item));
            }
        }
        return p;
    }

    private static SerieTV parsearSerie(String[] campos) {
        if (campos.length < 4) {
            throw new IllegalArgumentException("Faltan datos en la línea de serie");
        }
        String titulo = campos[1].trim();
        int duracion = Integer.parseInt(campos[2].trim());
        String genero = campos[3].trim();

        SerieTV s = new SerieTV(titulo, duracion, genero);
        if (campos.length > 4 && !campos[4].trim().isEmpty()) {
            for (String item : campos[4].split(";")) {
                s.agregarActor(Actor.fromCsv(item));
            }
        }
        if (campos.length > 5 && !campos[5].trim().isEmpty()) {
            for (String item : campos[5].split(";")) {
                s.agregarTemporada(Temporada.fromCsv(item));
            }
        }
        return s;
    }

    private static Documental parsearDocumental(String[] campos) {
        if (campos.length < 5) {
            throw new IllegalArgumentException("Faltan datos en la línea de documental");
        }
        String titulo = campos[1].trim();
        int duracion = Integer.parseInt(campos[2].trim());
        String genero = campos[3].trim();
        String tema = campos[4].trim();

        Documental d = new Documental(titulo, duracion, genero, tema);
        if (campos.length > 5 && !campos[5].trim().isEmpty()) {
            for (String item : campos[5].split(";")) {
                d.agregarActor(Actor.fromCsv(item));
            }
        }
        if (campos.length > 6 && !campos[6].trim().isEmpty()) {
            for (String item : campos[6].split(";")) {
                d.agregarInvestigador(Investigador.fromCsv(item));
            }
        }
        return d;
    }
}