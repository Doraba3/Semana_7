package org.example.busquedas;

import java.util.Random;
import java.util.Scanner;

/**
 * Aplicación principal que demuestra algoritmos de ordenamiento y búsqueda
 * Compatible con Java 8+
 */
public class BusquedasApplication {

    private OrdenamientoInsercion ordenamientoInsercion;
    private BusquedaLineal busquedaLineal;
    private BusquedaBinaria busquedaBinaria;

    public BusquedasApplication() {
        this.ordenamientoInsercion = new OrdenamientoInsercion();
        this.busquedaLineal = new BusquedaLineal();
        this.busquedaBinaria = new BusquedaBinaria();
    }

    public static void main(String[] args) {
        BusquedasApplication app = new BusquedasApplication();
        try {
            app.run(args);
        } catch (Exception e) {
            System.err.println("Error en la ejecución: " + e.getMessage());
        }
    }

    public void run(String... args) throws Exception {
        // Usar repetición manual en lugar de String.repeat() (Java 11+)
        String separador = "======================================================================";
        String linea = "--------------------------------------------------";

        System.out.println(separador);
        System.out.println("    PROYECTO DE ALGORITMOS DE BÚSQUEDA Y ORDENAMIENTO");
        System.out.println(separador);

        // 1. Generar arreglo de 20 números aleatorios entre 1 y 100
        int[] arregloOriginal = generarArregloAleatorio(20, 1, 100);

        // 2. Imprimir arreglo original
        System.out.println("\n1. ARREGLO ORIGINAL:");
        System.out.println(linea);
        imprimirArreglo(arregloOriginal);

        // 3. Ordenar el arreglo usando inserción
        System.out.println("\n2. ORDENAMIENTO POR INSERCIÓN:");
        System.out.println(linea);
        int[] arregloOrdenado = ordenamientoInsercion.ordenar(arregloOriginal);

        System.out.println("ARREGLO ORDENADO:");
        imprimirArreglo(arregloOrdenado);

        // 4. Pedir número a buscar
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n3. BÚSQUEDA DE ELEMENTOS:");
        System.out.println(linea);
        System.out.print("Ingrese el número que desea buscar (1-100): ");
        int numeroBuscar = scanner.nextInt();

        // 5. Realizar búsquedas
        System.out.println("\n4. ALGORITMOS DE BÚSQUEDA:");
        System.out.println(linea);

        // Búsqueda lineal en arreglo original
        ResultadoBusqueda resultadoLineal = busquedaLineal.buscar(arregloOriginal, numeroBuscar);

        // Búsqueda binaria en arreglo ordenado
        ResultadoBusqueda resultadoBinario = busquedaBinaria.buscar(arregloOrdenado, numeroBuscar);

        // 6. Comparar resultados
        System.out.println("\n5. COMPARACIÓN DE RESULTADOS:");
        System.out.println(linea);
        compararResultados(resultadoLineal, resultadoBinario);

        System.out.println("\n" + separador);
        System.out.println("                    PROGRAMA FINALIZADO");
        System.out.println(separador);

        scanner.close();
    }

    /**
     * Genera un arreglo de números aleatorios
     * @param tamano Tamaño del arreglo
     * @param min Valor mínimo
     * @param max Valor máximo
     * @return Arreglo con números aleatorios
     */
    private int[] generarArregloAleatorio(int tamano, int min, int max) {
        Random random = new Random();
        int[] arreglo = new int[tamano];

        for (int i = 0; i < tamano; i++) {
            arreglo[i] = random.nextInt(max - min + 1) + min;
        }

        return arreglo;
    }

    /**
     * Imprime un arreglo de forma formateada
     * @param arreglo Arreglo a imprimir
     */
    private void imprimirArreglo(int[] arreglo) {
        System.out.print("[ ");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.printf("%3d", arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    /**
     * Compara y muestra los resultados de ambos algoritmos de búsqueda
     * @param lineal Resultado de la búsqueda lineal
     * @param binario Resultado de la búsqueda binaria
     */
    private void compararResultados(ResultadoBusqueda lineal, ResultadoBusqueda binario) {
        System.out.println("RESUMEN DE RESULTADOS:");
        System.out.println();

        System.out.printf("%-20s | %-12s | %-10s | %-13s%n",
                         "Algoritmo", "Resultado", "Posición", "Comparaciones");
        String lineaTabla = "------------------------------------------------------------";
        System.out.println(lineaTabla);

        System.out.printf("%-20s | %-12s | %-10s | %-13d%n",
                         lineal.getTipoAlgoritmo(),
                         lineal.isEncontrado() ? "ENCONTRADO" : "NO ENCONTRADO",
                         lineal.isEncontrado() ? String.valueOf(lineal.getPosicion()) : "N/A",
                         lineal.getComparaciones());

        System.out.printf("%-20s | %-12s | %-10s | %-13d%n",
                         binario.getTipoAlgoritmo(),
                         binario.isEncontrado() ? "ENCONTRADO" : "NO ENCONTRADO",
                         binario.isEncontrado() ? String.valueOf(binario.getPosicion()) : "N/A",
                         binario.getComparaciones());

        System.out.println(lineaTabla);

        // Análisis de eficiencia
        System.out.println("\nANÁLISIS DE EFICIENCIA:");
        if (lineal.getComparaciones() < binario.getComparaciones()) {
            System.out.printf("• La búsqueda lineal fue más eficiente esta vez (%d vs %d comparaciones)%n",
                             lineal.getComparaciones(), binario.getComparaciones());
        } else if (binario.getComparaciones() < lineal.getComparaciones()) {
            System.out.printf("• La búsqueda binaria fue más eficiente (%d vs %d comparaciones)%n",
                             binario.getComparaciones(), lineal.getComparaciones());
        } else {
            System.out.println("• Ambos algoritmos hicieron el mismo número de comparaciones");
        }

        System.out.println("• La búsqueda binaria es generalmente más eficiente O(log n) vs O(n)");
        System.out.println("• La búsqueda binaria requiere que el arreglo esté ordenado");
    }
}
