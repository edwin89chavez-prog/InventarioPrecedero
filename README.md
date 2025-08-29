# Aplicación de Inventario

Este proyecto es una aplicación de inventario construida con **Spring Boot (Java)**, **MySQL** y **React**. Este README explica cómo ejecutar la aplicación usando **Docker Compose**.

---

## Requisitos

Antes de comenzar, asegúrate de tener instalados:

- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)

Opcionalmente:

- [Node.js](https://nodejs.org/) y [npm](https://www.npmjs.com/) si deseas ejecutar el front-end de manera local.

---

Se creo un archivo dockerFile y docker-compose para ejecutar la aplicación en un contenedor Docker realizando los siguientes pasos:

1. Abrir una consola de comandos e ir a la ruta del proyecto.
2. Ejecutar el siguiente comando "docker-compose up --build" sin las comillas, este comando ejecuta múltiples servicios basado en el archivo docker-compose.yml. Para este proyecto necesito tener aparte de la aplicacion una BD Mysql.

Después de ejecutar los comandos la aplicación ya quedara desplegada.

## Abrir Frontend

Abrir una ventana del navegador y apuntar a la siguiente ruta:

http://localhost:3000/

Nota: Para poder ver el producto y su estado es necesario primero crear el producto y luego registrar la entrada (lote).
