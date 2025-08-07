# Sistema de Gestión de Proyectos

Este es un sistema de escritorio desarrollado en Java con Swing que permite gestionar proyectos y tareas. La aplicación utiliza una arquitectura por capas (Modelo, DAO, Servicio, UI) y se conecta a una base de datos SQL Server mediante JDBC.

## Características

- Gestión de proyectos y tareas.
- Interfaz gráfica amigable con `JTabbedPane`.
- Conexión a base de datos con clase `Conexion.java`.
- Acceso a datos a través de DAOs (`ProyectoDB`, `TareaDB`).
- Lógica de negocio separada en servicios (`ProyectoServicio`, `TareaServicio`).
- Buenas prácticas de programación orientada a objetos.

## Estructura del Proyecto

src/
│
├── modelo/ # Clases Proyecto.java, Tarea.java
├── dao/ # Clases ProyectoDB.java, TareaDB.java
├── servicio/ # Clases ProyectoServicio.java, TareaServicio.java
├── ui/ # Interfaz gráfica (SistemaFrame.java)
└── Conexion/ # Clase Conexion.java
