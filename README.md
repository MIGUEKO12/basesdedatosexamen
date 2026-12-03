Requisitos: Java 17 o superior y SQL Server con autenticacion mixta (usuario y clave).

PASOS

1. En SQL Server Management Studio ejecutar "baseDatos/DDL Monedas.sql".
2. Ejecutar "baseDatos/DML Monedas.sql" (una sola vez, tarda un poco).
3. Ejecutar "baseDatos/Crear usuario apimoneda.sql".
4. Abrir una terminal en la carpeta apimoneda y ejecutar:
   .\mvnw.cmd spring-boot:run
5. Esperar el mensaje "Started ApiApplication".
6. Abrir http://localhost:8080/swagger-ui/index.html para probar los endpoints.

PRUEBA AUTOMATICA (Probar-API.ps1)

Este script prueba agregar, listar, obtener, modificar y eliminar en las 4 tablas, los casos de error (404 y 400) y la consulta por periodo. Al terminar borra lo que creo.

1. Dejar la API corriendo (paso 4).
2. Abrir otra terminal de PowerShell en la carpeta donde esta Probar-API.ps1.
3. Ejecutar:
   powershell -ExecutionPolicy Bypass -File .\Probar-API.ps1
4. Cada prueba sale como OK (verde) o FALLO (rojo). Al final muestra el resumen, por ejemplo: "Resultado: 34 bien, 0 mal".

SI DA ERROR

- "Port 8080 was already in use": cerrar la otra aplicacion que usa el puerto, o agregar server.port=8081 en application.properties (y cambiar el puerto en el script).
- "Login failed for user": revisar usuario y clave en apimoneda/src/main/resources/application.properties.
- "Cannot open database Monedas": falta ejecutar el DDL.
- "The TCP/IP connection failed": activar TCP/IP en SQL Server Configuration Manager (puerto 1433) y reiniciar el servicio.
- Muchos FALLO en el script: la API no esta corriendo.
