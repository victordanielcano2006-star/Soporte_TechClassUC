# Soporte_TechClassUC (Gestión de Clientes)

Aplicación de escritorio desarrollada en **Java** con interfaz gráfica (**Java Swing**) y gestionada con **Maven** en **Apache NetBeans IDE 25** para la gestión de atención a clientes mediante pestañas, colas de prioridad, historial, cancelaciones y registro de operaciones[cite: 19, 20, 21, 22, 23].

## ✨ Funcionalidades

El sistema está organizado en **5 pestañas principales**:

1. **Registro de clientes**
   * Formulario para ingresar **ID**, **Nombre**, **Tipo de solicitud** y **Prioridad**.
   * Botón **Registrar cliente** para añadirlo a la cola de espera.
   * Tabla con las columnas: `ID`, `Nombre`, `Tipo Solicitud` y `Prioridad`.
   * Contador en tiempo real de **Usuarios en espera**.

2. **Control de atención**
   * Permite gestionar la atención mediante los botones **Atender nuevo cliente** y **Finalizar Atención**.
   * Tabla visual con el cliente que se encuentra en atención (`ID`, `Nombre`, `Tipo Solicitud` y `Prioridad`).

3. **Historial de atención (Clientes atendidos)**
   * Búsqueda directa por **ID** (**Buscar por ID**).
   * Filtro desplegable por tipo de solicitud: **Soporte**, **Mantenimiento** y **Reclamo**.
   * Tabla con `ID`, `Nombre`, `Tipo Solicitud`, `Prioridad` y **Tiempo (s)**.
   * Estadísticas en pantalla: **Total atendidos** y **Promedio atención (seg)**.

4. **Cancelaciones**
   * Permite eliminar un cliente de la cola ingresando el **ID del cliente que desea eliminar** (**Eliminar cliente**).
   * Botón **Deshacer acción** para revertir la última operación de cancelación.

5. **Registro de operaciones**
   * Botón **Ver operaciones** para consultar el log detallado con fecha, hora, acción realizada y datos del cliente (por ejemplo: `[17/12/2026 14:15:22] AGREGAR -> ID: 4515 | edrf | Mantenimiento | Media`)[cite: 19, 20, 21, 22, 23].

## 🛠️ Tecnologías utilizadas

* **Java**
* **Java Swing** (Interfaz gráfica con `JTabbedPane`, tablas y formularios)
* **Apache Maven** (`pom.xml`)
* **Apache NetBeans IDE 25**[cite: 19]

## 📋 Requisitos previos

* Tener instalado el **JDK** (Java Development Kit).
* Tener instalado **Apache Maven** (o usar un IDE como NetBeans / IntelliJ IDEA que lo incluya).

## 🚀 Cómo ejecutar el proyecto

