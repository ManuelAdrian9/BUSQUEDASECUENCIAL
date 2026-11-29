package BUSQUEDASECUENCIAL;

import java.util.Arrays;
import java.util.Scanner;

public class MainPBB {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Arreglo previamente ordenado de menor a mayor
        int[] folios = {102, 115, 128, 140, 156, 173, 190, 205};

        System.out.println("=== PRUEBA DE BUSQUEDA BINARIA ===");
        System.out.println("Arreglo ordenado: " + Arrays.toString(folios));

        // 1. Casos de prueba automaticos
        System.out.println("\n--- Pruebas rapidas ---");
        System.out.println("Buscar 173 -> Indice: " + PracticaBusquedaBinaria.busquedaBinaria(folios, 173));
        System.out.println("Buscar 102 (inicio) -> Indice: " + PracticaBusquedaBinaria.busquedaBinaria(folios, 102));
        System.out.println("Buscar 205 (final) -> Indice: " + PracticaBusquedaBinaria.busquedaBinaria(folios, 205));
        System.out.println("Buscar 130 (no existe) -> Indice: " + PracticaBusquedaBinaria.busquedaBinaria(folios, 130));

        // 2. Prueba interactiva con el usuario
        System.out.print("\nIngresa un folio para buscar: ");
        int clave = scanner.nextInt();

        int resultado = PracticaBusquedaBinaria.busquedaBinaria(folios, clave);

        if (resultado != -1) {
            System.out.println("Folio encontrado en la posicion: " + resultado);
        } else {
            System.out.println("El folio no se encuentra en el arreglo (-1).");
        }

        scanner.close();
    }
}
