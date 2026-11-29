package modelo;

public class Investigador {
    private String nombre;
    private String especialidad;

    public Investigador(String nombre, String especialidad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del investigador no puede estar vacío.");
        }
        this.nombre = nombre.trim();
        this.especialidad = (especialidad == null || especialidad.isBlank()) ? "General" : especialidad.trim();
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String toCsv() {
        return nombre + "|" + especialidad;
    }

    public static Investigador fromCsv(String dato) {
        String[] partes = dato.split("\\|");
        String nom = partes[0];
        String esp = partes.length > 1 ? partes[1] : "General";
        return new Investigador(nom, esp);
    }

    @Override
    public String toString() {
        return nombre + " [" + especialidad + "]";
    }
}