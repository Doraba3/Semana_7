package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de búsqueda binaria
 */
public class BusquedaBinaria {

    /**
     * Realiza una búsqueda binaria en el arreglo (debe estar ordenado)
     * @param arreglo Arreglo ordenado donde buscar
     * @param elemento Elemento a buscar
     * @return Resultado de la búsqueda con información detallada
     */
    public ResultadoBusqueda buscar(int[] arreglo, int elemento) {
        int comparaciones = 0;
        int posicion = -1;
        int izquierda = 0;
        int derecha = arreglo.length - 1;

        System.out.println("\n=== Iniciando búsqueda binaria ===");
        System.out.printf("Buscando el número: %d\n", elemento);
        System.out.println("Arreglo debe estar ordenado para búsqueda binaria");

        // Búsqueda binaria
        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            comparaciones++;

            System.out.printf("Comparación %d: ", comparaciones);
            System.out.printf("Rango [%d-%d], medio = %d, arreglo[%d] = %d",
                            izquierda, derecha, medio, medio, arreglo[medio]);

            if (arreglo[medio] == elemento) {
                posicion = medio;
                System.out.printf(" ¡ENCONTRADO!\n");
                break;
            } else if (arreglo[medio] < elemento) {
                System.out.printf(" (menor que %d, buscar en mitad derecha)\n", elemento);
                izquierda = medio + 1;
            } else {
                System.out.printf(" (mayor que %d, buscar en mitad izquierda)\n", elemento);
                derecha = medio - 1;
            }
        }

        boolean encontrado = posicion != -1;

        System.out.printf("\nResultado búsqueda binaria:\n");
        System.out.printf("- Elemento %s\n", encontrado ? "ENCONTRADO" : "NO ENCONTRADO");
        if (encontrado) {
            System.out.printf("- Posición: %d\n", posicion);
        }
        System.out.printf("- Comparaciones realizadas: %d\n", comparaciones);
        System.out.println("=== Búsqueda binaria completada ===\n");

        return new ResultadoBusqueda(encontrado, posicion, comparaciones, "Búsqueda Binaria");
    }
}
