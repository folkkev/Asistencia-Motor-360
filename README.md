# ASISTENCIA MOTOR 360

**Sistema de gestión de asistencia vehicular**

## Integrantes

| Integrante | Codigo |
|---|---|
| Ana Sofía Villalobos Pérez | **20242020063**|
| Daniel Santiago Mora Arizala | **20241020123**|
| Kevin Ricardo Vásquez Abril | **20242020195**|

---

## INFORMACIÓN ACADÉMICA

| Campo | Información |
|---|---|
| Asignatura | Ciencias de la Computación I |
| Código | 020-88 |
| Docente | Helio Henry Ramírez Arévalo |
| Universidad | Universidad Distrital Francisco José de Caldas |
| Facultad | Facultad de Ingeniería |
| Programa | Ingeniería de Sistemas |
| Ubicación | Bogotá D.C., Colombia |
| Fecha | Noviembre de 2026 |

---

## DESCRIPCIÓN DEL PROYECTO

**Asistencia Motor 360** es una aplicación de escritorio desarrollada en Java para gestionar los procesos de asistencia vehicular, desde el registro de clientes y recursos hasta la asignación, atención y finalización de solicitudes de servicio.

El sistema permite administrar el personal técnico, las unidades móviles, las solicitudes de asistencia, los maletines de repuestos y los insumos disponibles. Además, organiza las solicitudes según su nivel de prioridad y facilita el seguimiento de los servicios activos.

La aplicación utiliza estructuras de datos implementadas manualmente mediante nodos enlazados, sin recurrir a la API del framework Collections de Java.

---

## OBJETIVOS

- Administrar los clientes, técnicos y unidades móviles.
- Registrar y clasificar las solicitudes de asistencia según sus condiciones.
- Organizar las solicitudes mediante colas de prioridad.
- Asignar los recursos necesarios para atender cada servicio.
- Gestionar los maletines y repuestos mediante estructuras de datos tipo pila.
- Mantener la trazabilidad de las operaciones mediante un mecanismo para deshacer acciones.
- Proporcionar una interfaz gráfica para consultar y administrar la información.
- Generar reportes de las solicitudes solucionadas durante la jornada.

---

## FUNCIONALIDADES PRINCIPALES

### 1. Gestión de clientes

- Registrar clientes con cédula, nombre, tipo y teléfono.
- Consultar los clientes registrados.
- Evitar registros con cédulas duplicadas.
- Eliminar clientes únicamente cuando no tengan solicitudes asociadas.

### 2. Gestión de personal técnico

- Registrar técnicos con identificación, nombre, especialidad, situación actual, sector de patrullaje y estado vigente.
- Consultar el personal técnico registrado.
- Identificar los técnicos disponibles para nuevos servicios.
- Eliminar técnicos únicamente cuando no estén atendiendo un servicio.

### 3. Gestión de unidades móviles

- Registrar unidades móviles con categoría y zona de operación.
- Generar automáticamente un UUID único para cada unidad.
- Administrar los estados operativos de las unidades.
- Consultar la disponibilidad de la flota.
- Impedir la asignación de unidades que estén en mantenimiento, en taller o vinculadas a otro servicio.

### 4. Gestión de solicitudes de asistencia

- Registrar solicitudes vinculadas a clientes existentes.
- Establecer la ubicación, congestión vial, nivel de riesgo y gravedad de la avería.
- Calcular automáticamente el puntaje de prioridad.
- Clasificar las solicitudes en ordinarias, prioritarias y críticas.
- Actualizar las condiciones de solicitudes pendientes y recalcular su prioridad.
- Consultar las solicitudes registradas, pendientes y atendidas.

#### Clasificación de prioridades

El sistema calcula el puntaje de cada solicitud sumando los valores correspondientes al tipo de cliente, la congestión vial, el nivel de riesgo y la gravedad de la avería.

| Prioridad | Puntaje |
|---|---|
| Crítica | 14 puntos o más |
| Prioritaria | Entre 9 y 13 puntos |
| Ordinaria | Menos de 9 puntos |

El orden de atención se determina de la siguiente manera:

1. Primero se atienden las solicitudes críticas.
2. Si no existen solicitudes críticas, se atienden las prioritarias.
3. Si tampoco existen solicitudes prioritarias, se atienden las ordinarias, respetando el orden de llegada.

### 5. Despacho y atención

- Identificar la siguiente solicitud según su prioridad.
- Asignar una unidad móvil, un técnico y un maletín de repuestos.
- Validar la disponibilidad de los recursos antes de realizar una asignación.
- Consultar los servicios que se encuentran en atención.
- Finalizar solicitudes atendidas.
- Liberar los recursos utilizados al solucionar un servicio.
- Registrar la fecha y hora de finalización.

### 6. Gestión de maletines y repuestos

- Registrar y preparar maletines de respuesta rápida.
- Gestionar los maletines disponibles mediante una pila.
- Enviar los maletines utilizados al proceso de auditoría.
- Clasificar los maletines auditados como revisados o descartados.
- Devolver al almacén los maletines que superen la auditoría.
- Preparar y despachar repuestos de alta rotación.
- Consultar los insumos disponibles y los que se encuentran en revisión.

### 7. Deshacer acciones

El sistema incorpora un mecanismo para revertir operaciones recientes siguiendo el principio LIFO (*Last In, First Out*).

