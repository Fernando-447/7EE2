# Sistema de Inventario de Herramientas (Módulo Core)

**Desarrollador (Miembro Clave):** Vega Negrete Fernando  
**Institución:** Universidad Tecnológica del Norte de Guanajuato (UTNG)  
**Asignatura:** Programación Orientada a Objetos / Proyecto Integrador  
**Período:** 2025  

## 📋 Resumen del Proyecto

Esta es mi contribución individual (Módulo Core) para el **Sistema de Inventario de Herramientas**, una aplicación de escritorio desarrollada en Java para la gestión integral de materiales consumibles y no consumibles en entornos educativos. 

El enfoque principal de este repositorio es demostrar una **arquitectura limpia, escalable y altamente profesional** (Arquitectura MVC con patrón DAO) y un diseño de base de datos robusto creado 100% por mí, que posteriormente sirvió como punto de partida y base central para la integración del trabajo colaborativo de todo el equipo.

## 🏆 Aspectos Técnicos y Liderazgo (Mi Contribución)

- **Arquitectura MVC Profesional:** Separación estricta y lógica en capas (Model, View, Controller) con responsabilidades únicas que garantizan alta cohesión.
- **Patrón DAO con Interfaces:** Total abstracción de acceso a datos para mayor escalabilidad, encapsulación completa y facilidad para testing, aventajando la implementación original del proyecto conjunto.
- **Responsable al 100% de la Base de Datos:** Modelo Relacional normalizado (3FN), diseñado desde cero y altamente optimizado con índices y uso de Foreign Keys con cascadas efectivas.
- **Seguridad y Type Safety:** Uso de enumeraciones (Enums) para manejar `EstadoMaterial` y `DisposicionMaterial`, previniendo errores de ejecución en tiempo real ("runtime errors").
- **Implementación del Patrón Singleton:** Centralización de la configuración de conexión a la base de datos MySQL (JDBC) en un solo punto para eliminar duplicidad de código.
- **Calidad de Código y Limpieza:** Refactorización continua mediante buenas prácticas y principios SOLID, resultando en un código conciso, bien documentado y production-ready (29 archivos estratégicos contra más de 87 en el integrado).

## 💻 Entorno Técnico
- **Lenguaje:** Java (JDK 8+)
- **Interfaz Gráfica:** Java Swing
- **Base de Datos:** MySQL 8.0
- **Herramientas de Build:** Apache Ant, NetBeans IDE, MySQL Connector/J

## 🛠️ Ejecución del Proyecto

1. Crea la base de datos en MySQL y asegúrate de importar el script correspondiente.
2. Configura las librerías necesarias en tu IDE (Connector/J).
3. Compila y ejecuta la clase principal desde NetBeans o vía terminal `java -jar "dist/7EE2.jar"`.

## 📄 Licencia

**© 2026 Vega Negrete Fernando. Todos los derechos reservados.**

Este proyecto fue desarrollado como parte del curso de Programación Orientada a Objetos y Proyecto Integrador en la UTNG. El código fuente es privado y no se permite su uso, distribución o modificación sin autorización del autor.
