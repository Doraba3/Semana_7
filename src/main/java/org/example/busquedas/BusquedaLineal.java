package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de búsqueda lineal
 */
public class BusquedaLineal {

    /**
     * Realiza una búsqueda lineal en el arreglo
     * @param arreglo Arreglo donde buscar
     * @param elemento Elemento a buscar
     * @return Resultado de la búsqueda con información detallada
     */
    public ResultadoBusqueda buscar(int[] arreglo, int elemento) {
        int comparaciones = 0;
        int posicion = -1;

        System.out.println("\n=== Iniciando búsqueda lineal ===");
        System.out.printf("Buscando el número: %d\n", elemento);

        // Búsqueda lineal secuencial
        for (int i = 0; i < arreglo.length; i++) {
            comparaciones++;
            System.out.printf("Comparación %d: arreglo[%d] = %d", comparaciones, i, arreglo[i]);

            if (arreglo[i] == elemento) {
                posicion = i;
                System.out.printf(" ¡ENCONTRADO!\n");
                break;
            } else {
                System.out.printf(" (no coincide)\n");
            }
        }

        boolean encontrado = posicion != -1;

        System.out.printf("\nResultado búsqueda lineal:\n");
        System.out.printf("- Elemento %s\n", encontrado ? "ENCONTRADO" : "NO ENCONTRADO");
        if (encontrado) {
            System.out.printf("- Posición: %d\n", posicion);
        }
        System.out.printf("- Comparaciones realizadas: %d\n", comparaciones);
        System.out.println("=== Búsqueda lineal completada ===\n");

        return new ResultadoBusqueda(encontrado, posicion, comparaciones, "Búsqueda Lineal");
    }
}
