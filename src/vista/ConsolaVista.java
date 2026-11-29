package vista;

import java.util.List;
import java.util.Scanner;
import modelo.ContenidoAudiovisual;
import modelo.FormateadorContenido;

public class ConsolaVista {
    private Scanner sc = new Scanner(System.in);
    private FormateadorContenido formateador;

    public ConsolaVista(FormateadorContenido formateador) {
        this.formateador = formateador;
    }

    public int mostrarMenuYLeerOpcion() {
        System.out.println("\n--- MENU CONTENIDO AUDIOVISUAL ---");
        System.out.println("1. Ver contenidos");
        System.out.println("2. Agregar película");
        System.out.println("3. Agregar serie");
        System.out.println("4. Agregar documental");
        System.out.println("5. Guardar en CSV");
        System.out.println("6. Recargar desde CSV");
        System.out.println("0. Salir");
        System.out.print("Opción: ");

        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {
        if (contenidos.isEmpty()) {
            System.out.println("Todavía no hay contenidos cargados.");
            return;
        }
        System.out.println("\nLista de contenidos:");
        for (int i = 0; i < contenidos.size(); i++) {
            System.out.println((i + 1) + ". " + formateador.formatear(contenidos.get(i)));
        }
    }

    public String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    public int pedirEnteroPositivo(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int num = Integer.parseInt(sc.nextLine().trim());
                if (num > 0) {
                    return num;
                }
                System.out.println("Pon un número mayor a 0.");
            } catch (NumberFormatException e) {
                System.out.println("Eso no es un número válido, intenta de nuevo.");
            }
        }
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }

    public void mostrarError(String err) {
        System.out.println("Error: " + err);
    }
}