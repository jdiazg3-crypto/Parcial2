# Informe - Actividad 4: Cadena de Suministro

> Completar los campos entre corchetes antes de exportar a PDF.

## Portada

- Institución: [institución]
- Programa: [programa]
- Asignatura: Estructuras de Datos
- Actividad: Unidad IV, Actividad 4
- Estudiante: [nombre y código]
- Docente: [docente]
- Fecha: [fecha]
- Repositorio: https://github.com/jdiazg3-crypto/Parcial2
- Video: [URL del video]

## Introducción y problema

La aplicación modela una cadena de suministro con regiones, centros logísticos, unidades y destinos. El sistema necesita mostrar la organización física de la operación y, además, resolver conexiones de distribución que pueden tener varios orígenes, destinos y rutas alternativas.

## Análisis de estructuras

El árbol general representa la jerarquía `Cadena Nacional -> Región -> Centro logístico -> Unidad -> Destino`. Se eligió un árbol general porque una región puede contener varios centros y un centro puede contener varias unidades; limitar cada nodo a dos hijos no representa correctamente el dominio.

El grafo representa las rutas de distribución. Es dirigido porque una conexión expresa el sentido operativo del envío, y ponderado porque cada arista almacena kilómetros. Se implementa con una lista de adyacencia propia mediante `Map<String, List<Edge>>`.

## Diseño y operaciones

`TreeNode` mantiene el nombre, el padre y la lista de hijos. `SupplyChainTree` implementa inserción, búsqueda, modificación, eliminación de subárbol, padre, hijos, nivel, altura, recorrido en profundidad y recorrido por niveles. La eliminación se definió como eliminación del subárbol completo.

`SupplyChainGraph` implementa vértices, conexiones, eliminación de conexiones, vecinos, conexión directa, grados de entrada/salida, BFS con cola, DFS recursivo y Dijkstra para la ruta de menor distancia.

## Pruebas sugeridas

1. Mostrar el árbol y verificar que contiene más de 15 nodos en varios niveles.
2. Buscar `Centro Bogotá` y también un nombre inexistente.
3. Consultar hijos, padre y nivel de `Centro Bogotá`.
4. Agregar durante el video `Unidad Norte 2` bajo `Centro Bogotá` y volver a mostrar la jerarquía.
5. Ejecutar ambos recorridos del árbol.
6. Mostrar la red y consultar los vecinos de `Centro Bogotá`.
7. Verificar una conexión existente y una inexistente mediante la clase `SupplyChainGraph`.
8. Ejecutar BFS y DFS desde `Proveedor Café`.
9. Ejecutar Dijkstra desde `Proveedor Café` hasta `Destino Cali`.
10. Crear durante el video una conexión nueva y explicar el resultado esperado.

## Guion breve de sustentación

Explicar primero que el árbol describe pertenencia jerárquica y que el grafo describe rutas adicionales. Mostrar `TreeNode` y la lista de hijos; después `SupplyChainTree` y sus recorridos. En el grafo, mostrar la lista de adyacencia, explicar que BFS usa una cola, que DFS profundiza usando recursividad y que Dijkstra compara costos acumulados. Finalmente ejecutar las pruebas y realizar una modificación nueva.

## Conclusiones

La solución integra dos estructuras porque la cadena de suministro tiene simultáneamente una organización jerárquica y una red de desplazamientos. El árbol facilita consultas de pertenencia y niveles; el grafo permite analizar rutas, conexiones y costos de transporte.

## Referencias

- Oracle. Java Collections Framework: https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/package-summary.html
- Cormen et al. *Introduction to Algorithms*. Secciones de BFS, DFS y caminos mínimos.
