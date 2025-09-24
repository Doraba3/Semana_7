# Proyecto de Algoritmos de Búsqueda y Ordenamiento

## Descripción
Este proyecto implementa algoritmos de ordenamiento por inserción y búsqueda (lineal y binaria) utilizando Spring Boot y Maven con Java 17.

## Estructura del Proyecto
```
src/
└── main/
    └── java/
        └── org/
            └── example/
                └── busquedas/
                    ├── BusquedasApplication.java      # Clase principal
                    ├── OrdenamientoInsercion.java     # Algoritmo de ordenamiento
                    ├── BusquedaLineal.java           # Búsqueda secuencial
                    ├── BusquedaBinaria.java          # Búsqueda binaria
                    └── ResultadoBusqueda.java        # Clase para resultados
```

## Funcionalidades
1. **Generación de datos**: Crea un arreglo de 20 números aleatorios entre 1 y 100
2. **Visualización**: Muestra el arreglo original
3. **Ordenamiento**: Implementa el algoritmo de inserción con pasos detallados
4. **Búsqueda interactiva**: Solicita al usuario un número a buscar
5. **Búsqueda lineal**: Busca secuencialmente y cuenta comparaciones
6. **Búsqueda binaria**: Busca de forma eficiente en el arreglo ordenado
7. **Comparación**: Analiza la eficiencia de ambos algoritmos

## Requisitos
- Java 17
- Maven 3.6+
- Spring Boot 3.2.0

## Cómo ejecutar

### Opción 1: Con Maven (recomendado)
```bash
mvn spring-boot:run
```

### Opción 2: Compilar y ejecutar
```bash
mvn clean package
java -jar target/busquedas-1.0.0.jar
```

### Opción 3: Desde IDE
Ejecutar la clase `BusquedasApplication` desde tu IDE favorito (IntelliJ IDEA, Eclipse, etc.)

## Ejemplo de Ejecución

El programa mostrará:
1. Arreglo original de números aleatorios
2. Proceso paso a paso del ordenamiento por inserción
3. Arreglo final ordenado
4. Solicitud de número a buscar
5. Proceso detallado de búsqueda lineal
6. Proceso detallado de búsqueda binaria
7. Comparación de resultados y análisis de eficiencia

## Tecnologías Utilizadas
- **Java 17**: Lenguaje de programación
- **Spring Boot 3.2.0**: Framework para la aplicación
- **Maven**: Gestión de dependencias y construcción
- **Spring Components**: Inyección de dependencias para los algoritmos

## Algoritmos Implementados

### Ordenamiento por Inserción
- **Complejidad**: O(n²) en el peor caso, O(n) en el mejor caso
- **Estable**: Sí
- **In-place**: Sí

### Búsqueda Lineal
- **Complejidad**: O(n)
- **Ventaja**: Funciona con arreglos no ordenados
- **Desventaja**: Menos eficiente para arreglos grandes

### Búsqueda Binaria
- **Complejidad**: O(log n)
- **Ventaja**: Muy eficiente para arreglos grandes
- **Requisito**: El arreglo debe estar ordenado

## Autores
- Santiago Mosquera
- Valentina Bolaños
- Sharith Rincon
- Thomas Gonzalez
