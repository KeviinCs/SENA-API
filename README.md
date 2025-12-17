# Proyecto API – Registro e Inicio de Sesión
Aprendiz: Kevin  
Programa: Análisis y Desarrollo de Software  
Componente: Construcción de API

## Descripción
Este proyecto consiste en el diseño y desarrollo de un servicio web que permite
el registro y el inicio de sesión de usuarios.  
El servicio recibe un nombre de usuario y una contraseña, valida la información
y devuelve un mensaje de autenticación satisfactoria o error en la autenticación.

El proyecto fue desarrollado utilizando Java y Spring Boot, aplicando las
prácticas de programación y versionamiento con Git y GitHub.

---

## Tecnologías utilizadas
- Java
- Spring Boot
- MySQL
- IntelliJ IDEA Community
- Git y GitHub

---

## Base de datos
Nombre de la base de datos: sena_proyecto_api

---
## Tabla
Tabla creada: Usuarios
Campos de la tabla:
- ID (long) (Identificador de usuario)
- Username (String) (Nombre de usuario)
- Password (String) (Contraseña de usuario)
---
## Servicios web API
Registro de usuario:
Este servicio permite registrar un nuevo usuario en el sistema.

URL: POST http://localhost:8080/api/registro

parametros de entrada: 
- username (String): nombre de usuario0 
- password (String): contraseña del usuario

Respuesta exitosa: "Usuario registrado correctamente"

Posibles respuestas del servicio:
- "Usuario registrado correctamente"
- "El usuario ya existe"
---
## Inicio de sesión
Este servicio permite validar el acceso de un usuario registrado.

URL: POST http://localhost:8080/api/login

Parámetros de entrada:
- username (String): nombre de usuario
- password (String): contraseña del usuario

Respuesta exitosa: "Autenticación satisfactoria"

Posibles respuestas del servicio:
- "Autenticación satisfactoria"
- "Error en la autenticación"
- "Usuario no encontrado"
---
## Estructura del proyecto
El proyecto se organizó utilizando una arquitectura en capas para facilitar
el mantenimiento y la comprensión del código:

- controller: contiene los controladores REST
- service: contiene la lógica de negocio
- repository: contiene el acceso a datos
- model: contiene las entidades del sistema
---
## Control de versiones
El proyecto fue versionado utilizando Git y publicado en un repositorio remoto
en GitHub, permitiendo el control de cambios y el respaldo del código fuente.
---
## Conclusión
Con el desarrollo de este proyecto se logró implementar un servicio web funcional
que cumple con los requerimientos del componente Construcción de API, permitiendo
el registro y la autenticación de usuarios de manera correcta y segura.