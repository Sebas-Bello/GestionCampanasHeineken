# Sistema de Gestión de Campañas Publicitarias

## Información del proyecto

**Aprendiz:** Joan Sebastián Bello Garzón

**Programa:** Análisis y Desarrollo de Software

**Ficha:** 3336154

**Institución:** SENA

**Evidencia:** GA7-220501096-AA2-EV01

## Descripción

Este proyecto corresponde al desarrollo de un módulo
de gestión de campañas publicitarias, relacionado
con la solución de software propuesta para Heineken.

El módulo permite administrar información de campañas
mediante una aplicación desarrollada en Java,
conectada a una base de datos MySQL utilizando JDBC.

## Tecnologías utilizadas

- Java
- Apache Maven
- MySQL
- JDBC
- Visual Studio Code
- Git y GitHub

## Funcionalidades

1. Registrar campañas publicitarias.
2. Consultar campañas almacenadas.
3. Actualizar el estado de una campaña.
4. Eliminar campañas mediante su identificador.

## Estructura del proyecto

- App.java: menú principal de la aplicación.
- ConexionBD.java: conexión JDBC con MySQL.
- Campana.java: modelo de datos de campañas.
- CampanaDAO.java: operaciones CRUD.
- gestion_campanas.sql: creación de la base de datos.

## Configuración

1. Tener instalado Java y Maven.
2. Tener MySQL Server funcionando.
3. Ejecutar el script database/gestion_campanas.sql.
4. Configurar las variables de entorno DB_USER y DB_PASSWORD.
5. Compilar el proyecto con Maven.
6. Ejecutar la aplicación.

## Compilación

mvn clean compile

## Ejecución

Desde PowerShell, en la carpeta del proyecto:

mvn dependency:build-classpath "-Dmdep.outputFile=classpath.txt"

$cp = (Get-Content .\classpath.txt -Raw -Encoding UTF8).Trim()

java -cp "target\classes;$cp" com.heineken.campanas.App

## Observaciones

El proyecto implementa las cuatro operaciones CRUD
mediante JDBC y consultas SQL parametrizadas.

Los datos utilizados para las pruebas son ficticios.