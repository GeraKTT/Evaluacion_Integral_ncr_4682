# README — Evaluación Integral

> **Curso:** ALGORITMO Y ESTRUCTURA DE DATOS BASADOS EN INTELIGENCIA ARTIFICIAL  
> **Código:** 4682  
> **Evaluación:** Evaluación Integral
> **Docente:** WILDER JULIO ESPINOZA BRAVO
> > **Equipo:** Grupo 8

## 1. Integrantes

| Integrante | Rol | Aporte principal |
|---|---|---|
| Geraldine Khatrina Tudela Theo | Desarrolladora | Desarrollo de la Actividad 1: Planteamiento del problema; desarrollo de la Actividad 2: Implementación de estructuras estáticas con vector y matriz; y desarrollo de la Actividad 3: Implementación de listas simplemente y doblemente enlazadas con control de duplicados. |
| mendoza chavez mijail|Desarrollador de algoritmos y estructuras de datos | Implementación de pilas (LIFO), colas (FIFO), recursividad y ordenamiento QuickSort. Desarrollo, pruebas y documentación de las actividades 4 y 5.|
|Victor Manuel Fabricio Quispe Gonzales |Analista y Desarrollador | Desarrollo de las Actividades 6, 7 y 8: modelado de rutas con grafos (lista de adyacencia, BFS y A*), árbol binario de decisión con IA simbólica para priorización de despachos, informes PDF con diagramas y pruebas, y consolidación del README.|
| | | |
| | | |

## 2. Descripción y objetivo

**Problema:**  
Un sistema de distribución y delivery urbano requiere gestionar rutas de traslado y pedidos desde un almacén central hacia distintas zonas de la ciudad. Para ello, es necesario organizar y procesar la información de distancias y rutas mediante estructuras de datos estáticas, así como administrar el registro y seguimiento de pedidos mediante estructuras dinámicas enlazadas evitando duplicados.

-Asimismo, se requiere gestionar la atención de pedidos respetando su orden de llegada, mantener un historial de operaciones que permita deshacer la última atención y aplicar algoritmos recursivos para calcular distancias acumuladas y organizar los pedidos según su distancia de entrega.

**Objetivo:**  
Modelar e implementar soluciones en Java para la gestión de zonas, distancias y pedidos de delivery urbano aplicando estructuras de datos estáticas (vectores y matrices) y estructuras dinámicas (listas simplemente y doblemente enlazadas), validando operaciones clave como inserción, búsqueda, recorrido, ordenamiento y eliminación.

Complementar el sistema mediante la implementación de pilas (LIFO) y colas (FIFO), así como algoritmos de recursividad y ordenamiento QuickSort, permitiendo gestionar la atención de pedidos y facilitar el análisis de las distancias de distribución.

**Solución desarrollada:**  
El equipo estructuró el desarrollo de forma modular a través de las actividades de la evaluación:
- **Actividad 1:** Planteamiento del problema de distribución y delivery urbano, análisis del contexto, entradas, restricciones y pertinencia de las estructuras estáticas para representar zonas y rutas.
- **Actividad 2 (`Actividad_2/`):** Implementación en Java de estructuras lineales estáticas para el manejo de zonas y distancias, incluyendo búsqueda, ordenamiento y consolidación estadística de rutas.
- **Actividad 3 (`Actividad_3/`):** Implementación en Java de listas simplemente y doblemente enlazadas para la gestión de pedidos con control de duplicados, búsqueda, recorrido y eliminación.
- - **Actividad 4:** Implementación en Java de estructuras LIFO y FIFO mediante una pila para gestionar el historial de pedidos atendidos y una cola para procesar pedidos pendientes según su orden de llegada. Se incorpora la funcionalidad de deshacer la última atención y reincorporar el pedido a la cola.

- **Actividad 5:** Implementación de una función recursiva para calcular la distancia acumulada de los pedidos y del algoritmo de ordenamiento recursivo QuickSort para clasificarlos de menor a mayor distancia, identificando el caso base, las llamadas recursivas y la eficiencia computacional.

- **Actividad 6 (`Actividad_6/`):** Modelado de la red urbana como un grafo no dirigido y ponderado mediante lista de adyacencia (`ArrayList<LinkedList<Arista>>`), comparando el recorrido BFS (menor cantidad de tramos) frente al algoritmo heurístico A* (`f(n) = g(n) + h(n)`) para obtener la ruta óptima en kilómetros.

