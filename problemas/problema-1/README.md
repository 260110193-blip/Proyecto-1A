# Problema 1: Módulo Geométrico-Vectorial (SIMUVECTOR-TIC)

## Descripción
Calcula los incrementos en los ejes ($\Delta x$, $\Delta y$) y la distancia (magnitud del vector) entre dos puntos $P1(x1, y1)$ y $P2(x2, y2)$ utilizando únicamente variables y estructuras condicionales, sin arreglos ni ciclos.

- $\Delta x = x2 - x1$
- $\Delta y = y2 - y1$
- $\text{Distancia} = \sqrt{(\Delta x)^2 + (\Delta y)^2}$

## Ejemplo de ejecución
Con las coordenadas $P1(15.5, 20.5)$ y $P2(18.5, 24.5)$:

- `Incremento en x (deltaX):` `3.0`
- `Incremento en y (deltaY):` `4.0`
- `Distancia entre P1 y P2:` `5.0`

## Instrucciones reales de compilación y ejecución
Desde la raíz del repositorio en Git Bash:

javac problemas/problema-1/Problema1GeometricoVectorial.java -d problemas/problema-1
java -cp problemas/problema-1 Problema1GeometricoVectorial
