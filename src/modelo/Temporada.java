package modelo;

public class Temporada {
    private int numero;
    private int cantidadEpisodios;

    public Temporada(int numero, int cantidadEpisodios) {
        if (numero <= 0 || cantidadEpisodios <= 0) {
            throw new IllegalArgumentException("El número de temporada y episodios deben ser mayores a 0.");
        }
        this.numero = numero;
        this.cantidadEpisodios = cantidadEpisodios;
    }

    public int getNumero() {
        return numero;
    }

    public int getCantidadEpisodios() {
        return cantidadEpisodios;
    }

    public String toCsv() {
        return numero + "#" + cantidadEpisodios;
    }

    public static Temporada fromCsv(String dato) {
        String[] partes = dato.split("#");
        int num = Integer.parseInt(partes[0].trim());
        int eps = Integer.parseInt(partes[1].trim());
        return new Temporada(num, eps);
    }

    @Override
    public String toString() {
        return "Temporada " + numero + " (" + cantidadEpisodios + " eps)";
    }
}