- **Actividad 7 (`Actividad_7/`):** Implementación de un árbol binario de decisión basado en IA simbólica (`Ejercicio_7.java`) con recorrido en preorden, cálculo de altura y conteo de hojas, que evalúa `esVip`, `distanciaKm` y `esHoraPunta` para clasificar la prioridad y modalidad de despacho de cada pedido.

- **Actividad 8 (Integración y sustentación):** Consolidación del repositorio en GitHub, documentación técnica en `README.md` y sustentación grupal en video.
- 
## 3. Cómo ejecutar o revisar

```text
El repositorio contiene los documentos PDF de las actividades y el código fuente en Java organizado en las carpetas Actividad_2/ y Actividad_3/ para el sistema de distribución y delivery urbano.
```

**Pasos de revisión:**
1. Revisar en el repositorio GeraKTT/Evaluacion_Integral_ncr_4682 los archivos PDF (Actividad_1.pdf, Actividad_2.pdf, Actividad_3.pdf) y las carpetas Actividad_2/ y Actividad_3/.
2. Abrir la carpeta correspondiente (Actividad_2 o Actividad_3) en IntelliJ IDEA (con JDK 21) o compilar los archivos .java desde consola.
3. Ejecutar la clase Main.java de cada actividad para verificar la salida en consola de las operaciones implementadas.
4. Abrir el proyecto correspondiente a las actividades 4 y 5 en IntelliJ IDEA, utilizando JDK 21, y ejecutar la clase `Main.java`.

5. Verificar la actividad 4 mediante la atención de pedidos en orden de llegada (FIFO), el registro del historial de pedidos atendidos (LIFO) y la operación de deshacer la última atención.

6. Verificar la actividad 5 mediante el cálculo recursivo de las distancias acumuladas y el ordenamiento de pedidos de menor a mayor distancia utilizando QuickSort.

7. Revisar los resultados obtenidos en consola y los informes correspondientes a las actividades 4 y 5 como evidencia de su correcto funcionamiento.

No publicar contraseñas, tokens, credenciales ni datos sensibles.

## 4. Evidencias

Evidencia 1: Documento de planteamiento del problema y modelado inicial (Actividad_1.pdf).

Evidencia 2: Código fuente en Java de estructuras lineales estáticas en Actividad_2/ (Pedido.java, MapaRutas.java, Main.java) y documento Actividad_2.pdf.

Evidencia 3: Código fuente en Java de listas simplemente y doblemente enlazadas en Actividad_3/ (Pedido.java, ListaSimplePedidos.java, ListaDoblePedidos.java, Main.java) y documento Actividad_3.pdf.

Desarrollo y evidencias de las actividades 4 y 5

Como complemento a las estructuras de datos implementadas en las actividades anteriores, se desarrollaron nuevas funcionalidades orientadas a la gestión y procesamiento de pedidos dentro del sistema de distribución y delivery urbano.

En la actividad 4 se implementaron estructuras LIFO y FIFO para gestionar el historial y la atención de pedidos, mientras que en la actividad 5 se aplicaron técnicas de recursividad y el algoritmo QuickSort para calcular distancias acumuladas y ordenar los pedidos.

A continuación, se presentan los códigos fuente desarrollados en Java mediante IntelliJ IDEA, junto con las evidencias de ejecución que demuestran el correcto funcionamiento de las operaciones implementadas.

<img width="1826" height="792" alt="5 1" src="https://github.com/user-attachments/assets/3914f501-6ec7-4f25-b874-67caa6058af3" />
<img width="1782" height="912" alt="4 4" src="https://github.com/user-attachments/assets/7c8f4fd1-1774-4bb9-a10a-7cc2efaaf2e6" />
<img width="1786" height="857" alt="4 3" src="https://github.com/user-attachments/assets/e77e2172-c622-4478-b628-b20f404d10f3" />
<img width="1750" height="867" alt="4 2" src="https://github.com/user-attachments/assets/7af1a061-2ee8-457a-9021-2767f40a2057" />
<img width="1855" height="926" alt="4 1" src="https://github.com/user-attachments/assets/2162a1cb-7cab-4778-93c4-55b1c40a49e9" />
<img width="1717" height="652" alt="5 3" src="https://github.com/user-attachments/assets/93e92541-d8c8-46ba-8ec9-30b72527d894" />
<img width="1632" height="801" alt="5 2" src="https://github.com/user-attachments/assets/def3ca03-98b9-48ce-ba65-1693f65937b2" />
Evidencia 6 (Grafos y búsqueda BFS / A):* Código fuente en Actividad_6/src/Ejercicio_6.java y documento Actividad_6/Actividad_6.pdf con el diagrama del grafo ponderado no dirigido y la captura de prueba en consola.

