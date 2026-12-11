# CLUB DEPORTIVO BRANDON

**Sistema de gestión para clubes deportivos**

Aplicación móvil desarrollada para facilitar la administración y organización de las actividades de un club deportivo. Permite gestionar personas, usuarios, equipos, campeonatos e inscripciones mediante una interfaz Android y una base de datos SQLite local.

## Descripción del proyecto

CLUB DEPORTIVO BRANDON es una aplicación Android nativa orientada a mejorar el control de la información de un club deportivo. Su funcionamiento permite registrar y consultar información, administrar cuentas según sus roles y mantener organizados los datos de las principales actividades deportivas.

El sistema trabaja de manera local en el dispositivo, por lo que no necesita una conexión permanente a Internet para utilizar sus funciones principales.

## Tecnologías utilizadas

- **Lenguaje de programación:** Java 17.
- **Interfaz gráfica:** XML.
- **Plataforma:** Android.
- **Base de datos:** SQLite.
- **Gestión de base de datos:** SQLiteOpenHelper.
- **Componentes visuales:** Material Components.
- **Herramienta de desarrollo:** Android Studio.
- **Android Gradle Plugin:** 8.7.3.
- **Compile SDK:** 35.
- **Min SDK:** 23.

## Funcionalidades principales

### 1. Inicio de sesión
- Acceso mediante correo electrónico y contraseña.
- Validación de credenciales y roles.
- Control del estado de las cuentas.
- Restricción de acceso para usuarios inactivos.

### 2. Panel principal
- Visualización de los principales módulos del sistema.
- Resumen de registros de personas, usuarios, equipos, campeonatos e inscripciones.
- Navegación según el rol de cada usuario.

### 3. Gestión de personas
- Registro de personas.
- Consulta y búsqueda por DNI, nombres y apellidos.
- Visualización y edición de información.
- Activación y desactivación de registros.
- Eliminación de personas.

### 4. Gestión de usuarios
- Registro de cuentas de acceso.
- Asociación opcional con una persona registrada.
- Asignación de roles.
- Activación y desactivación de cuentas.
- Protección para evitar que un usuario desactive su propia cuenta desde el listado.

### 5. Gestión de equipos
- Registro y edición de equipos.
- Búsqueda de equipos.
- Activación y desactivación.
- Asignación de un delegado responsable.

### 6. Gestión de campeonatos
- Registro de campeonatos.
- Edición de información.
- Búsqueda y consulta.
- Control del estado del campeonato.
- Validación de fechas de inicio y finalización.

### 7. Gestión de inscripciones
- Selección de equipos y campeonatos activos.
- Registro de inscripciones.
- Control del estado de las inscripciones.
- Prevención de registros duplicados para un mismo equipo y campeonato.

### 8. Gestión del perfil
- Consulta de información de la cuenta.
- Visualización del rol asignado.
- Cambio de contraseña.
- Cierre de sesión.

## Roles del sistema

El sistema cuenta con tres tipos de usuarios:

| Rol | Permisos principales |
|---|---|
| ADMIN | Administración de personas, usuarios, equipos, campeonatos e inscripciones. |
| DELEGADO | Consulta de información deportiva y gestión de inscripciones. |
| JUGADOR | Acceso limitado a la información de su perfil. |

La navegación y las opciones disponibles se adaptan a los permisos de cada rol.

## Estructura del proyecto

```text
CLUB_DEPORTIVO_BRANDON/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/com/clubdeportivo/app/
│           │   ├── LoginActivity.java
│           │   ├── DashboardActivity.java
│           │   ├── DatabaseHelper.java
│           │   ├── model/
│           │   └── data/
│           │       ├── db/
│           │       ├── dao/
│           │       ├── security/
│           │       └── executor/
│           │
│           ├── res/
│           │   ├── layout/
│           │   ├── drawable/
│           │   ├── menu/
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── database/
│   └── mysql_schema.sql
│
├── README.md
└── settings.gradle.kts
```

## Base de datos

La aplicación utiliza SQLite para almacenar la información en el almacenamiento privado del dispositivo.

La base de datos se denomina `club_deportivo.db` y contiene las siguientes tablas principales:

- `personas`: información de los integrantes del club.
- `usuarios`: cuentas de acceso y roles.
- `equipos`: información de los equipos deportivos.
- `campeonatos`: datos de los campeonatos.
- `inscripciones`: registros de participación de los equipos.

Se utilizan claves foráneas para mantener las relaciones entre los registros y restricciones para evitar inscripciones duplicadas.

El archivo `database/mysql_schema.sql` contiene un esquema de referencia para una posible implementación futura con MySQL. La aplicación actual utiliza SQLite.

## Seguridad

- Validación de credenciales durante el inicio de sesión.
- Contraseñas protegidas mediante PBKDF2-HMAC-SHA256.
- Uso de salt aleatorio y 120 000 iteraciones para el proceso de hash.
- Control de permisos según el rol del usuario.
- Restricción de acceso a cuentas inactivas.
- Almacenamiento local de la información en el dispositivo.

## Configuración del entorno

Para trabajar con el proyecto se requiere:

1. Android Studio.
2. Java Development Kit (JDK) 17.
3. Android SDK Platform 35.
4. Una instalación de Gradle compatible con Android Gradle Plugin 8.7.3.
5. Un emulador Android o un dispositivo físico para ejecutar la aplicación.

Abre la carpeta principal del proyecto desde Android Studio y espera a que finalice la sincronización de Gradle antes de ejecutar el módulo `app`.

**Nota técnica:** La configuración actual del proyecto no incluye Gradle Wrapper. Es necesario contar con una instalación local de Gradle compatible para realizar la sincronización y compilación.

## Usuarios de demostración

Para las pruebas iniciales se consideran las siguientes cuentas:

| Rol | Correo electrónico | Contraseña inicial |
|---|---|---|
| ADMIN | admin@clubdemo.com | 123456 |
| DELEGADO | carlos@clubdemo.com | 123456 |
| JUGADOR | brandon@clubdemo.com | 123456 |

Estas cuentas están destinadas a demostraciones académicas. Se recomienda cambiar las contraseñas antes de utilizar el sistema en un entorno real.

## Alcance del sistema

El proyecto está enfocado en la administración local de la información de un club deportivo. Incluye el control de usuarios, personas, equipos, campeonatos e inscripciones.

No contempla conexión con servidores externos, sincronización en línea ni administración remota. Su almacenamiento y funcionamiento principal se realizan directamente en el dispositivo Android.

## Autor

**Proyecto:** CLUB DEPORTIVO BRANDON  
**Tipo:** Aplicación móvil Android nativa  
**Área:** Desarrollo de software  
**Tecnologías principales:** Java, XML y SQLite

---

*CLUB DEPORTIVO BRANDON – Organización y gestión deportiva en una sola aplicación.*