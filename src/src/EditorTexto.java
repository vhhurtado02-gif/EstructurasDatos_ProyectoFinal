import java.util.LinkedList;
import java.util.Scanner;

/**
 * Ejercicio 4: Insertar elementos en medio frecuentemente
 *
 * JUSTIFICACIÓN DE LA ESTRUCTURA DE DATOS:
 * Se utilizó LinkedList porque:
 *
 * 1. INSERCIONES EFICIENTES EN CUALQUIER POSICIÓN: LinkedList permite insertar
 *    elementos en el medio de la lista sin necesidad de reorganizar todos los demás
 *    elementos, a diferencia de ArrayList.
 *
 * 2. CÓMO FUNCIONA LinkedList:
 *    - Cada elemento (nodo) contiene datos y referencias al siguiente y anterior nodo
 *    - Para insertar en medio: solo se modifican las referencias de los nodos adyacentes
 *    - NO necesita mover todos los elementos posteriores como en un array
 *
 * 3. VENTAJAS SOBRE ARRAYLIST:
 *    - ArrayList: Al insertar en medio, debe mover todos los elementos posteriores O(n)
 *    - LinkedList: Solo modifica referencias de nodos adyacentes O(1) si ya estás en la posición
 *
 * 4. IDEAL PARA EDICIÓN DE TEXTO:
 *    - Insertar palabras en medio del texto es frecuente
 *    - Eliminar palabras sin reorganizar toda la estructura
 *    - Modificar contenido dinámicamente
 *
 * 5. MÉTODOS PRINCIPALES:
 *    - add(index, elemento): Inserta en posición específica
 *    - addFirst(elemento): Inserta al inicio
 *    - addLast(elemento): Inserta al final
 *    - remove(index): Elimina en posición específica
 *    - set(index, elemento): Reemplaza elemento
 *
 * 6. CASO DE USO: Editores de texto, listas de reproducción, historial de navegación,
 *    cualquier aplicación donde se inserte/elimine frecuentemente en posiciones intermedias.
 */

public class EditorTexto {

