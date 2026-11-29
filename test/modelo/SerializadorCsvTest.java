package modelo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SerializadorCsvTest {

    @Test
    void parsearLineaPeliculaValida() {
        String linea = "PELICULA,Inception,148,Ciencia Ficcion,Warner Bros,Leonardo DiCaprio|Estadounidense";
        ContenidoAudiovisual c = SerializadorCsv.parsearLinea(linea);

        assertTrue(c instanceof Pelicula);
        assertEquals("Inception", c.getTitulo());
        assertEquals(148, c.getDuracionMinutos());
        assertEquals(1, c.getActores().size());
    }

    @Test
    void parsearLineaSerieConTemporadas() {
        String linea = "SERIE,Dark,60,Misterio,Louis Hofmann|Aleman,1#8;2#8";
        ContenidoAudiovisual c = SerializadorCsv.parsearLinea(linea);

        assertTrue(c instanceof SerieTV);
        SerieTV serie = (SerieTV) c;
        assertEquals(2, serie.getTemporadas().size());
    }

    @Test
    void parsearLineaInvalidaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> SerializadorCsv.parsearLinea(""));
        assertThrows(IllegalArgumentException.class, () -> SerializadorCsv.parsearLinea("TIPO_RARO,Algo,10,Genero"));
    }
}