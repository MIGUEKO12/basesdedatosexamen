Taller 7 - API de Monedas
Braiam Solano

Que hay en la carpeta
- apimoneda: el proyecto en Spring Boot
- baseDatos: DDL, DML y el script para crear el usuario de la API
- postman: coleccion para probar la API
- apimoneda/requests: ejemplos en archivo .http (VS Code)

Como ejecutarlo

1. En SQL Server Management Studio ejecutar "DDL Monedas.sql" y despues "DML Monedas.sql". Cada uno una sola vez. Si se ejecuta el DML otra vez sale error de llave duplicada, es normal porque los datos ya estan cargados.

2. Ejecutar "Crear usuario apimoneda.sql". El servidor debe tener activado el modo de autenticacion de Windows y SQL Server (propiedades del servidor, Seguridad). Si se cambia hay que reiniciar el servicio.

3. Abrir una terminal dentro de la carpeta apimoneda y ejecutar:

   .\mvnw.cmd spring-boot:run

   No hace falta tener Maven instalado. Se necesita Java 17 o superior.

4. Cuando aparezca "Started ApiApplication" abrir en el navegador:

   http://localhost:8080/swagger-ui/index.html

Para probar
- GET /api/monedas/listar deberia mostrar 177 monedas.
- GET /api/monedas/listarporperiodo/35?desde=2018-01-01&hasta=2018-06-01 muestra los cambios de la moneda 35 en ese rango.
- Tambien se puede usar GET /api/monedas/listarporperiodo con este body en JSON (Postman):
  {"desde":"2018-01-01","hasta":"2018-06-01","sigla":"COP"}
- Cada tabla (monedas, paises, cambiosmoneda, usuarios) tiene listar, {id}, agregar, modificar y eliminar/{id}.
- Para Postman importar postman/API-Monedas.postman_collection.json y correr la coleccion (Run collection). Va en orden: usuarios, monedas, paises, cambios y al final elimina lo que creo.
- Orden para probar a mano: usuarios, monedas, paises, cambiosmoneda. Para borrar al reves, porque una moneda con paises o cambios no se puede eliminar (eliminar devuelve false).

Si da error

- "Port 8080 was already in use": hay otra aplicacion usando el puerto. Cerrar la otra terminal donde corre la API, o agregar server.port=8081 en application.properties.

- "Login failed for user": el usuario o la clave de application.properties no coinciden con SQL Server. Se pueden poner los propios en spring.datasource.username y spring.datasource.password.

- "Cannot open database Monedas": no se ha ejecutado el DDL.

- "The TCP/IP connection to the host failed": activar TCP/IP en SQL Server Configuration Manager (puerto 1433) y reiniciar el servicio. Si el servidor es una instancia con nombre, la URL queda asi:
  jdbc:sqlserver://localhost\\SQLEXPRESS;databaseName=Monedas;encrypt=false;trustServerCertificate=true

- "mvn no se reconoce": usar .\mvnw.cmd en lugar de mvn.

Configuracion de la base de datos
Esta en apimoneda/src/main/resources/application.properties.
