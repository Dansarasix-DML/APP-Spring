# README: Aplicación simple de Spring Boot
### Daniel Marín López
---

Esta es una aplicación backend simple construida con Spring Boot y Java. Crea una APP básica para gestionar una lista de usuarios almacenada en memoria (sin persistencia en base de datos).

## Requisitos previos

*   Java y JDC instalados en el sistema.
*   Postman o Insomniax instalado en el sistema para probar la API.

## Instalación

Primero instalamos Java y JDC:

```bash
sudo apt install default-jre
sudo apt install default-jdk
```

En este caso, se instala la versión por defecto que es la **21**.

El siguiente paso es crear nuestro proyecto en [Spring Initializr](https://start.spring.io).

![cap00](<img/Captura de pantalla 2026-01-17 182105.png>)

Tras tenerlo listo, creamos el proyecto y obtendremos el archivo **ZIP** con nuestro proyecto base.

Luego lo descomprimimos en la carpeta del proyecto y accedemos a ella.

Para iniciar la aplicación usamos el siguiente comando:

```bash
./mvnw spring-boot:run
```

Si al iniciar la app aparece el siguiente error:
```
***************************
APPLICATION FAILED TO START
***************************

Description:

Failed to configure a DataSource: 'url' attribute is not specified and no embedded datasource could be configured.

Reason: Failed to determine a suitable driver class


Action:

Consider the following:
        If you want an embedded database (H2, HSQL or Derby), please put it on the classpath.
        If you have database settings to be loaded from a particular profile you may need to activate it (no profiles are currently active).

[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  11.822 s
[INFO] Finished at: 2026-01-17T16:19:03+01:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:3.5.9:run (default-cli) on project demo: Process terminated with exit code: 1 -> [Help 1]
org.apache.maven.lifecycle.LifecycleExecutionException: Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:3.5.9:run (default-cli) on project demo: Process terminated with exit code: 1
    at org.apache.maven.lifecycle.internal.MojoExecutor.doExecute2 (MojoExecutor.java:333)
    at org.apache.maven.lifecycle.internal.MojoExecutor.doExecute (MojoExecutor.java:316)
    at org.apache.maven.lifecycle.internal.MojoExecutor.execute (MojoExecutor.java:212)
    at org.apache.maven.lifecycle.internal.MojoExecutor.execute (MojoExecutor.java:174)
    at org.apache.maven.lifecycle.internal.MojoExecutor.access$000 (MojoExecutor.java:75)
    at org.apache.maven.lifecycle.internal.MojoExecutor$1.run (MojoExecutor.java:162)
    at org.apache.maven.plugin.DefaultMojosExecutionStrategy.execute (DefaultMojosExecutionStrategy.java:39)
    at org.apache.maven.lifecycle.internal.MojoExecutor.execute (MojoExecutor.java:159)
    at org.apache.maven.lifecycle.internal.LifecycleModuleBuilder.buildProject (LifecycleModuleBuilder.java:105)
    at org.apache.maven.lifecycle.internal.LifecycleModuleBuilder.buildProject (LifecycleModuleBuilder.java:73)
    at org.apache.maven.lifecycle.internal.builder.singlethreaded.SingleThreadedBuilder.build (SingleThreadedBuilder.java:53)
    at org.apache.maven.lifecycle.internal.LifecycleStarter.execute (LifecycleStarter.java:118)
    at org.apache.maven.DefaultMaven.doExecute (DefaultMaven.java:261)
    at org.apache.maven.DefaultMaven.doExecute (DefaultMaven.java:173)
    at org.apache.maven.DefaultMaven.execute (DefaultMaven.java:101)
    at org.apache.maven.cli.MavenCli.execute (MavenCli.java:919)
    at org.apache.maven.cli.MavenCli.doMain (MavenCli.java:285)
    at org.apache.maven.cli.MavenCli.main (MavenCli.java:207)
    at jdk.internal.reflect.DirectMethodHandleAccessor.invoke (DirectMethodHandleAccessor.java:103)
    at java.lang.reflect.Method.invoke (Method.java:580)
    at org.codehaus.plexus.classworlds.launcher.Launcher.launchEnhanced (Launcher.java:255)
    at org.codehaus.plexus.classworlds.launcher.Launcher.launch (Launcher.java:201)
    at org.codehaus.plexus.classworlds.launcher.Launcher.mainWithExitCode (Launcher.java:361)
    at org.codehaus.plexus.classworlds.launcher.Launcher.main (Launcher.java:314)
Caused by: org.apache.maven.plugin.MojoExecutionException: Process terminated with exit code: 1
    at org.springframework.boot.maven.JavaProcessExecutor.run (JavaProcessExecutor.java:74)
    at org.springframework.boot.maven.RunMojo.run (RunMojo.java:84)
    at org.springframework.boot.maven.AbstractRunMojo.run (AbstractRunMojo.java:255)
    at org.springframework.boot.maven.AbstractRunMojo.execute (AbstractRunMojo.java:218)
    at org.apache.maven.plugin.DefaultBuildPluginManager.executeMojo (DefaultBuildPluginManager.java:126)
    at org.apache.maven.lifecycle.internal.MojoExecutor.doExecute2 (MojoExecutor.java:328)
    at org.apache.maven.lifecycle.internal.MojoExecutor.doExecute (MojoExecutor.java:316)
    at org.apache.maven.lifecycle.internal.MojoExecutor.execute (MojoExecutor.java:212)
    at org.apache.maven.lifecycle.internal.MojoExecutor.execute (MojoExecutor.java:174)
    at org.apache.maven.lifecycle.internal.MojoExecutor.access$000 (MojoExecutor.java:75)
    at org.apache.maven.lifecycle.internal.MojoExecutor$1.run (MojoExecutor.java:162)
    at org.apache.maven.plugin.DefaultMojosExecutionStrategy.execute (DefaultMojosExecutionStrategy.java:39)
    at org.apache.maven.lifecycle.internal.MojoExecutor.execute (MojoExecutor.java:159)
    at org.apache.maven.lifecycle.internal.LifecycleModuleBuilder.buildProject (LifecycleModuleBuilder.java:105)
    at org.apache.maven.lifecycle.internal.LifecycleModuleBuilder.buildProject (LifecycleModuleBuilder.java:73)
    at org.apache.maven.lifecycle.internal.builder.singlethreaded.SingleThreadedBuilder.build (SingleThreadedBuilder.java:53)
    at org.apache.maven.lifecycle.internal.LifecycleStarter.execute (LifecycleStarter.java:118)
    at org.apache.maven.DefaultMaven.doExecute (DefaultMaven.java:261)
    at org.apache.maven.DefaultMaven.doExecute (DefaultMaven.java:173)
    at org.apache.maven.DefaultMaven.execute (DefaultMaven.java:101)
    at org.apache.maven.cli.MavenCli.execute (MavenCli.java:919)
    at org.apache.maven.cli.MavenCli.doMain (MavenCli.java:285)
    at org.apache.maven.cli.MavenCli.main (MavenCli.java:207)
    at jdk.internal.reflect.DirectMethodHandleAccessor.invoke (DirectMethodHandleAccessor.java:103)
    at java.lang.reflect.Method.invoke (Method.java:580)
    at org.codehaus.plexus.classworlds.launcher.Launcher.launchEnhanced (Launcher.java:255)
    at org.codehaus.plexus.classworlds.launcher.Launcher.launch (Launcher.java:201)
    at org.codehaus.plexus.classworlds.launcher.Launcher.mainWithExitCode (Launcher.java:361)
    at org.codehaus.plexus.classworlds.launcher.Launcher.main (Launcher.java:314)
```
Es porque al estar incluido JPA, busca una base de datos y al no encontrarla salta el error.

Para solucionar el problema vamos a usar H2 en memoria (la navaja suiza de pruebas). Para ello haremos los siguientes pasos:

1. Agregamos a `pom.xml` en las `<dependencies>` el siguiente código:

```xml
<dependency>
  <groupId>com.h2database</groupId>
  <artifactId>h2</artifactId>
  <scope>runtime</scope>
</dependency>
```
2. En `application.properties` agregamos el siguiente código:

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

3. Volvemos a iniciar la app y accedemos al siguiente link: **http://localhost:8080/h2-console** y si ves esta pantalla en el navegador significa que todo ya está funcionando.

![cap01](<img/Captura de pantalla 2026-01-17 185008.png>)

También si ves el siguiente mensaje:

```
Tomcat started on port 8080
```

![cap02](<img/Captura de pantalla 2026-01-17 185344.png>)

Entonces la aplicación está funcionando.

## Documentación de la App

El diagrama de nuestro proyecto será el siguiente:

### Estructura de Directorios

```swift
src/main/java/com/example/demo/
├── controller
│   └── UserController.java
├── model
│   └── User.java
├── service
│   └── UserService.java
└── DemoApplication.java
```

### Implementación de la inyección de dependencias (usando por ejemplo `@Autowired`)

Spring Boot usa DI (Dependency Injection) para que los componentes se comuniquen sin crear instancias manualmente.

* `@Service` → define la lógica de negocio

* `@RestController` → define la API REST

* `@Autowired` → inyecta un servicio en el controlador

#### Modelo `User.java`

```java
package com.example.demo.model;

/**
 * Clase que representa un usuario.
 * 
 * Para simplificar, almacenamos id, nombre y email.
 */
public class User {
    private Long id;
    private String name;
    private String email;

    public User() {}
    
    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
```

#### Servicio `UserService.java`

```java
package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que gestiona usuarios.
 * 
 * @Service indica a Spring que esta clase es un componente inyectable.
 */
@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private Long nextId = 1L;

    /**
     * Retorna todos los usuarios
     */
    public List<User> getAllUsers() {
        return users;
    }

    /**
     * Busca un usuario por id
     */
    public Optional<User> getUserById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    /**
     * Crea un nuevo usuario
     */
    public User createUser(String name, String email) {
        User user = new User(nextId++, name, email);
        users.add(user);
        return user;
    }

    /**
     * Actualiza un usuario existente
     */
    public Optional<User> updateUser(Long id, String name, String email) {
        return getUserById(id).map(u -> {
            u.setName(name);
            u.setEmail(email);
            return u;
        });
    }

    /**
     * Elimina un usuario por id
     */
    public boolean deleteUser(Long id) {
        return users.removeIf(u -> u.getId().equals(id));
    }
}
```

#### Controlador `UserController.java`

```java
package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de usuarios
 */
@RestController
@RequestMapping("/users")
public class UserController {

    /**
     * Inyección de dependencias con @Autowired
     * Spring se encarga de crear e inyectar UserService
     */
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // GET /users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /users
    @PostMapping
    public User createUser(@RequestParam String name, @RequestParam String email) {
        return userService.createUser(name, email);
    }

    // PUT /users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestParam String name,
                                           @RequestParam String email) {
        return userService.updateUser(id, name, email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
```

### Pruebas

La App expone los siguientes endpoints para la gestión de usuarios:

### 1. Obtener todos los usuarios
*   **URL:** `/users`
*   **Método:** `GET`
*   **Descripción:** Retorna un listado de todos los usuarios registrados.
*   **Respuesta Exitosa (200 OK):** JSON con el array de usuarios.
*   **Ejemplo de Respuesta:** ![cap04](<img/Captura de pantalla 2026-01-17 191211.png>)

### 2. Obtener un usuario por ID
*   **URL:** `/users/:id`
*   **Método:** `GET`
*   **Parámetros de URL:** `id` (Numérico)
*   **Descripción:** Busca y retorna un usuario específico por su ID.
*   **Respuesta Exitosa (200 OK):** JSON con el objeto del usuario.
*   **Respuesta de Error (404 Not Found):** Mensaje de texto "Usuario no encontrado".
*   **Ejemplo de Respuesta:** ![cap05](<img/Captura de pantalla 2026-01-17 191233.png>)

### 3. Crear un nuevo usuario
*   **URL:** `/users`
*   **Método:** `POST`
*   **Descripción:** Crea un nuevo usuario con un ID autogenerado.
*   **Cuerpo de la Solicitud (form-data):**
    * **name**: Nombre del Usuario
    * **email**: Email del Usuario
*   **Respuesta Exitosa (201 Created):** JSON con el nuevo usuario creado (incluyendo su ID).
*   **Ejemplo de Respuesta:** ![cap03](<img/Captura de pantalla 2026-01-17 191127.png>)

### 4. Actualizar un usuario
*   **URL:** `/users/:id`
*   **Método:** `PUT`
*   **Parámetros de URL:** `id` (Numérico)
*   **Descripción:** Actualiza el nombre de un usuario existente.
*   **Cuerpo de la Solicitud (form-data):**
    * **name**: Nombre del Usuario
    * **email**: Email del Usuario
*   **Respuesta Exitosa (200 OK):** JSON con el usuario actualizado.
*   **Respuesta de Error (404 Not Found):** Mensaje de texto "Usuario no encontrado".
*   **Ejemplo de Respuesta:** ![cap06](<img/Captura de pantalla 2026-01-17 191311.png>)
  
### 5. Eliminar un usuario
*   **URL:** `/users/:id`
*   **Método:** `DELETE`
*   **Parámetros de URL:** `id` (Numérico)
*   **Descripción:** Elimina un usuario por su ID.
*   **Respuesta Exitosa (204 No Content):** No hay contenido en la respuesta.
*   **Ejemplo de Respuesta:** ![cap07](<img/Captura de pantalla 2026-01-17 191334.png>)
