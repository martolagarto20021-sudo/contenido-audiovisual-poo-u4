package modelo;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class RepositorioContenidoCSVTest {

    @Test
    void guardarYCargarContenidosEnArchivoTemporal() throws IOException {
        File temp = File.createTempFile("prueba_contenidos_", ".csv");
        temp.deleteOnExit();

        RepositorioContenidoCSV repo = new RepositorioContenidoCSV(temp.getAbsolutePath());

        List<ContenidoAudiovisual> originales = new ArrayList<>();
        originales.add(new Pelicula("Dune", 155, "Ciencia Ficcion", "Legendary"));
        originales.add(new Documental("Nuestro Planeta", 49, "Naturaleza", "Clima"));

        repo.guardar(originales);
        List<ContenidoAudiovisual> cargados = repo.cargar();

        assertEquals(2, cargados.size());
        assertEquals("Dune", cargados.get(0).getTitulo());
        assertEquals("Nuestro Planeta", cargados.get(1).getTitulo());
    }

    @Test
    void rutaVaciaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new RepositorioContenidoCSV("   "));
    }
}