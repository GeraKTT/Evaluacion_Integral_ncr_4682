# README — Evaluación Integral

> **Curso:** ALGORITMO Y ESTRUCTURA DE DATOS BASADOS EN INTELIGENCIA ARTIFICIAL  
> **Código:** 4682  
> **Evaluación:** Evaluación Integral  

## 1. Integrantes

| Integrante | Rol | Aporte principal |
|---|---|---|
| Geraldine Khatrina Tudela Theo | Desarrolladora | Desarrollo de la Actividad 1: Planteamiento del problema; desarrollo de la Actividad 2: Implementación de estructuras estáticas con vector y matriz; y desarrollo de la Actividad 3: Implementación de listas simplemente y doblemente enlazadas con control de duplicados. |
| mendoza chavez mijail|Desarrollador de algoritmos y estructuras de datos | Implementación de pilas (LIFO), colas (FIFO), recursividad y ordenamiento QuickSort. Desarrollo, pruebas y documentación de las actividades 4 y 5.|
| | | |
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



## 5. Matriz de participación

| Integrante | Desarrollo | Pruebas | Documentación | Exposición | Evidencia de participación |
|---|---|---|---|---|---|
| Geraldine Khatrina Tudela Theo | Alta | Media | Alta | Sí/No | Desarrollo de la Actividad 1 (planteamiento del problema), Actividad 2 (estructuras estáticas con vector y matriz) y Actividad 3 (listas simplemente y doblemente enlazadas), organización de carpetas y commits en GitHub. |
| mendoza chavez mijail | Alta | Alta | Media | Sí | Desarrollo de las actividades 4 y 5, implementación de pilas, colas, recursividad y QuickSort, pruebas en IntelliJ IDEA y elaboración de informes técnicos |
| [Nombre 3] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Sí/No] | [Commits, avances, etc.] |
| [Nombre 4] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Sí/No] | [Commits, avances, etc.] |
| [Nombre 5] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Alta/Media/Baja] | [Sí/No] | [Commits, avances, etc.] |

## 6. Video de exposición

**Video público de YouTube:** 
- [https://www.youtube.com/watch?v=eF2kos8LJEE]

Todos los integrantes deben participar en la exposición con sus cámaras prendidas y explicar el procedimiento, la solución desarrollada y las decisiones tomadas.

## 7. Conclusiones
- Modelado estático de zonas y rutas: El uso de un vector de zonas junto con una matriz cuadrada de $5 \times 5$ permite consultar distancias directas por índices, calcular métricas consolidadas de las rutas y ordenar distancias de forma sencilla para apoyar la planificación del delivery urbano.
- Gestión dinámica de pedidos: Las listas simplemente y doblemente enlazadas permiten incorporar, buscar y eliminar pedidos de manera dinámica con validación de duplicados, ofreciendo en la lista doble recorridos bidireccionales y un ajuste directo de enlaces anterior y siguiente.
- Coherencia entre modelado e implementación: Separar las responsabilidades en clases orientadas al dominio (Pedido, MapaRutas, ListaSimplePedidos, ListaDoblePedidos y Main) facilita mantener el código ordenado, legible y listo para futuras ampliaciones.
- Gestión de pedidos mediante LIFO y FIFO: La implementación de pilas y colas permite organizar la atención de pedidos respetando su orden de llegada, mantener un historial de operaciones y deshacer la última atención, mejorando el control del proceso de distribución.

- Aplicación de recursividad y ordenamiento: El uso de funciones recursivas permite calcular las distancias acumuladas de los pedidos, mientras que el algoritmo QuickSort facilita su ordenamiento de menor a mayor distancia, apoyando la planificación de las entregas y el análisis de la eficiencia computacional.

- Validación e integración de funcionalidades: Las pruebas realizadas en IntelliJ IDEA permitieron comprobar el correcto funcionamiento de las estructuras LIFO y FIFO, el cálculo recursivo y el ordenamiento QuickSort, manteniendo la compatibilidad con la estructura de pedidos desarrollada en las actividades anteriores.
