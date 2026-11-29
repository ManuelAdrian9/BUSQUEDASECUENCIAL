# 🔍 Mini-Buscador de Productos: Duelo de Algoritmos en Java

Proyecto académico desarrollado en **Java** para analizar y comparar en tiempo real el rendimiento (en nanosegundos) de tres métodos clásicos de búsqueda sobre un conjunto de **10,000 registros**, utilizando exclusivamente arreglos tradicionales (`Producto[]`) sin librerías externas ni colecciones integradas (`HashMap`, `Hashtable`, etc.).

---

## 📋 Descripción del Proyecto

El sistema simula el catálogo de una tienda con 10,000 productos ordenados por código y permite ejecutar un **"Duelo de Velocidad"** (`System.nanoTime()`) para medir la eficiencia de:

1. **Búsqueda Secuencial (Lineal):** Recorre el arreglo elemento por elemento desde el inicio hasta el final.
2. **Búsqueda Binaria:** Aplica el paradigma *divide y vencerás* sobre el arreglo ordenado, reduciendo el espacio de búsqueda a la mitad en cada iteración.
3. **Tabla Hash con Exploración Lineal:** Implementada desde cero mediante aritmética modular (`Math.abs(codigo) % TAM`) y resolución de colisiones por direccionamiento abierto (`(indice + 1) % TAM`).

---

## 📂 Estructura del Repositorio

```text
├── Producto.java    # Modelo de datos (código, nombre y precio)
├── TablaHash.java   # Implementación de Tabla Hash y Exploración Lineal
├── Main.java        # Menú interactivo, algoritmos secuencial/binario y cronómetro
└── README.md        # Documentación del proyecto
```

---

## ⚙️ Complejidad Algorítmica (Big O)

| Algoritmo | Mejor Caso | Caso Promedio | Peor Caso | Requisito de Orden |
| :--- | :---: | :---: | :---: | :---: |
| **Búsqueda Secuencial** | $O(1)$ | $O(n)$ | $O(n)$ | No |
| **Búsqueda Binaria** | $O(1)$ | $O(\log_2 n)$ | $O(\log_2 n)$ | **Sí (Obligatorio)** |
| **Tabla Hash** | $O(1)$ | $O(1)$ | $O(n)$* | No |

*\*El peor caso en la Tabla Hash ocurre cuando el factor de carga se aproxima al 100%, provocando agrupamiento primario.*

---

## 🚀 Cómo Compilar y Ejecutar

1. **Clona el repositorio** en tu máquina local:
   ```bash
   git clone https://github.com
   cd tu-repositorio
   ```

2. **Compila los archivos fuente:**
   ```bash
   javac Producto.java TablaHash.java Main.java
   ```

3. **Ejecuta el programa principal:**
   ```bash
   java Main
   ```

---

## 🧪 Prueba de Rendimiento y Factor de Carga

El menú en consola incluye las siguientes opciones:
* **Opción 1:** Carga 10,000 productos con códigos crecientes y saltos variables para generar colisiones reales.
* **Opción 2:** Muestra los primeros 15 productos para obtener códigos de prueba.
* **Opción 3:** Ejecuta la búsqueda simultánea en los 3 algoritmos y muestra los tiempos en **nanosegundos (`ns`)**.
* **Opción 4:** Muestra las estadísticas de ocupación y colisiones de la Tabla Hash.

### Experimento de Saturación (`TAM = 15013` vs `TAM = 10007`)
* **Configuración por defecto (`TAM = 15013`):** Factor de carga del **66.6%**. Mantiene espacio libre suficiente para garantizar tiempos de acceso cercanos a $O(1)$.
* **Prueba de estrés (`TAM = 10007`):** Factor de carga del **99.93%** (solo 7 espacios libres). Al modificar esta constante en `TablaHash.java`, se observa el fenómeno de **agrupamiento primario** (*primary clustering*), disparando las colisiones y degradando el tiempo de búsqueda.

---

## 🛠️ Requisitos
* **Java Development Kit (JDK)** 8 o superior.
*
