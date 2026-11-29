package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RepositorioContenidoCSV implements RepositorioContenido {
    private String rutaArchivo;

    public RepositorioContenidoCSV(String rutaArchivo) {
        if (rutaArchivo == null || rutaArchivo.trim().isEmpty()) {
            throw new IllegalArgumentException("La ruta del archivo no puede estar vacía");
        }
        this.rutaArchivo = rutaArchivo.trim();
    }

    @Override
    public List<ContenidoAudiovisual> cargar() throws IOException {
        List<ContenidoAudiovisual> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            if (archivo.getParentFile() != null) {
                archivo.getParentFile().mkdirs();
            }
            archivo.createNewFile();
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                try {
                    lista.add(SerializadorCsv.parsearLinea(linea));
                } catch (IllegalArgumentException e) {
                    throw new IOException("Error en la línea " + numLinea + ": " + e.getMessage());
                }
            }
        }
        return lista;
    }

    @Override
    public void guardar(List<ContenidoAudiovisual> contenidos) throws IOException {
        if (contenidos == null) {
            throw new IllegalArgumentException("La lista no puede ser nula");
        }

        File archivo = new File(rutaArchivo);
        if (archivo.getParentFile() != null) {
            archivo.getParentFile().mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (ContenidoAudiovisual c : contenidos) {
                bw.write(c.toCsvLine());
                bw.newLine();
            }
        }
    }
}