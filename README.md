# Fidness

Proyecto final del curso Programación Cliente-Servidor Concurrente.

**Estudiante:** Ramón Enrique Rodríguez Núñez  
**Universidad:** Universidad Fidélitas

## Descripción

Fidness es una aplicación de escritorio desarrollada en Java para la gestión de ejercicios y rutinas de gimnasio. Permite a los usuarios consultar información sobre los ejercicios, conocer sus instrucciones y crear rutinas personalizadas.

La aplicación utiliza una arquitectura cliente-servidor mediante sockets e hilos, con una base de datos MySQL para almacenar la información.

## Funcionalidades

- Inicio y cierre de sesión.
- Validación de campos y credenciales.
- Registro de ejercicios.
- Consulta de ejercicios por categoría.
- Visualización de descripciones e instrucciones.
- Creación de rutinas personalizadas.
- Consulta de rutinas guardadas.
- Exportación de rutinas a archivos TXT.

## Tecnologías utilizadas

- Java.
- Apache NetBeans IDE.
- Java Swing.
- MySQL.
- JDBC.
- Sockets.
- Multihilos.
- Manejo de archivos.

## Estructura del proyecto

### ClienteFidness

Contiene las interfaces gráficas, las clases del modelo y la comunicación con el servidor.

### ServidorFidness

Se encarga de recibir las solicitudes de los clientes, administrar las sesiones y realizar las operaciones con la base de datos.

### Fidness.sql

Contiene las instrucciones necesarias para crear la base de datos, las tablas y los registros iniciales.

## Base de datos

La base de datos se llama `fidness` y contiene las siguientes tablas:

- usuarios
- categorias
- ejercicios
- rutinas
- rutina_ejercicio

## Requisitos

- JDK 23.
- Apache NetBeans IDE.
- MySQL Server 8.0.
- MySQL Workbench.
- MySQL Connector/J (incluido en la carpeta lib del servidor).

## Instrucciones de ejecución

1. Descargar el repositorio.
2. Abrir MySQL Workbench.
3. Ejecutar el archivo `Fidness.sql`.
4. Abrir los proyectos ClienteFidness y ServidorFidness en NetBeans.
5. Ejecutar `VentanaServidor.java`.
6. Ingresar la contraseña del usuario root de MySQL.
7. Presionar el botón Iniciar servidor.
8. Ejecutar `VentanaInicioSesion.java` del proyecto ClienteFidness.
9. Iniciar sesión con el usuario de prueba.

## Usuario de prueba

- Usuario: fidelitas
- Contraseña: 1234

## Configuración de conexión

- Servidor: localhost
- Puerto del servidor: 5000
- Puerto de MySQL: 3306
- Base de datos: fidness

## Mejoras respecto al Avance 2

- Separación del proyecto en cliente y servidor.
- Implementación de comunicación mediante sockets.
- Atención de clientes mediante hilos.
- Almacenamiento de información en MySQL.
- Implementación de sesiones de usuario.
- Creación y exportación de rutinas personalizadas.
