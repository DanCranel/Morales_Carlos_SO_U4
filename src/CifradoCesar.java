import java.util.Scanner;

public class CifradoCesar {

    // Método para encriptar usando cifrado César
	
    public static String encriptar(String texto, int clave) {
        StringBuilder resultado = new StringBuilder();

        for (char c : texto.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                char nuevo = (char) ((c - 'A' + clave) % 26 + 'A');
                resultado.append(nuevo);
            } else if (c >= 'a' && c <= 'z') {
                char nuevo = (char) ((c - 'a' + clave) % 26 + 'a');
                resultado.append(nuevo);
            } else {
                resultado.append(c);
            }
        }
        return resultado.toString();
    }

    // Método para desencriptar usando cifrado César
    public static String desencriptar(String textoEncriptado, int clave) {
        return encriptar(textoEncriptado, 26 - (clave % 26));
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("==============================================");
            System.out.println("         BIENVENIDO AL SISTEMA DE");
            System.out.println("     ENCRIPTACIÓN Y DESENCRIPTACIÓN CÉSAR");
            System.out.println("==============================================");
            System.out.println("   • Ingrese un texto y el número de posiciones que desea correr cada letra");
            System.out.println("   • Puede encriptar o recuperar el texto original");
            System.out.println("   • Algoritmo de cifrado utilizado desde tiempos de Julio César");
            System.out.println("==============================================\n");

            System.out.print("Ingrese el texto: ");
            String texto = scanner.nextLine();

            System.out.print("Ingrese posiciones que desea correr cada letra: ");
            int clave = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            System.out.println("\nSeleccione la opción deseada:");
            System.out.println("1. Encriptar texto");
            System.out.println("2. Desencriptar texto");
            System.out.print("Opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            System.out.println("\n------------------------------------");

            if (opcion == 1) {
                String encriptado = encriptar(texto, clave);
                System.out.println("Texto encriptado: " + encriptado);
            } else if (opcion == 2) {
                String desencriptado = desencriptar(texto, clave);
                System.out.println("Texto desencriptado: " + desencriptado);
            } else {
                System.out.println("❌ Opción no válida.");
            }

            System.out.println("------------------------------------\n");

            // Preguntar si quiere reiniciar
            System.out.print("¿Desea realizar otra operación? (s/n): ");
            String respuesta = scanner.nextLine().trim().toLowerCase();

            if (!respuesta.equals("s")) {
                continuar = false;
                System.out.println("\nGracias por usar el encriptador César.");
                System.out.println("Programa finalizado.");
            }

            System.out.println();
        }

        scanner.close();
    }
}
