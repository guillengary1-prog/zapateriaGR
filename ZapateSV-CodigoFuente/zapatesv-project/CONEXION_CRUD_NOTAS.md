# Revision de conexion BD y CRUD

Problema probable:
- `spring.jpa.hibernate.ddl-auto=update` crea/actualiza tablas, pero NO crea la base de datos si `zapatesv_db` no existe.
- La URL anterior era `jdbc:mysql://localhost:3306/zapatesv_db?...`; si no se importaba primero `database/zapatesv_db.sql`, el CRUD no podia persistir.

Cambio aplicado:
- Se agrego `createDatabaseIfNotExist=true` a `spring.datasource.url`.
- Se dejaron variables de entorno opcionales: `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`.
- Se agrego logging de SQL y parametros para verificar INSERT/UPDATE en consola.

Configuracion actual:
```properties
spring.datasource.url=jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:zapatesv_db}?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=America/El_Salvador&allowPublicKeyRetrieval=true
spring.datasource.username=${DB_USER:root}
spring.datasource.password=${DB_PASSWORD:}
```

Pasos para probar:
1. Iniciar MySQL en XAMPP.
2. Verificar usuario/clave. En XAMPP normalmente es `root` sin clave; si tiene clave, configurar `DB_PASSWORD` o editar `application.properties`.
3. Ejecutar el proyecto.
4. Entrar a `http://localhost:8080/zapatesv/admin`.
5. Crear una zapateria o producto y revisar la consola: deben aparecer sentencias `insert`.
6. Confirmar en phpMyAdmin en la base `zapatesv_db`.

Si todavia no guarda:
- Revisar en consola el error exacto de MySQL.
- Confirmar que el puerto sea 3306.
- Confirmar que no se este usando otra instancia de MySQL/MariaDB.