Permite deshacer acciones como registros, creación de solicitudes, asignaciones, finalizaciones, eliminaciones, actualizaciones de prioridad, cambios de estado, preparación de repuestos y auditorías, procurando mantener la consistencia de la información.

### 8. Reportes e interfaz gráfica

- Presentar una panorámica general del funcionamiento del sistema.
- Consultar clientes, técnicos y unidades móviles registrados.
- Visualizar las solicitudes según su estado y prioridad.
- Consultar los servicios activos y los insumos en revisión.
- Mostrar el historial reciente de acciones.
- Exportar un reporte CSV con las solicitudes solucionadas durante el día.
- Presentar mensajes informativos sobre el resultado de las operaciones.

---

## ARQUITECTURA DEL SISTEMA

El proyecto utiliza el patrón **Modelo-Vista-Controlador (MVC)**, que separa la administración de los datos, la lógica de negocio y la interfaz gráfica.

### Modelo

Contiene las clases que representan las entidades del sistema y las estructuras de datos utilizadas para administrar la información.

Sus responsabilidades incluyen:

- Gestionar clientes, técnicos y unidades móviles.
- Administrar las solicitudes de asistencia.
- Controlar las asignaciones y finalizaciones de servicios.
- Gestionar maletines y repuestos.
- Implementar las reglas de negocio.
- Administrar las estructuras de datos y las operaciones reversibles.

### Controlador

Actúa como intermediario entre el modelo y la vista.

Se encarga de recibir las solicitudes de la interfaz, invocar las operaciones correspondientes del modelo, validar los resultados y proporcionar los datos necesarios para actualizar la vista.

### Vista

Contiene la interfaz gráfica desarrollada con Java Swing.

Permite al usuario interactuar con los diferentes módulos del sistema mediante formularios, tablas, botones, consultas y mensajes informativos.

---

## ESTRUCTURAS DE DATOS IMPLEMENTADAS

El proyecto utiliza estructuras de datos propias construidas mediante nodos enlazados, sin recurrir a las implementaciones del framework Collections de Java.

| Estructura | Aplicación |
|---|---|
| Lista enlazada | Almacenar y recorrer clientes, técnicos, unidades y solicitudes. |
| Cola | Organizar las solicitudes de asistencia según su prioridad. |
| Pila | Gestionar maletines, repuestos y operaciones que pueden deshacerse. |
| Nodos enlazados | Construir las estructuras de datos utilizadas por el sistema. |

### Principios utilizados

- **FIFO (First In, First Out):** las solicitudes ordinarias se atienden respetando el orden de llegada.
- **LIFO (Last In, First Out):** los maletines, repuestos y acciones reversibles se gestionan considerando el último elemento agregado.

---

## TECNOLOGÍAS UTILIZADAS

| Tecnología | Versión o implementación |
|---|---|
| Lenguaje de programación | Java |
| JDK | 25 |
| Entorno de desarrollo | Eclipse IDE 2026-06 (4.40.0) |
| Interfaz gráfica | Java Swing |
| Arquitectura | Modelo-Vista-Controlador (MVC) |
| Estructuras de datos | Listas enlazadas, pilas y colas propias |
| Reportes | Archivos CSV |

---

## RESTRICCIONES Y CONSIDERACIONES

- El sistema está desarrollado en Java.
- La aplicación cuenta con una interfaz gráfica de usuario.
- Se aplica el patrón Modelo-Vista-Controlador.
- No se utiliza ninguna API del framework Collections de Java.
- Las listas, pilas y colas son estructuras propias implementadas mediante nodos enlazados.
- Las reglas de negocio se validan antes de ejecutar las operaciones correspondientes.
- Una unidad móvil no puede estar disponible y asignada simultáneamente.
- Un técnico no puede tener más de un servicio activo.
- Una solicitud debe estar vinculada a un cliente registrado.
- Una solicitud solo puede pasar al estado atendida cuando tiene los recursos asignados.

---

## EJECUCIÓN DEL PROYECTO

1. Descargar el archivo comprimido.
2. Descomprimir el archivo.
3. Abrir Eclipse IDE 2026-06 (4.40.0).
4. Seleccionar **File → Import → Existing Projects into Workspace**.
5. Seleccionar la carpeta del proyecto `ASISTENCIA-MOTOR-360`.
6. Verificar que el proyecto esté configurado con JDK 25.
7. Localizar la clase principal `Main.java`.
8. Ejecutar el proyecto mediante **Run As → Java Application**.

Al iniciar la aplicación, se presenta la ventana principal desde la cual se puede acceder a los módulos de gestión y operación.

---

## MÓDULOS DE LA APLICACIÓN

| Módulo | Función |
|---|---|
| Inicio | Presenta la panorámica general del sistema. |
| Clientes | Administración de clientes. |
| Técnicos | Administración del personal técnico. |
| Unidades móviles | Gestión de la flota y su disponibilidad. |
| Solicitudes | Registro y clasificación de solicitudes. |
| Asignaciones | Despacho y seguimiento de servicios. |
| Auditoría | Revisión y clasificación de maletines. |
| Repuestos | Preparación y gestión de repuestos. |
| Reportes | Consulta y exportación de información. |

---

**Universidad Distrital Francisco José de Caldas**  
**Ingeniería de Sistemas**  
**Bogotá D.C. — Noviembre de 2026**
