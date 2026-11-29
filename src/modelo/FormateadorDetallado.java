package modelo;

public class FormateadorDetallado implements FormateadorContenido {
    @Override
    public String formatear(ContenidoAudiovisual contenido) {
        return contenido.resumenBasico() + " | " + contenido.detallesEspecificos();
    }
}