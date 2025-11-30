import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * Ejercicio 2: Guardar nombres sin duplicados
 *
 * JUSTIFICACIÓN DE LA ESTRUCTURA DE DATOS:
 * Se utilizó HashSet porque:
 *
 * 1. NO PERMITE DUPLICADOS: HashSet automáticamente rechaza elementos duplicados.
 *    Si intentas agregar un elemento que ya existe, simplemente no lo agrega.
 *
 * 2. BÚSQUEDA RÁPIDA: Permite verificar si un nombre ya existe de forma muy eficiente
 *    (tiempo constante O(1) en promedio), ideal para validar participantes.
 *
 * 3. IMPLEMENTA LA INTERFAZ SET: Set es la interfaz perfecta para colecciones
 *    que no deben tener elementos repetidos.
 *
 * 4. VENTAJAS SOBRE OTRAS ESTRUCTURAS:
 *    - ArrayList: Permitiría duplicados y la búsqueda sería más lenta O(n)
 *    - TreeSet: Mantiene orden pero es más lento para agregar/buscar
 *    - HashSet: Balance perfecto entre velocidad y prevención de duplicados
 *
 * 5. CASO DE USO IDEAL: Listas de participantes, inscripciones, registros
 *    donde cada persona debe aparecer solo una vez.
 */

public class GuardarNombres {

    public static void main(String[] args) {

        // Crear el HashSet para almacenar nombres sin duplicados
        Set<String> participantes = new HashSet<>();

        // Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Variable para controlar el menú
        int opcion = 0;

        System.out.println("==============================================");
        System.out.println("  REGISTRO DE PARTICIPANTES - ACTIVIDAD ESCOLAR");
        System.out.println("==============================================");
        System.out.println("Sistema que NO permite nombres duplicados\n");

        // Menú principal del sistema
        while (opcion != 6) {

            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar nuevo participante");
            System.out.println("2. Verificar si un participante está registrado");
            System.out.println("3. Eliminar un participante");
            System.out.println("4. Mostrar todos los participantes");
            System.out.println("5. Mostrar total de participantes");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            System.out.println(); // Línea en blanco para mejor visualización

            switch (opcion) {

                case 1:
                    // REGISTRAR NUEVO PARTICIPANTE
                    System.out.print("Ingrese el nombre del participante: ");
                    String nuevoNombre = scanner.nextLine().trim(); // trim() elimina espacios en blanco

                    // Validar que el nombre no esté vacío
                    if (nuevoNombre.isEmpty()) {
                        System.out.println("✗ Error: El nombre no puede estar vacío.");
                        break;
                    }

                    // Intentar agregar el participante al HashSet
                    // add() retorna true si se agregó, false si ya existía
                    boolean agregado = participantes.add(nuevoNombre);

                    if (agregado) {
                        System.out.println("✓ Participante registrado exitosamente: " + nuevoNombre);
                        System.out.println("  Total de participantes: " + participantes.size());
                    } else {
                        System.out.println("✗ Error: El participante '" + nuevoNombre + "' ya está registrado.");
                        System.out.println("  No se permiten duplicados en la lista.");
                    }
                    break;

                case 2:
                    // VERIFICAR SI UN PARTICIPANTE ESTÁ REGISTRADO
                    System.out.print("Ingrese el nombre a buscar: ");
                    String nombreBuscar = scanner.nextLine().trim();

                    // contains() verifica si el elemento existe en el Set
                    // Es una operación muy rápida O(1)
                    if (participantes.contains(nombreBuscar)) {
                        System.out.println("✓ El participante '" + nombreBuscar + "' SÍ está registrado.");
                    } else {
                        System.out.println("✗ El participante '" + nombreBuscar + "' NO está registrado.");
                    }
                    break;

                case 3:
                    // ELIMINAR UN PARTICIPANTE
                    if (participantes.isEmpty()) {
                        System.out.println("✗ No hay participantes registrados para eliminar.");
                    } else {
                        System.out.print("Ingrese el nombre del participante a eliminar: ");
                        String nombreEliminar = scanner.nextLine().trim();

                        // remove() elimina el elemento y retorna true si existía
                        boolean eliminado = participantes.remove(nombreEliminar);

                        if (eliminado) {
                            System.out.println("✓ Participante eliminado exitosamente: " + nombreEliminar);
                            System.out.println("  Total de participantes: " + participantes.size());
                        } else {
                            System.out.println("✗ Error: El participante '" + nombreEliminar + "' no está en la lista.");
                        }
                    }
                    break;

                case 4:
                    // MOSTRAR TODOS LOS PARTICIPANTES
                    if (participantes.isEmpty()) {
                        System.out.println("✗ No hay participantes registrados.");
                    } else {
                        System.out.println("--- LISTA DE PARTICIPANTES ---");
                        System.out.println("Total: " + participantes.size() + " participante(s)");
                        System.out.println();

                        int contador = 1;
                        // Iterar sobre el HashSet
                        // Nota: HashSet no garantiza un orden específico
                        for (String nombre : participantes) {
                            System.out.println(contador + ". " + nombre);
                            contador++;
                        }

                        System.out.println("\nNota: Los nombres pueden aparecer en cualquier orden.");
                        System.out.println("HashSet no mantiene orden de inserción.");
                    }
                    break;

                case 5:
                    // MOSTRAR TOTAL DE PARTICIPANTES
                    System.out.println("--- ESTADÍSTICAS ---");
                    System.out.println("Total de participantes registrados: " + participantes.size());

                    if (participantes.isEmpty()) {
                        System.out.println("Estado: La lista está vacía.");
                    } else {
                        System.out.println("Estado: Hay participantes registrados.");
                    }
                    break;

                case 6:
                    // SALIR
                    System.out.println("==============================================");
                    System.out.println("Cerrando sistema de registro...");
                    System.out.println("Participantes registrados hoy: " + participantes.size());

                    if (!participantes.isEmpty()) {
                        System.out.println("\nLista final de participantes:");
                        int num = 1;
                        for (String nombre : participantes) {
                            System.out.println("  " + num + ". " + nombre);
                            num++;
                        }
                    }

                    System.out.println("\n¡Gracias por usar el sistema!");
                    System.out.println("==============================================");
                    break;

                default:
                    System.out.println("✗ Opción inválida. Por favor, seleccione una opción del 1 al 6.");
                    break;
            }
        }

        // Cerrar el scanner
        scanner.close();
    }
}
