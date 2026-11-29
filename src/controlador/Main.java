package controlador;

import modelo.FormateadorDetallado;
import modelo.RepositorioContenido;
import modelo.RepositorioContenidoCSV;
import vista.ConsolaVista;

public class Main {
    public static void main(String[] args) {
        RepositorioContenido repositorio = new RepositorioContenidoCSV("data/contenidos.csv");
        ConsolaVista vista = new ConsolaVista(new FormateadorDetallado());
        ContenidoController controlador = new ContenidoController(repositorio, vista);
        controlador.iniciar();
    }
}