# Presentacion - Proyecto Integrador Simu-Vector

**Institución:** Tecnológico Nacional de México — Instituto Tecnológico Superior del Occidente del Estado de Hidalgo (ITSOEH)  
**Programa:** Ingeniería en Tecnologías de la Información y las Comunicaciones  
**Proyecto:** SIMUVECTOR-TIC — Programa de Cálculo Geométrico-Vectorial y Evaluador de Impuestos Tecnológicos mediante Operaciones Lógicas  
**Grupo:** A  
**Fecha:** 27/11/2026  

## Integrantes
- Vazquez — 260110398
- Barragan — 260110804
- Peña Perez Cesar Ernesto — 260110193
- Cruz Sánchez Oliver Amaury
- Chavez Cruz Dulce Anahi — 260110616
- Gonzalez Flores William — 260110185

## Índice de contenidos
1. Introducción
2. Objetivo
3. Metodología de las 6Ds
4. Etapa 1: Descripción del problema
5. Etapa 2: Definición del problema
6. Etapa 3: Diseño de solución
7. Etapa 4: Desarrollo de solución
8. Etapa 5: Depuración
9. Etapa 6: Documentación
10. Conclusión y preguntas

## 1. Introducción
El desarrollo de software en el área de Tecnologías de la Información y Comunicaciones (TIC) requiere no solo del dominio de un lenguaje de programación, sino de la capacidad de integrar la lógica matemática y la resolución de problemas del mundo real. El presente proyecto integrador, denominado SimuVector-TIC, surge como una respuesta formativa a esta necesidad en el primer semestre de la carrera de Ingeniería en TIC's. Se expone la metodología de las 6 D's utilizada para el diseño y desarrollo del sistema, la integración de las asignaturas del semestre y las pruebas realizadas para validar el funcionamiento del código.

## 2. Objetivo
Realizar el desarrollo de un programa de dos módulos mediante el uso de diversas herramientas con la finalidad de simular la resolución de problemas reales del entorno de las Tecnologías de la Información y Comunicaciones (TIC), tales como el cálculo de distancias entre dos puntos y la automatización de reglas tributarias, articulando de manera práctica los conocimientos teóricos de las asignaturas del primer semestre.

## 3. Metodología de 6Ds
- **Etapa 1:** Descripción del problema
- **Etapa 2:** Definición de la solución
- **Etapa 3:** Diseño de la solución
- **Etapa 4:** Desarrollo de la solución
- **Etapa 5:** Depuración de pruebas
- **Etapa 6:** Documentación

## 4. Etapa 1: Descripción del problema (D1)
- **Entradas:** Coordenadas `(x1, y1, x2, y2)` y valores lógicos (`1` / `0`).
- **Módulo vectorial:** Análisis a partir de `P1` y `P2` para calcular `Δx`, `Δy` y distancia.
- **Módulo fiscal:** Usar lógica proposicional `p` y `q` para identificar qué impuesto aplicar (`0%`, `8%` o `16%`) según corresponda a estudiante acreditado o equipo de catálogo educativo.
- **Salidas:** Incrementos, magnitud/distancia y tasa de impuestos.
- **Restricción:** Solo variables e `if-else`, sin arreglos ni ciclos.

## 5. Etapa 2: Definición de solución (D2)
- **Módulo 1 (Geométrico-Vectorial):**
  - Incrementos: `Δx = x2 - x1`, `Δy = y2 - y1`
  - Magnitud / distancia: `d = sqrt((Δx)^2 + (Δy)^2)`
- **Módulo 2 (Financiero-Lógico):**
  - `p`: "El comprador es estudiante acreditado" (`1` = Verdadero, `0` = Falso)
  - `q`: "El equipo es de catálogo educativo" (`1` = Verdadero, `0` = Falso)
  - Tasas lógicas: `0%`, `8%` o `16%`.

## 6. Etapa 3: Diseño de la solución (D3)
- Tabla de verdad para `p` y `q` con tasas de `16%` (ninguno), `8%` (uno u otro) y `0%` (ambos).
- Algoritmos y diagramas de flujo para el Módulo 1 y el Módulo 2, incluyendo validación de entradas `0` y `1`.

## 7. Etapa 4: Desarrollo de solución (D4)
- Implementación en Java de los módulos Geométrico-Vectorial (`problemas/problema-1/Problema1GeometricoVectorial.java`) y Financiero-Lógico (`problemas/problema-2/Problema2FinancieroLogico.java`) usando variables y condicionales `if-else`.

## 8. Etapa 5: Depuración (D5)
- **Módulo 1 (Geométrico-Vectorial):**
  - `(0, 0)` a `(10, 0)` -> `Δx = 10`, `Δy = 0`, distancia `10.0`
  - `(50, 50)` a `(-50, -50)` -> `Δx = -100`, `Δy = -100`, distancia `141.42`
  - `(15.5, 20.5)` a `(18.5, 24.5)` -> `Δx = 3.0`, `Δy = 4.0`, distancia `5.0`
  - `(500, 500)` a `(500, 500)` -> `Δx = 0`, `Δy = 0`, distancia `0.0`
- **Módulo 2 (Financiero-Lógico):**
  - Precio base `$15,000.00`, `p = 1`, `q = 1` -> `0%`, impuesto `$0.00`, total `$15,000.00`
  - Precio base `$12,000.00`, `p = 0`, `q = 0` -> `16%`, impuesto `$1,920.00`, total `$13,920.00`
  - Precio base `$18,750.50`, `p = 0`, `q = 1` -> `8%`, impuesto `$1,500.04`, total `$20,250.54`
  - Precio base `$5,000.00`, `p = 1`, `q = 1` -> `0%`, impuesto `$0.00`, total `$5,000.00`

## 9. Etapa 6: Documentación (D6)
- Reflexión ética sobre transparencia e integridad en el software fiscal.
- Uso de Git y GitHub para control de versiones y colaboración.
- Fundamentación teórica e investigación de las reglas y fórmulas aplicadas.

## 10. Conclusión y preguntas
Integración de las asignaturas del primer semestre mediante operaciones lógicas, estructuras condicionales y depuración sistemática en el desarrollo de SimuVector-TIC.
