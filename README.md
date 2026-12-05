# Cadena de Suministro - Árboles y Grafos

Aplicación Java de consola para la Actividad 4 de Estructuras de Datos.

## Modelo

- Árbol general: `Región -> Centro logístico -> Unidad logística`.
- Grafo dirigido y ponderado: conexiones de distribución entre proveedores, centros y destinos; el peso representa kilómetros.
- Algoritmos: DFS, BFS, camino de menor costo mediante Dijkstra.

## Ejecución en IntelliJ IDEA

Abrir el proyecto, marcar `src` como Sources Root y ejecutar `Main.java`.

También puede ejecutarse desde terminal:

```text
javac -d out src\com\cadena\suministro\*.java
java -cp out com.cadena.suministro.Main
```

La opción 14 carga nuevamente los datos de demostración.

## Sustentación

Mostrar primero las clases `TreeNode`, `SupplyChainTree`, `SupplyChainGraph` y `Main`; después ejecutar las opciones de recorridos, consultas, una modificación nueva y Dijkstra.
