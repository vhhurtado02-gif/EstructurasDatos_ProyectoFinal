import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Ejercicio 3: Consultar edades por nombre
 *
 * JUSTIFICACIÓN DE LA ESTRUCTURA DE DATOS:
 * Se utilizó HashMap porque:
 *
 * 1. ASOCIACIÓN CLAVE-VALOR: HashMap permite asociar una clave (nombre) con un valor (edad).
 *    Cada nombre está vinculado directamente con su edad correspondiente.
 *
 * 2. BÚSQUEDA MUY RÁPIDA: Consultar la edad de una persona por su nombre es
 *    extremadamente eficiente O(1) en promedio, ideal para consultas frecuentes.
 *
 * 3. CLAVES ÚNICAS: No permite nombres duplicados como claves. Si intentas agregar
 *    el mismo nombre dos veces, simplemente actualiza el valor (edad).
 *
 * 4. VENTAJAS SOBRE OTRAS ESTRUCTURAS:
 *    - ArrayList: Necesitarías dos listas paralelas (nombres y edades), complejo y propenso a errores
 *    - TreeMap: Mantiene orden alfabético pero es más lento para consultas
 *    - HashMap: Balance perfecto entre velocidad y funcionalidad
 *
 * 5. CASO DE USO IDEAL: Diccionarios, directorios, bases de datos simples,
 *    cualquier situación donde necesites buscar información por una clave específica.
 *
 * 6. MÉTODOS PRINCIPALES:
 *    - put(clave, valor): Agrega o actualiza un par clave-valor
 *    - get(clave): Obtiene el valor asociado a una clave
 *    - containsKey(clave): Verifica si existe una clave
 *    - remove(clave): Elimina un par clave-valor
 */

public class ConsultarEdades {

