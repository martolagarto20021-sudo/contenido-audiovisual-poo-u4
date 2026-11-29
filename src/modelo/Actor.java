package modelo;

public class Actor {
    private String nombre;
    private String nacionalidad;

    public Actor(String nombre, String nacionalidad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del actor no puede estar vacío.");
        }
        this.nombre = nombre.trim();
        this.nacionalidad = (nacionalidad == null || nacionalidad.isBlank()) ? "Desconocida" : nacionalidad.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String toCsv() {
        return nombre + "|" + nacionalidad;
    }

    public static Actor fromCsv(String dato) {
        String[] partes = dato.split("\\|");
        String nom = partes[0];
        String nac = partes.length > 1 ? partes[1] : "Desconocida";
        return new Actor(nom, nac);
    }

    @Override
    public String toString() {
        return nombre + " (" + nacionalidad + ")";
    }
}