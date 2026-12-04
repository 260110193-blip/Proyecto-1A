# Guion de presentación: SIMUVECTOR-TIC (Proyecto-1A)

## 1. Introducción al proyecto
- **Proyecto:** SIMUVECTOR-TIC — Programa de Cálculo Geométrico-Vectorial y Evaluador de Impuestos Tecnológicos mediante Operaciones Lógicas.
- **Contexto:** Ingeniería en TICs (ITSOEH), primer semestre.
- **Organización:** Cada módulo está aislado en su propia carpeta (`problemas/problema-1/` y `problemas/problema-2/`) con su código Java, documentación (`README.md`) y casos de prueba (`pruebas.md`).

## 2. Módulo 1: Cálculo Geométrico-Vectorial (`problemas/problema-1/`)
- **Objetivo:** Calcular $\Delta x$, $\Delta y$ y la distancia entre dos puntos $P1(x1, y1)$ y $P2(x2, y2)$.
- **Restricciones:** Resuelto únicamente con variables y estructuras condicionales, sin arreglos ni ciclos.
- **Ejemplo rápido:** Con $P1(15.5, 20.5)$ y $P2(18.5, 24.5)$ se obtiene $\Delta x = 3.0$, $\Delta y = 4.0$ y distancia $= 5.0$.

## 3. Módulo 2: Evaluador Financiero-Lógico (`problemas/problema-2/`)
- **Objetivo:** Determinar la tasa de impuesto (`0%`, `8%` o `16%`), el monto del impuesto y el costo final a partir de las proposiciones $p$ (estudiante acreditado) y $q$ (equipo de catálogo educativo).
- **Reglas lógicas:**
  - $p \land q \rightarrow 0\%$
  - $p \lor q \rightarrow 8\%$
  - $\neg p \land \neg q \rightarrow 16\%$
- **Validación:** Rechaza valores distintos de `1` o `0` en $p$ y $q$.

## 4. Demostración y cierre
- Compilar y ejecutar cada clase desde la raíz con `javac` y `java -cp`.
- Mostrar la vista general en `index.html` (con enlaces locales) y el seguimiento de ramas/tareas en `Tareas.md`.