    public static void main(String[] args) {

        // Crear el HashMap para almacenar nombres (clave) y edades (valor)
        Map<String, Integer> registroEdades = new HashMap<>();

        // Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);

        // Variable para controlar el menú
        int opcion = 0;

        System.out.println("==============================================");
        System.out.println("      SISTEMA DE CONSULTA DE EDADES          ");
        System.out.println("==============================================");
        System.out.println("Asocia nombres con edades para consulta rápida\n");

        // Menú principal del sistema
        while (opcion != 7) {

            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Registrar persona (nombre y edad)");
            System.out.println("2. Consultar edad por nombre");
            System.out.println("3. Actualizar edad de una persona");
            System.out.println("4. Eliminar registro de una persona");
            System.out.println("5. Mostrar todas las personas registradas");
            System.out.println("6. Mostrar estadísticas");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            System.out.println(); // Línea en blanco para mejor visualización

            switch (opcion) {

                case 1:
                    // REGISTRAR PERSONA (NOMBRE Y EDAD)
                    System.out.print("Ingrese el nombre de la persona: ");
                    String nombreRegistrar = scanner.nextLine().trim();

                    // Validar que el nombre no esté vacío
                    if (nombreRegistrar.isEmpty()) {
                        System.out.println("✗ Error: El nombre no puede estar vacío.");
                        break;
                    }

                    System.out.print("Ingrese la edad de " + nombreRegistrar + ": ");
                    int edadRegistrar = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    // Validar que la edad sea positiva
                    if (edadRegistrar < 0 || edadRegistrar > 150) {
                        System.out.println("✗ Error: La edad debe estar entre 0 y 150 años.");
                        break;
                    }

                    // Verificar si el nombre ya existe
                    if (registroEdades.containsKey(nombreRegistrar)) {
                        System.out.println("⚠ Advertencia: '" + nombreRegistrar + "' ya está registrado.");
                        System.out.println("  Edad actual: " + registroEdades.get(nombreRegistrar) + " años");
                        System.out.print("  ¿Desea actualizar la edad? (s/n): ");
                        String respuesta = scanner.nextLine().toLowerCase();

                        if (!respuesta.equals("s")) {
                            System.out.println("  Operación cancelada.");
                            break;
                        }
                    }

                    // put() agrega el par clave-valor o actualiza si ya existe
                    registroEdades.put(nombreRegistrar, edadRegistrar);
                    System.out.println("✓ Registro exitoso: " + nombreRegistrar + " - " + edadRegistrar + " años");
                    System.out.println("  Total de personas registradas: " + registroEdades.size());
                    break;

                case 2:
                    // CONSULTAR EDAD POR NOMBRE
                    if (registroEdades.isEmpty()) {
                        System.out.println("✗ No hay personas registradas en el sistema.");
                        break;
                    }

                    System.out.print("Ingrese el nombre a consultar: ");
                    String nombreConsultar = scanner.nextLine().trim();

                    // get() retorna el valor asociado a la clave
                    // Si la clave no existe, retorna null
                    if (registroEdades.containsKey(nombreConsultar)) {
                        int edad = registroEdades.get(nombreConsultar);
                        System.out.println("✓ " + nombreConsultar + " tiene " + edad + " años.");
                    } else {
                        System.out.println("✗ '" + nombreConsultar + "' no está registrado en el sistema.");
                    }
                    break;

                case 3:
                    // ACTUALIZAR EDAD DE UNA PERSONA
                    if (registroEdades.isEmpty()) {
                        System.out.println("✗ No hay personas registradas para actualizar.");
                        break;
                    }

                    System.out.print("Ingrese el nombre de la persona a actualizar: ");
                    String nombreActualizar = scanner.nextLine().trim();

                    if (!registroEdades.containsKey(nombreActualizar)) {
                        System.out.println("✗ '" + nombreActualizar + "' no está registrado en el sistema.");
                        break;
                    }

                    System.out.println("  Edad actual: " + registroEdades.get(nombreActualizar) + " años");
                    System.out.print("  Ingrese la nueva edad: ");
                    int nuevaEdad = scanner.nextInt();
                    scanner.nextLine(); // Limpiar buffer

                    if (nuevaEdad < 0 || nuevaEdad > 150) {
                        System.out.println("✗ Error: La edad debe estar entre 0 y 150 años.");
                        break;
                    }

                    registroEdades.put(nombreActualizar, nuevaEdad);
                    System.out.println("✓ Edad actualizada exitosamente: " + nombreActualizar + " - " + nuevaEdad + " años");
                    break;

                case 4:
                    // ELIMINAR REGISTRO DE UNA PERSONA
                    if (registroEdades.isEmpty()) {
                        System.out.println("✗ No hay personas registradas para eliminar.");
                        break;
                    }

                    System.out.print("Ingrese el nombre de la persona a eliminar: ");
                    String nombreEliminar = scanner.nextLine().trim();

                    // remove() elimina el par clave-valor y retorna el valor
                    // Si la clave no existe, retorna null
                    Integer edadEliminada = registroEdades.remove(nombreEliminar);

                    if (edadEliminada != null) {
                        System.out.println("✓ Registro eliminado: " + nombreEliminar + " (" + edadEliminada + " años)");
                        System.out.println("  Total de personas registradas: " + registroEdades.size());
                    } else {
                        System.out.println("✗ '" + nombreEliminar + "' no está registrado en el sistema.");
                    }
                    break;

                case 5:
                    // MOSTRAR TODAS LAS PERSONAS REGISTRADAS
                    if (registroEdades.isEmpty()) {
                        System.out.println("✗ No hay personas registradas.");
                    } else {
                        System.out.println("--- REGISTRO COMPLETO DE PERSONAS ---");
                        System.out.println("Total: " + registroEdades.size() + " persona(s)\n");

                        int contador = 1;
                        // Iterar sobre el HashMap usando entrySet()
                        // Cada entrada contiene una clave y un valor
                        for (Map.Entry<String, Integer> entrada : registroEdades.entrySet()) {
                            String nombre = entrada.getKey();
                            Integer edad = entrada.getValue();
                            System.out.println(contador + ". " + nombre + " - " + edad + " años");
                            contador++;
                        }

                        System.out.println("\nNota: Los registros pueden aparecer en cualquier orden.");
                    }
                    break;

                case 6:
                    // MOSTRAR ESTADÍSTICAS
                    if (registroEdades.isEmpty()) {
                        System.out.println("✗ No hay datos para mostrar estadísticas.");
                    } else {
                        System.out.println("--- ESTADÍSTICAS DEL SISTEMA ---");
                        System.out.println("Total de personas registradas: " + registroEdades.size());

                        // Calcular edad promedio, mínima y máxima
                        int sumaEdades = 0;
                        int edadMinima = Integer.MAX_VALUE;
                        int edadMaxima = Integer.MIN_VALUE;
                        String personaMasJoven = "";
                        String personaMayor = "";

                        for (Map.Entry<String, Integer> entrada : registroEdades.entrySet()) {
                            int edad = entrada.getValue();
                            sumaEdades += edad;

                            if (edad < edadMinima) {
                                edadMinima = edad;
                                personaMasJoven = entrada.getKey();
                            }

                            if (edad > edadMaxima) {
                                edadMaxima = edad;
                                personaMayor = entrada.getKey();
                            }
                        }

                        double edadPromedio = (double) sumaEdades / registroEdades.size();

                        System.out.println("Edad promedio: " + String.format("%.1f", edadPromedio) + " años");
                        System.out.println("Persona más joven: " + personaMasJoven + " (" + edadMinima + " años)");
                        System.out.println("Persona mayor: " + personaMayor + " (" + edadMaxima + " años)");
                    }
                    break;

                case 7:
                    // SALIR
                    System.out.println("==============================================");
                    System.out.println("Cerrando sistema de consulta de edades...");
                    System.out.println("Total de registros: " + registroEdades.size());
                    System.out.println("\n¡Gracias por usar el sistema!");
                    System.out.println("==============================================");
                    break;

                default:
                    System.out.println("✗ Opción inválida. Por favor, seleccione una opción del 1 al 7.");
                    break;
            }
        }

        // Cerrar el scanner
        scanner.close();
    }
}
