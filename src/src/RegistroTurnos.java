import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

/**
 * Ejercicio 1: Registrar turnos de atención
 *
 * JUSTIFICACIÓN DE LA ESTRUCTURA DE DATOS:
 * Se utilizó Queue (Cola) implementada con LinkedList porque:
 *
 * 1. FIFO (First In, First Out): Los usuarios deben ser atendidos en el orden
 *    exacto en que llegan, es decir, el primero en llegar es el primero en ser atendido.
 *
 * 2. Queue es la estructura ideal para simular filas o turnos en la vida real,
 *    como en bancos, hospitales o centros de servicio.
 *
 * 3. Operaciones principales:
 *    - offer() o add(): Agrega un usuario al final de la cola
 *    - poll() o remove(): Atiende y remueve al usuario del frente de la cola
 *    - peek(): Permite ver quién es el siguiente sin removerlo
 *
 * 4. LinkedList como implementación permite agregar y remover elementos
 *    de manera eficiente sin necesidad de reorganizar toda la estructura.
 */

public class RegistroTurnos {

    public static void main(String[] args) {

        // Crear la cola para almacenar los turnos de atención
        Queue<String> colaTurnos = new LinkedList<>();

        // Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Variable para controlar el menú
        int opcion = 0;

        // Contador de turnos para llevar un registro
        int numeroTurno = 1;

        System.out.println("==============================================");
        System.out.println("  SISTEMA DE REGISTRO DE TURNOS DE ATENCIÓN  ");
        System.out.println("==============================================\n");

        // Menú principal del sistema
        while (opcion != 5) {

            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar nuevo turno");
            System.out.println("2. Atender siguiente turno");
            System.out.println("3. Ver siguiente en la fila");
            System.out.println("4. Ver todos los turnos pendientes");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            System.out.println(); // Línea en blanco para mejor visualización

            switch (opcion) {

                case 1:
                    // REGISTRAR NUEVO TURNO
                    System.out.print("Ingrese el nombre del usuario: ");
                    String nombreUsuario = scanner.nextLine();

                    // Agregar el usuario a la cola con su número de turno
                    String nuevoTurno = "Turno #" + numeroTurno + " - " + nombreUsuario;
                    colaTurnos.offer(nuevoTurno); // offer() agrega al final de la cola

                    System.out.println("✓ Turno registrado exitosamente: " + nuevoTurno);
                    System.out.println("  Posición en la fila: " + colaTurnos.size());

                    numeroTurno++; // Incrementar el contador de turnos
                    break;

                case 2:
                    // ATENDER SIGUIENTE TURNO
                    if (colaTurnos.isEmpty()) {
                        System.out.println("✗ No hay turnos pendientes por atender.");
                    } else {
                        // poll() remueve y retorna el elemento al frente de la cola
                        String turnoAtendido = colaTurnos.poll();
                        System.out.println("✓ Atendiendo: " + turnoAtendido);
                        System.out.println("  Turnos restantes: " + colaTurnos.size());
                    }
                    break;

                case 3:
                    // VER SIGUIENTE EN LA FILA
                    if (colaTurnos.isEmpty()) {
                        System.out.println("✗ No hay turnos en espera.");
                    } else {
                        // peek() retorna el elemento al frente sin removerlo
                        String siguienteTurno = colaTurnos.peek();
                        System.out.println("→ Siguiente turno: " + siguienteTurno);
                    }
                    break;

                case 4:
                    // VER TODOS LOS TURNOS PENDIENTES
                    if (colaTurnos.isEmpty()) {
                        System.out.println("✗ No hay turnos pendientes.");
                    } else {
                        System.out.println("--- TURNOS PENDIENTES ---");
                        System.out.println("Total de personas en espera: " + colaTurnos.size());
                        System.out.println();

                        int posicion = 1;
                        // Iterar sobre la cola sin modificarla
                        for (String turnoEnFila : colaTurnos) {
                            System.out.println(posicion + ". " + turnoEnFila);
                            posicion++;
                        }
                    }
                    break;

                case 5:
                    // SALIR
                    System.out.println("==============================================");
                    System.out.println("Gracias por usar el sistema de turnos.");
                    System.out.println("Turnos atendidos hoy: " + (numeroTurno - 1 - colaTurnos.size()));
                    System.out.println("==============================================");
                    break;

                default:
                    System.out.println("✗ Opción inválida. Por favor, seleccione una opción del 1 al 5.");
                    break;
            }
        }

        // Cerrar el scanner
        scanner.close();
    }
}
