import java.util.Scanner;

public class EditorTexto {
    private HistorialDocumento historial;
    private Scanner scanner;

    public EditorTexto() {
        this.historial = new HistorialDocumento("");
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        String comando = "";
        
        System.out.println("--- EDITOR DE TEXTO INTERACTIVO ---");
        System.out.println("Comandos: [escribir] para nuevo texto | [u] Undo/Deshacer | [r] Redo/Rehacer | [salir]");

        while (!comando.equalsIgnoreCase("salir")) {
            System.out.println("\n📄 DOCUMENTO ACTUAL: \"" + historial.getContenidoActual() + "\"");
            System.out.print("Ingrese comando u opcion (escribir / u / r / salir): ");
            comando = scanner.nextLine().trim();

            if (comando.equalsIgnoreCase("u")) {
                historial.deshacer();
            } else if (comando.equalsIgnoreCase("r")) {
                historial.rehacer();
            } else if (comando.equalsIgnoreCase("escribir")) {
                System.out.print("Escriba el nuevo texto a añadir: ");
                String textoNuevo = scanner.nextLine();
                String contenidoExistente = historial.getContenidoActual();
                String resultado = contenidoExistente.isEmpty() ? textoNuevo : contenidoExistente + " " + textoNuevo;
                historial.agregarEstado(resultado);
            } else if (!comando.equalsIgnoreCase("salir")) {
                System.out.println("Comando no reconocido. Intente de nuevo.");
            }
        }

        System.out.println("Saliendo del editor...");
    }
}