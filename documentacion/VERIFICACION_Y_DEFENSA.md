# Verificación técnica — CLUB DEPORTIVO BRANDON

## Arquitectura para explicar

- `model/`: clases que representan personas, usuarios, equipos, campeonatos, inscripciones, estados y filtros.
- `data/db/DbContract.java`: nombres compartidos de tablas y columnas.
- `DatabaseHelper.java`: SQLiteOpenHelper original ampliado; crea tablas, habilita claves foráneas, realiza la migración de versión 1 a 2 y contiene consultas/operaciones de persistencia.
- `data/dao/`: fachadas por entidad para separar las llamadas de acceso a datos.
- `data/security/PasswordUtils.java`: hash y verificación de claves mediante PBKDF2-HMAC-SHA256.
- `data/executor/AppExecutors.java`: ejecutor de disco usado en la autenticación para no ejecutar PBKDF2 en el hilo de interfaz.
- `LoginActivity.java` y `DashboardActivity.java`: pantallas y navegación por rol.

## Relaciones SQLite

- `usuarios.dni` referencia `personas.dni` y se establece a NULL al eliminar la persona.
- `equipos.delegado_dni` referencia a la persona delegada.
- `inscripciones.equipo_id` referencia a `equipos.id`.
- `inscripciones.campeonato_id` referencia a `campeonatos.id`.
- `inscripciones.usuario_id` referencia a `usuarios.id`.
- `UNIQUE(equipo_id, campeonato_id)` evita inscribir dos veces el mismo equipo en el mismo campeonato.

## Verificaciones realizadas en este entorno

- Se inspeccionó el contenido del ZIP de partida y se mantuvieron sus Activities, layouts, menús y recursos.
- Los 26 archivos XML de recursos/manifiesto se analizaron y son XML bien formado.
- El análisis sintáctico estático de Java no detectó errores de sintaxis. La compilación Android completa no se pudo ejecutar porque este entorno no dispone de Android SDK ni Gradle.
- Se ejecutó el DDL SQLite extraído del helper en SQLite local: se crearon las cinco tablas principales, se insertaron registros relacionados y se comprobó que la restricción de inscripción duplicada y la validación de fechas rechazan datos inválidos.

## Pruebas pendientes en Android Studio

Marcar luego de ejecutar en un emulador o teléfono real:

- [ ] Sincronizar Gradle con JDK 17, AGP 8.7.3 y Gradle 8.9.
- [ ] Compilar e instalar la aplicación.
- [ ] Probar los tres accesos de demostración.
- [ ] Comprobar rechazo de clave incorrecta y cuenta inactiva.
- [ ] Registrar, buscar, editar, desactivar y eliminar una persona.
- [ ] Crear un usuario vinculado a persona y revisar la correspondencia de rol.
- [ ] Comprobar que un usuario no puede desactivar su propia cuenta.
- [ ] Crear y editar equipo con delegado activo.
- [ ] Crear y editar campeonato con fechas válidas.
- [ ] Inscribir un equipo en un campeonato y comprobar que el duplicado se rechaza.
- [ ] Comprobar que el delegado solo administra inscripciones de su equipo.
- [ ] Cerrar sesión, volver a ingresar y comprobar persistencia de datos.
- [ ] Revisar visualización en pantallas pequeñas y grandes.

No se marca ninguna prueba de ejecución Android como completada hasta realizarla realmente.
