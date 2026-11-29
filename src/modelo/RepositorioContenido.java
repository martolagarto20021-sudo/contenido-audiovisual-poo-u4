package modelo;

import java.io.IOException;
import java.util.List;

public interface RepositorioContenido {
    List<ContenidoAudiovisual> cargar() throws IOException;
    void guardar(List<ContenidoAudiovisual> contenidos) throws IOException;
}