# Sistema Academico - Instituto (JavaFX + MySQL)

**Estudiante:** Mateo Andramunio  
**Materia:** Programacion Orientada a Objetos - ESFOT

## Descripcion
Aplicacion de escritorio desarrollada en JavaFX que permite autenticar usuarios, consultar informacion academica y registrar calificaciones. Evoluciona el proyecto de consola "Instituto" (taller anterior) a una interfaz grafica con FXML, manteniendo la conexion a MySQL mediante JDBC y el patron DAO.

## Tecnologias
- Java 21
- JavaFX 21
- FXML + Scene Builder
- JDBC (MySQL Connector/J 9.1.0)
- MySQL 8 (XAMPP / phpMyAdmin)
- Maven
- IntelliJ IDEA
- Git y GitHub

## Arquitectura
El proyecto separa la aplicacion en capas (paquetes):

```
Usuario -> FXML (vista) -> Controladores JavaFX -> DAO -> Conexion JDBC -> MySQL
```

Estructura principal:
```
InstitutoJavaFX/
  pom.xml
  README.md
  .gitignore
  sql/
    instituto.sql
  capturas/
  src/main/java/
    module-info.java
    ec/edu/esfot/instituto/
      HelloApplication.java        (clase principal JavaFX)
      Launcher.java                (lanzador)
      Sesion.java                  (guarda el usuario autenticado)
      conexiones/
        conectorMysql.java         (abre la conexion JDBC)
      modelos/
        Estudiante.java
        Asignatura.java
        Usuario.java
        Nota.java
      dao/
        EstudianteDAO.java
        AsignaturaDAO.java
        UsuarioDAO.java
        NotaDAO.java
      controladores/
        LoginController.java
        MenuEstudianteController.java
        MenuProfesorController.java
        EstudiantesController.java
        AsignaturasController.java
        RegistrarNotaController.java
        NotasController.java
  src/main/resources/ec/edu/esfot/instituto/
    login-view.fxml
    estudiante-menu-view.fxml
    profesor-menu-view.fxml
    estudiantes-view.fxml
    asignaturas-view.fxml
    registrar-nota-view.fxml
    notas-view.fxml
```

- **Modelos**: clases simples con atributos y getters/setters (representan las tablas).
- **DAO**: contienen el SQL (PreparedStatement) y devuelven objetos o listas (no imprimen).
- **Controladores**: manejan los eventos de la interfaz (botones) y llaman a los DAO.
- **FXML**: define la interfaz grafica (se puede editar en Scene Builder).

## Modelo de datos
Base de datos: `instituto` (4 tablas)
- `estudiantes` (id, nombre, apellido, carrera, edad, promedio)
- `asignaturas` (id, nombre, creditos)
- `usuarios` (id, usuario, contrasena SHA2, perfil, estudiante_id)
- `notas` (id, estudiante_id, asignatura_id, profesor_id, calificacion, UNIQUE estudiante+asignatura)

## Instalacion
1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA (como proyecto Maven).
3. Esperar a que Maven descargue las dependencias (JavaFX y MySQL Connector).
4. Verificar que el JDK sea **Java 21**.

## Configuracion de MySQL
1. Iniciar MySQL en XAMPP.
2. Abrir phpMyAdmin e ir a la pestana **SQL**.
3. Ejecutar el script `sql/instituto.sql` (crea la base `instituto`, tablas y datos ficticios).

### Variables de entorno (conexion)
La conexion lee el usuario y contrasena de MySQL desde variables de entorno (no estan escritas en el codigo):
- `MYSQL_USER`
- `MYSQL_PASSWORD`

En IntelliJ: `Run > Edit Configurations > Environment variables`.
Ejemplo con XAMPP:
```
MYSQL_USER=root;MYSQL_PASSWORD=
```

## Ejecucion
- Desde IntelliJ: ejecutar la clase `ec.edu.esfot.instituto.Launcher` (o `HelloApplication`).
- Desde Maven:
```
mvn clean javafx:run
```

## Cuentas ficticias (pruebas)
| Usuario   | Contrasena  | Perfil      |
|-----------|-------------|-------------|
| ana       | ana123      | ESTUDIANTE  |
| luis      | luis123     | ESTUDIANTE  |
| maria     | maria123    | ESTUDIANTE  |
| diego     | diego123    | ESTUDIANTE  |
| sofia     | sofia123    | ESTUDIANTE  |
| carlos    | carlos123   | ESTUDIANTE  |
| valeria   | valeria123  | ESTUDIANTE  |
| jorge     | jorge123    | ESTUDIANTE  |
| profesor  | profe123    | PROFESOR    |
| profesor2 | profe456    | PROFESOR    |

> Las contrasenas se guardan con SHA2 solo con fines academicos (como indica la tarea). No usar credenciales reales.

## Capturas
Colocar las capturas en la carpeta `capturas/` y referenciarlas aqui:
- `capturas/login.png` - Pantalla de inicio de sesion
- `capturas/menu-estudiante.png` - Menu del estudiante
- `capturas/mis-notas.png` - Consulta de notas del estudiante
- `capturas/menu-profesor.png` - Menu del profesor
- `capturas/estudiantes.png` - Consulta de estudiantes
- `capturas/asignaturas.png` - Consulta de asignaturas
- `capturas/registrar-nota.png` - Registro de calificacion
- `capturas/todas-notas.png` - Consulta general de notas

## Resultados de pruebas (manuales)
| N | Prueba | Resultado esperado | Estado |
|---|--------|--------------------|--------|
| 1 | Login estudiante valido | Menu estudiante | Pendiente |
| 2 | Login profesor valido | Menu profesor | Pendiente |
| 3 | Credenciales incorrectas | Acceso rechazado | Pendiente |
| 4 | Campos de login vacios | Validacion | Pendiente |
| 5 | Consultar notas propias | Solo sus notas | Pendiente |
| 6 | Consultar estudiantes | Datos de MySQL | Pendiente |
| 7 | Consultar asignaturas | Datos de MySQL | Pendiente |
| 8 | Registrar nota valida | Registro persistente | Pendiente |
| 9 | Nota negativa | Rechazo | Pendiente |
| 10| Nota superior a 10 | Rechazo | Pendiente |
| 11| Texto como nota | Validacion | Pendiente |
| 12| Nota duplicada | Rechazo | Pendiente |
| 13| Sin estudiante | Validacion | Pendiente |
| 14| Sin asignatura | Validacion | Pendiente |
| 15| Consultar todas las notas | Listado general | Pendiente |
| 16| Estudiante intenta operacion de profesor | Acceso denegado | Pendiente |
| 17| Cerrar sesion | Regreso al login | Pendiente |
| 18| Ingresar con otro usuario | Cambio de perfil | Pendiente |
| 19| Reiniciar aplicacion | Datos persistentes | Pendiente |
| 20| MySQL no disponible | Error controlado | Pendiente |

> Marcar cada fila como OK/NO al ejecutar las pruebas.
