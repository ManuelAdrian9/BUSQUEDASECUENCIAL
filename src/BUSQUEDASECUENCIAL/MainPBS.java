package BUSQUEDASECUENCIAL;

import java.util.Arrays;
import java.util.Scanner;

public class MainPBS {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Arreglo de prueba
        int[] calificaciones = {78, 92, 65, 88, 95, 70};

        System.out.println("=== PRUEBA DE BUSQUEDA SECUENCIAL ===");
        System.out.println("Arreglo: " + Arrays.toString(calificaciones));

        // 1. Casos de prueba automaticos
        System.out.println("\n--- Pruebas rapidas ---");
        System.out.println("Buscar 88 -> Indice: " + PracticaBusquedaSecuencial.busquedaSecuencial(calificaciones, 88));
        System.out.println("Buscar 78 (inicio) -> Indice: " + PracticaBusquedaSecuencial.busquedaSecuencial(calificaciones, 78));
        System.out.println("Buscar 70 (final) -> Indice: " + PracticaBusquedaSecuencial.busquedaSecuencial(calificaciones, 70));
        System.out.println("Buscar 100 (no existe) -> Indice: " + PracticaBusquedaSecuencial.busquedaSecuencial(calificaciones, 100));

        // 2. Prueba interactiva con el usuario
        System.out.print("\nIngresa una calificacion para buscar: ");
        int clave = scanner.nextInt();

        int resultado = PracticaBusquedaSecuencial.busquedaSecuencial(calificaciones, clave);

        if (resultado != -1) {
            System.out.println("Elemento encontrado en la posicion: " + resultado);
        } else {
            System.out.println("El elemento no se encuentra en el arreglo (-1).");
        }

        scanner.close();
    }
}
