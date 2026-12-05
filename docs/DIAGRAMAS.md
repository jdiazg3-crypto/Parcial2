# Diagramas de la solución

## Árbol general

```text
Cadena Nacional
├── Región Andina
│   ├── Centro Bogotá
│   │   ├── Unidad Norte
│   │   └── Unidad Sur
│   └── Centro Medellín
├── Región Caribe
│   ├── Centro Barranquilla
│   └── Centro Cartagena
└── Región Pacífica
    └── Centro Cali
```

La ejecución muestra la estructura completa, incluidos los destinos y unidades adicionales.

## Grafo dirigido ponderado

```mermaid
flowchart LR
  PC[Proveedor Café] -->|320 km| CB[Centro Bogotá]
  PC -->|420 km| CM[Centro Medellín]
  PT[Proveedor Textil] -->|500 km| CB
  CB -->|415 km| CM
  CB -->|700 km| CBA[Centro Barranquilla]
  CB -->|35 km| DB[Destino Bogotá]
  CM -->|420 km| CC[Centro Cali]
  CM -->|630 km| CCa[Centro Cartagena]
  CBA -->|120 km| CCa
  CC -->|20 km| DC[Destino Cali]
```
