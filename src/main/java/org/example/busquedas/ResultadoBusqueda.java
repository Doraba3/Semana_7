package org.example.busquedas;

/**
 * Clase que encapsula los resultados de una búsqueda
 */
public class ResultadoBusqueda {
    private final boolean encontrado;
    private final int posicion;
    private final int comparaciones;
    private final String tipoAlgoritmo;

    public ResultadoBusqueda(boolean encontrado, int posicion, int comparaciones, String tipoAlgoritmo) {
        this.encontrado = encontrado;
        this.posicion = posicion;
        this.comparaciones = comparaciones;
        this.tipoAlgoritmo = tipoAlgoritmo;
    }

    public boolean isEncontrado() {
        return encontrado;
    }

    public int getPosicion() {
        return posicion;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public String getTipoAlgoritmo() {
        return tipoAlgoritmo;
    }

    @Override
    public String toString() {
        return String.format("%s: %s, Posición: %d, Comparaciones: %d",
                           tipoAlgoritmo,
                           encontrado ? "ENCONTRADO" : "NO ENCONTRADO",
                           posicion,
                           comparaciones);
    }
}
