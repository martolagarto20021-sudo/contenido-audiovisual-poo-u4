package modelo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EntidadesTest {

    @Test
    void crearPeliculaYAgregarActorCorrectamente() {
        Pelicula p = new Pelicula("Interestelar", 169, "Ciencia Ficcion", "Paramount");
        p.agregarActor(new Actor("Matthew McConaughey", "Estadounidense"));

        assertEquals("Interestelar", p.getTitulo());
        assertEquals(169, p.getDuracionMinutos());
        assertEquals("PELICULA", p.getTipo());
        assertEquals(1, p.getActores().size());
    }

    @Test
    void crearSerieYAgregarTemporadaCorrectamente() {
        SerieTV s = new SerieTV("Breaking Bad", 47, "Drama");
        s.agregarTemporada(new Temporada(1, 7));

        assertEquals("SERIE", s.getTipo());
        assertEquals(1, s.getTemporadas().size());
        assertEquals(7, s.getTemporadas().get(0).getCantidadEpisodios());
    }

    @Test
    void crearDocumentalYAgregarInvestigadorCorrectamente() {
        Documental d = new Documental("Planeta Tierra", 50, "Naturaleza", "Ecosistemas");
        d.agregarInvestigador(new Investigador("David Attenborough", "Biologia"));

        assertEquals("DOCUMENTAL", d.getTipo());
        assertEquals("Ecosistemas", d.getTema());
        assertEquals(1, d.getInvestigadores().size());
    }

    @Test
    void lanzaExcepcionConTituloVacioODuracionInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new Pelicula("", 120, "Accion", "Fox"));
        assertThrows(IllegalArgumentException.class, () -> new Pelicula("Matrix", 0, "Accion", "Warner"));
        assertThrows(IllegalArgumentException.class, () -> new Temporada(0, 10));
    }
    
    @Test
    void crearInvestigadorYValidarDatosInvalidos() {
        Investigador inv = new Investigador("Carl Sagan", "Astronomia");
        assertEquals("Carl Sagan", inv.getNombre());
        assertEquals("Astronomia", inv.getEspecialidad());
        assertTrue(inv.toCsv().contains("Carl Sagan|Astronomia"));

        assertThrows(IllegalArgumentException.class, () -> new Investigador("  ", "Historia"));
        assertThrows(IllegalArgumentException.class, () -> new Actor("", "Ecuatoriana"));
        assertThrows(IllegalArgumentException.class, () -> new Temporada(1, 0));
    }
}