Evidencia 7 (Árbol de decisión e IA básica): Código fuente en Actividad_7/src/Ejercicio_7.java y documento Actividad_7/Actividad_7.pdf con el diagrama del árbol de decisión, análisis de IA simbólica y la captura de ejecución en consola.


## 5. Matriz de participación

| Integrante | Desarrollo | Pruebas | Documentación | Exposición | Evidencia de participación |
|---|---|---|---|---|---|
| Geraldine Khatrina Tudela Theo | Alta | Media | Alta | Sí/No | Desarrollo de la Actividad 1 (planteamiento del problema), Actividad 2 (estructuras estáticas con vector y matriz) y Actividad 3 (listas simplemente y doblemente enlazadas), organización de carpetas y commits en GitHub. |
| mendoza chavez mijail | Alta | Alta | Media | Sí | Desarrollo de las actividades 4 y 5, implementación de pilas, colas, recursividad y QuickSort, pruebas en IntelliJ IDEA y elaboración de informes técnicos |
| Victor Manuel Fabricio Quispe Gonzales | Alta| Alta | Alta| [Sí/No] | Desarrollo de las Actividades 6 y 7 en Java (grafos con BFS/A* y árbol de decisión con IA simbólica), informes PDF con diagramas y capturas de ejecución |
| [Nombre 4] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Sí/No] | [Commits, avances, etc.] |
| [Nombre 5] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Sí/No] | [Commits, avances, etc.] |

## 6. Video de exposición

**Video público de YouTube:** 
- [https://www.youtube.com/watch?v=eF2kos8LJEE]

Todos los integrantes deben participar en la exposición con sus cámaras prendidas y explicar el procedimiento, la solución desarrollada y las decisiones tomadas.

## 7. Conclusiones
Modelado estático de zonas y rutas: El uso de un vector de zonas junto con una matriz cuadrada de 5x5 permite consultar distancias directas por índices en tiempo constante O(1), calcular métricas consolidadas y ordenar distancias para apoyar la planificación inicial del delivery urbano.

Gestión dinámica de pedidos: Las listas simplemente y doblemente enlazadas permiten insertar, buscar y eliminar pedidos dinámicamente con validación de duplicados, facilitando en la lista doble recorridos bidireccionales y ajustes directos de enlaces.

Control de atención mediante LIFO y FIFO: La cola (FIFO) garantiza la atención equitativa de pedidos según orden de llegada, mientras que la pila (LIFO) permite mantener un historial de entregas atendidas y deshacer la última operación de forma inmediata.

Recursividad y ordenamiento eficiente: La suma recursiva permite acumular distancias sin estructuras iterativas tradicionales, mientras que QuickSort organiza los pedidos de menor a mayor distancia aplicando el principio divide y vencerás.

Optimización de rutas con grafos y A:* Representar la red urbana como un grafo ponderado con lista de adyacencia (O(V + E)) demostró que, mientras BFS solo minimiza la cantidad de tramos, el algoritmo heurístico A* (f(n) = g(n) + h(n)) aprovecha una heurística admisible para garantizar la ruta más corta real en kilómetros.

Toma de decisiones con IA simbólica: El árbol binario de decisión ofrece alta interpretabilidad y control explícito de reglas para priorizar despachos según condición VIP, distancia y hora punta, funcionando sin grandes volúmenes de datos históricos y sirviendo como base para un futuro enfoque híbrido.

Integración del sistema: Articular estructuras lineales y no lineales sobre un mismo dominio de delivery urbano demuestra que el rendimiento y la calidad de las decisiones del software dependen directamente de elegir la estructura adecuada para cada subproblema.
Última actualización: 15/12/2026
