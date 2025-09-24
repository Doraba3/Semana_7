package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de ordenamiento por inserción
 */
public class OrdenamientoInsercion {

    /**
     * Ordena un arreglo utilizando el algoritmo de inserción
     * @param arreglo Arreglo a ordenar
     * @return El arreglo ordenado
     */
    public int[] ordenar(int[] arreglo) {
        // Crear una copia del arreglo para no modificar el original
        int[] arregloOrdenado = arreglo.clone();
        int n = arregloOrdenado.length;

        System.out.println("\n=== Iniciando ordenamiento por inserción ===");

        // Algoritmo de ordenamiento por inserción
        for (int i = 1; i < n; i++) {
            int clave = arregloOrdenado[i];
            int j = i - 1;

            // Mover los elementos mayores que la clave una posición adelante
            while (j >= 0 && arregloOrdenado[j] > clave) {
                arregloOrdenado[j + 1] = arregloOrdenado[j];
                j--;
            }

            // Insertar la clave en su posición correcta
            arregloOrdenado[j + 1] = clave;

            // Mostrar el estado del arreglo después de cada inserción
            System.out.printf("Paso %d: ", i);
            imprimirArreglo(arregloOrdenado);
        }

        System.out.println("=== Ordenamiento completado ===\n");
        return arregloOrdenado;
    }

    /**
     * Método auxiliar para imprimir un arreglo
     * @param arreglo Arreglo a imprimir
     */
    private void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
