# Problema 2: Módulo Financiero-Lógico (SIMUVECTOR-TIC)

## Descripción
Calcula el porcentaje de impuesto aplicable (`0%`, `8%` o `16%`), el monto del impuesto y el costo final de equipo tecnológico a partir de dos proposiciones lógicas evaluadas con condicionales (`if-else`), sin arreglos ni ciclos:

- $p$: El comprador es estudiante acreditado (`1` = verdadero, `0` = falso).
- $q$: El equipo pertenece al catálogo educativo (`1` = verdadero, `0` = falso).

### Reglas de decisión lógica
- $p \land q$ (ambas verdaderas): `0%` de impuesto.
- $p \lor q$ (solo una verdadera): `8%` de impuesto.
- $\neg p \land \neg q$ (ambas falsas): `16%` de impuesto.

## Ejemplo de ejecución
Con `Precio base = 1000.0`, `p = 1` (estudiante acreditado) y `q = 0` (no pertenece al catálogo educativo):

- `Tasa de impuesto:` `8%`
- `Monto de impuesto:` `$80.0`
- `Costo final:` `$1080.0`

## Instrucciones reales de compilación y ejecución
Desde la raíz del repositorio en Git Bash:

javac problemas/problema-2/Problema2FinancieroLogico.java -d problemas/problema-2
java -cp problemas/problema-2 Problema2FinancieroLogico
