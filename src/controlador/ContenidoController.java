package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import modelo.Actor;
import modelo.ContenidoAudiovisual;
import modelo.Documental;
import modelo.Investigador;
import modelo.Pelicula;
import modelo.RepositorioContenido;
import modelo.SerieTV;
import modelo.Temporada;
import vista.ConsolaVista;

public class ContenidoController {
    private RepositorioContenido repo;
    private ConsolaVista vista;
    private List<ContenidoAudiovisual> contenidos = new ArrayList<>();

    public ContenidoController(RepositorioContenido repo, ConsolaVista vista) {
        this.repo = repo;
        this.vista = vista;
    }

    public void iniciar() {
        cargarDatosIniciales();
        boolean seguir = true;

        while (seguir) {
            int op = vista.mostrarMenuYLeerOpcion();
            switch (op) {
                case 1 -> vista.mostrarContenidos(contenidos);
                case 2 -> agregarPelicula();
                case 3 -> agregarSerie();
                case 4 -> agregarDocumental();
                case 5 -> guardarDatos();
                case 6 -> cargarDatosIniciales();
                case 0 -> {
                    guardarDatos();
                    seguir = false;
                    vista.mostrarMensaje("Chao, nos vemos.");
                }
                default -> vista.mostrarError("Opción no válida.");
            }
        }
    }

    public void cargarDatosIniciales() {
        try {
            contenidos.clear();
            contenidos.addAll(repo.cargar());
            vista.mostrarMensaje("Se cargaron " + contenidos.size() + " registros.");
        } catch (IOException e) {
            vista.mostrarError("No se pudo leer el CSV: " + e.getMessage());
        }
    }

    public void guardarDatos() {
        try {
            repo.guardar(contenidos);
            vista.mostrarMensaje("Guardado en el CSV.");
        } catch (IOException e) {
            vista.mostrarError("No se pudo guardar el CSV: " + e.getMessage());
        }
    }

    public void agregarContenido(ContenidoAudiovisual c) {
        if (c == null) {
            throw new IllegalArgumentException("El contenido no puede ser nulo");
        }
        contenidos.add(c);
    }

    public List<ContenidoAudiovisual> getContenidos() {
        return contenidos;
    }

    private void agregarPelicula() {
        try {
            String titulo = vista.pedirTexto("Título: ");
            int duracion = vista.pedirEnteroPositivo("Duración (min): ");
            String genero = vista.pedirTexto("Género: ");
            String estudio = vista.pedirTexto("Estudio: ");

            Pelicula p = new Pelicula(titulo, duracion, genero, estudio);
            pedirActorSiAplica(p);
            contenidos.add(p);
            vista.mostrarMensaje("Película añadida.");
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void agregarSerie() {
        try {
            String titulo = vista.pedirTexto("Título: ");
            int duracion = vista.pedirEnteroPositivo("Duración por episodio (min): ");
            String genero = vista.pedirTexto("Género: ");

            SerieTV s = new SerieTV(titulo, duracion, genero);
            pedirActorSiAplica(s);

            int numTemp = vista.pedirEnteroPositivo("Número de temporada: ");
            int eps = vista.pedirEnteroPositivo("Cantidad de episodios: ");
            s.agregarTemporada(new Temporada(numTemp, eps));

            contenidos.add(s);
            vista.mostrarMensaje("Serie añadida.");
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void agregarDocumental() {
        try {
            String titulo = vista.pedirTexto("Título: ");
            int duracion = vista.pedirEnteroPositivo("Duración (min): ");
            String genero = vista.pedirTexto("Género: ");
            String tema = vista.pedirTexto("Tema: ");

            Documental d = new Documental(titulo, duracion, genero, tema);
            pedirActorSiAplica(d);

            String inv = vista.pedirTexto("Investigador (opcional, Enter para saltar): ");
            if (!inv.isEmpty()) {
                String esp = vista.pedirTexto("Especialidad: ");
                d.agregarInvestigador(new Investigador(inv, esp));
            }

            contenidos.add(d);
            vista.mostrarMensaje("Documental añadido.");
        } catch (IllegalArgumentException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void pedirActorSiAplica(ContenidoAudiovisual c) {
        String actor = vista.pedirTexto("Actor principal (opcional, Enter para saltar): ");
        if (!actor.isEmpty()) {
            String nac = vista.pedirTexto("Nacionalidad: ");
            c.agregarActor(new Actor(actor, nac));
        }
    }
}