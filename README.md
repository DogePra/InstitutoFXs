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


<img width="545" height="471" alt="image" src="https://github.com/user-attachments/assets/4cf213f1-1f14-4e06-8ae7-b1a604ba3d0a" />

<img width="312" height="307" alt="image" src="https://github.com/user-attachments/assets/8c09dc6c-b3ce-43f3-b0ba-3d7000ee132d" />


<img width="637" height="487" alt="image" src="https://github.com/user-attachments/assets/6e81d7a4-e7ce-48fa-8b90-b19ad64add49" />

<img width="322" height="420" alt="image" src="https://github.com/user-attachments/assets/c09e6cea-ce3d-4d26-9fd8-f7789f55e4c1" />

<img width="458" height="254" alt="image" src="https://github.com/user-attachments/assets/650768a1-5677-4deb-b8f9-47f88d8c03e0" />

<img width="443" height="245" alt="image" src="https://github.com/user-attachments/assets/c7a2c222-df37-4da3-8705-aa4ffb197c34" />