    public static void main(String[] args) {

        // Crear LinkedList para almacenar las palabras del texto
        LinkedList<String> texto = new LinkedList<>();

        // Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Variable para controlar el menú
        int opcion = 0;

        System.out.println("==============================================");
        System.out.println("      EDITOR DE TEXTO SIMPLE - PALABRAS      ");
        System.out.println("==============================================");
        System.out.println("Sistema optimizado para inserciones frecuentes\n");

        // Menú principal del sistema
        while (opcion != 9) {

            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Insertar palabra al inicio");
            System.out.println("2. Insertar palabra al final");
            System.out.println("3. Insertar palabra en posición específica");
            System.out.println("4. Eliminar palabra por posición");
            System.out.println("5. Reemplazar palabra en posición");
            System.out.println("6. Mostrar texto completo");
            System.out.println("7. Buscar una palabra");
            System.out.println("8. Contar palabras");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            System.out.println(); // Línea en blanco para mejor visualización

            switch (opcion) {

                case 1:
                    // INSERTAR PALABRA AL INICIO
                    System.out.print("Ingrese la palabra a insertar al inicio: ");
                    String palabraInicio = scanner.nextLine().trim();

                    if (palabraInicio.isEmpty()) {
                        System.out.println("✗ Error: La palabra no puede estar vacía.");
                        break;
                    }

                    // addFirst() inserta al inicio de la lista de forma eficiente
                    texto.addFirst(palabraInicio);
                    System.out.println("✓ Palabra insertada al inicio: '" + palabraInicio + "'");
                    System.out.println("  Total de palabras: " + texto.size());
                    mostrarTextoResumen(texto);
                    break;

                case 2:
                    // INSERTAR PALABRA AL FINAL
                    System.out.print("Ingrese la palabra a insertar al final: ");
                    String palabraFinal = scanner.nextLine().trim();

                    if (palabraFinal.isEmpty()) {
                        System.out.println("✗ Error: La palabra no puede estar vacía.");
                        break;
                    }

                    // addLast() o add() inserta al final de la lista
                    texto.addLast(palabraFinal);
                    System.out.println("✓ Palabra insertada al final: '" + palabraFinal + "'");
                    System.out.println("  Total de palabras: " + texto.size());
                    mostrarTextoResumen(texto);
                    break;

                case 3:
                    // INSERTAR PALABRA EN POSICIÓN ESPECÍFICA
                    if (texto.isEmpty()) {
                        System.out.println("⚠ El texto está vacío. Use opción 1 o 2 para agregar la primera palabra.");
                        break;
                    }

                    System.out.println("Texto actual tiene " + texto.size() + " palabra(s)");
                    mostrarTextoNumerado(texto);

                    System.out.print("\nIngrese la posición donde insertar (1-" + (texto.size() + 1) + "): ");
                    int posicionInsertar = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    // Validar posición (convertir de 1-indexed a 0-indexed)
                    if (posicionInsertar < 1 || posicionInsertar > texto.size() + 1) {
                        System.out.println("✗ Error: Posición inválida. Debe estar entre 1 y " + (texto.size() + 1));
                        break;
                    }

                    System.out.print("Ingrese la palabra a insertar: ");
                    String palabraMedia = scanner.nextLine().trim();

                    if (palabraMedia.isEmpty()) {
                        System.out.println("✗ Error: La palabra no puede estar vacía.");
                        break;
                    }

                    // add(index, elemento) inserta en la posición específica
                    // Los elementos posteriores se desplazan, pero en LinkedList esto es eficiente
                    texto.add(posicionInsertar - 1, palabraMedia);
                    System.out.println("✓ Palabra insertada en posición " + posicionInsertar + ": '" + palabraMedia + "'");
                    System.out.println("  Total de palabras: " + texto.size());
                    mostrarTextoResumen(texto);
                    break;

                case 4:
                    // ELIMINAR PALABRA POR POSICIÓN
                    if (texto.isEmpty()) {
                        System.out.println("✗ El texto está vacío. No hay palabras para eliminar.");
                        break;
                    }

                    System.out.println("Texto actual:");
                    mostrarTextoNumerado(texto);

                    System.out.print("\nIngrese la posición de la palabra a eliminar (1-" + texto.size() + "): ");
                    int posicionEliminar = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    if (posicionEliminar < 1 || posicionEliminar > texto.size()) {
                        System.out.println("✗ Error: Posición inválida. Debe estar entre 1 y " + texto.size());
                        break;
                    }

                    // remove(index) elimina el elemento en la posición específica
                    String palabraEliminada = texto.remove(posicionEliminar - 1);
                    System.out.println("✓ Palabra eliminada: '" + palabraEliminada + "'");
                    System.out.println("  Total de palabras: " + texto.size());

                    if (!texto.isEmpty()) {
                        mostrarTextoResumen(texto);
                    }
                    break;

                case 5:
                    // REEMPLAZAR PALABRA EN POSICIÓN
                    if (texto.isEmpty()) {
                        System.out.println("✗ El texto está vacío. No hay palabras para reemplazar.");
                        break;
                    }

                    System.out.println("Texto actual:");
                    mostrarTextoNumerado(texto);

                    System.out.print("\nIngrese la posición de la palabra a reemplazar (1-" + texto.size() + "): ");
                    int posicionReemplazar = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    if (posicionReemplazar < 1 || posicionReemplazar > texto.size()) {
                        System.out.println("✗ Error: Posición inválida. Debe estar entre 1 y " + texto.size());
                        break;
                    }

                    String palabraActual = texto.get(posicionReemplazar - 1);
                    System.out.println("Palabra actual en posición " + posicionReemplazar + ": '" + palabraActual + "'");

                    System.out.print("Ingrese la nueva palabra: ");
                    String palabraNueva = scanner.nextLine().trim();

                    if (palabraNueva.isEmpty()) {
                        System.out.println("✗ Error: La palabra no puede estar vacía.");
                        break;
                    }

                    // set(index, elemento) reemplaza el elemento en la posición
                    texto.set(posicionReemplazar - 1, palabraNueva);
                    System.out.println("✓ Palabra reemplazada: '" + palabraActual + "' → '" + palabraNueva + "'");
                    mostrarTextoResumen(texto);
                    break;

                case 6:
                    // MOSTRAR TEXTO COMPLETO
                    if (texto.isEmpty()) {
                        System.out.println("✗ El texto está vacío.");
                    } else {
                        System.out.println("--- TEXTO COMPLETO ---");
                        System.out.println("Total de palabras: " + texto.size());
                        System.out.println();

                        // Mostrar numerado
                        mostrarTextoNumerado(texto);

                        // Mostrar como oración
                        System.out.println("\nTexto como oración:");
                        System.out.println("\"" + String.join(" ", texto) + "\"");
                    }
                    break;

                case 7:
                    // BUSCAR UNA PALABRA
                    if (texto.isEmpty()) {
                        System.out.println("✗ El texto está vacío. No hay palabras para buscar.");
                        break;
                    }

                    System.out.print("Ingrese la palabra a buscar: ");
                    String palabraBuscar = scanner.nextLine().trim();

                    // Buscar todas las ocurrencias de la palabra
                    boolean encontrada = false;
                    System.out.println("\nResultados de búsqueda para '" + palabraBuscar + "':");

                    for (int i = 0; i < texto.size(); i++) {
                        if (texto.get(i).equalsIgnoreCase(palabraBuscar)) {
                            System.out.println("  ✓ Encontrada en posición " + (i + 1));
                            encontrada = true;
                        }
                    }

                    if (!encontrada) {
                        System.out.println("  ✗ La palabra '" + palabraBuscar + "' no se encuentra en el texto.");
                    }
                    break;

                case 8:
                    // CONTAR PALABRAS
                    System.out.println("--- ESTADÍSTICAS DEL TEXTO ---");

                    if (texto.isEmpty()) {
                        System.out.println("El texto está vacío (0 palabras)");
                    } else {
                        System.out.println("Total de palabras: " + texto.size());
                        System.out.println("Primera palabra: '" + texto.getFirst() + "'");
                        System.out.println("Última palabra: '" + texto.getLast() + "'");

                        // Contar caracteres totales
                        int totalCaracteres = 0;
                        for (String palabra : texto) {
                            totalCaracteres += palabra.length();
                        }
                        System.out.println("Total de caracteres (sin espacios): " + totalCaracteres);
                        System.out.println("Promedio de caracteres por palabra: " +
                                String.format("%.1f", (double) totalCaracteres / texto.size()));
                    }
                    break;

                case 9:
                    // SALIR
                    System.out.println("==============================================");
                    System.out.println("Cerrando editor de texto...");

                    if (!texto.isEmpty()) {
                        System.out.println("\nTexto final:");
                        System.out.println("\"" + String.join(" ", texto) + "\"");
                        System.out.println("\nTotal de palabras: " + texto.size());
                    } else {
                        System.out.println("No se guardó ningún texto.");
                    }

                    System.out.println("\n¡Gracias por usar el editor!");
                    System.out.println("==============================================");
                    break;

                default:
                    System.out.println("✗ Opción inválida. Por favor, seleccione una opción del 1 al 9.");
                    break;
            }
        }

        // Cerrar el scanner
        scanner.close();
    }

    /**
     * Método auxiliar para mostrar un resumen del texto
     * @param texto LinkedList con las palabras
     */
    private static void mostrarTextoResumen(LinkedList<String> texto) {
        System.out.println("  Texto actual: \"" + String.join(" ", texto) + "\"");
    }

    /**
     * Método auxiliar para mostrar el texto numerado
     * @param texto LinkedList con las palabras
     */
    private static void mostrarTextoNumerado(LinkedList<String> texto) {
        for (int i = 0; i < texto.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + texto.get(i));
        }
    }
}
