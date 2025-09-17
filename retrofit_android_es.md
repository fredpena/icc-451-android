# Introducción a Retrofit

**Retrofit** es un cliente HTTP moderno, robusto y _type-safe_ para Android, Java y Kotlin. Simplifica el consumo de APIs REST al convertir una API en una interfaz de Java/Kotlin. Es una de las librerías más populares en el ecosistema de Android por su simplicidad, rendimiento y excelente integración con otras herramientas.

## Características Principales

*   **Declarativo y Sencillo:** Define tus endpoints de API como métodos en una interfaz de Java/Kotlin.
*   **Type-Safe:** Evita errores en tiempo de ejecución gracias a la validación de tipos en tiempo de compilación.
*   **Integración con OkHttp:** Construido sobre OkHttp, te da control total sobre el comportamiento de la red.
*   **Soporte para Coroutines de Kotlin:** Escribe código asíncrono de forma más limpia y concisa.
*   **Extensible:** Personaliza la serialización/deserialización de datos con convertidores (JSON, XML, etc.) y adapta la ejecución de llamadas con adaptadores (RxJava, Coroutines).

---

# Integración con OkHttp

Retrofit está construido sobre **OkHttp**. Esto significa que Retrofit delega toda la lógica de red (creación de conexiones, timeouts, caching, etc.) a OkHttp. Puedes y debes configurar tu propio cliente de `OkHttpClient` y pasárselo a Retrofit para tener un control total sobre el comportamiento de la red.

```java
public interface GitHubService {
  @GET("users/{user}/repos")
  Call<List<Repo>> listRepos(@Path("user") String user);
}
```

La clase `Retrofit` genera una implementación de la interfaz `GitHubService`.

```java
Retrofit retrofit = new Retrofit.Builder()
    .baseUrl("https://api.github.com")
    .build();

GitHubService service = retrofit.create(GitHubService.class);
```

Cada `Call` puede realizar solicitudes HTTP **síncronas o asíncronas**.

```java
Call<List<Repo>> repos = service.listRepos("octocat");
```

Usa **anotaciones** para describir la solicitud HTTP:

*   `@Path`, `@Query` para reemplazo de parámetros en la URL.
*   `@Body` para enviar objetos como cuerpo de la solicitud.
*   Soporte para subida de archivos y solicitudes multipart.

---

# Declaraciones de API

Las **anotaciones** en los métodos de la interfaz y sus parámetros indican cómo se manejará una solicitud.

## Método de Solicitud

Cada método debe tener una anotación HTTP que indique el método y la URL relativa. Retrofit soporta: `@GET`, `@POST`, `@PUT`, `@PATCH`, `@DELETE`, `@OPTIONS`, y `@HEAD`.

```java
@GET("users/list")
```

También se pueden especificar parámetros estáticos en la URL:

```java
@GET("users/list?sort=desc")
```

---

## Manipulación de la URL

Actualiza dinámicamente la URL de una solicitud usando **bloques de reemplazo** y parámetros.

```java
@GET("group/{id}/users")
Call<List<User>> groupList(@Path("id") int groupId);
```

Con parámetros de consulta:

```java
@GET("group/{id}/users")
Call<List<User>> groupList(@Path("id") int groupId, @Query("sort") String sort);
```

O usando un `Map` para múltiples parámetros:

```java
@GET("group/{id}/users")
Call<List<User>> groupList(@Path("id") int groupId, @QueryMap Map<String, String> options);
```

---

## Cuerpo de la Solicitad

Envía un objeto como cuerpo de una solicitud HTTP con `@Body`.

```java
@POST("users/new")
Call<User> createUser(@Body User user);
```

Este objeto se convertirá utilizando el **convertidor** configurado en Retrofit (ej. Gson).

---

## Datos Codificados y Multipart

*   Con `@FormUrlEncoded`, Retrofit envía datos como formulario (`x-www-form-urlencoded`):

    ```java
    @FormUrlEncoded
    @POST("user/edit")
    Call<User> updateUser(@Field("first_name") String first, @Field("last_name") String last);
    ```

*   Con `@Multipart`, se pueden enviar archivos y datos en partes:

    ```java
    @Multipart
    @PUT("user/photo")
    Call<User> updateUser(@Part("photo") RequestBody photo, @Part("description") RequestBody description);
    ```

---

## Manipulación de Headers

Establece headers **estáticos** con `@Headers`:

```java
@Headers("Cache-Control: max-age=640000")
@GET("widget/list")
Call<List<Widget>> widgetList();
```

O múltiples headers:

```java
@Headers({
    "Accept: application/vnd.github.v3.full+json",
    "User-Agent: Retrofit-Sample-App"
})
@GET("users/{username}")
Call<User> getUser(@Path("username") String username);
```

También se pueden pasar headers **dinámicos**:

```java
@GET("user")
Call<User> getUser(@Header("Authorization") String authorization);
```

O mediante un `Map`:

```java
@GET("user")
Call<User> getUser(@HeaderMap Map<String, String> headers);
```

> **Consejo:** Para headers globales en todas las solicitudes, configura un **Interceptor de OkHttp**.

---

# Síncrono vs. Asíncrono

Las `Call` se pueden ejecutar de forma síncrona o asíncrona.

*   `call.execute()`: Bloqueante (síncrono).
*   `call.enqueue(callback)`: No bloqueante (asíncrono).

En Android, los **callbacks** se ejecutan en el **hilo principal**. En la JVM, se ejecutan en el mismo hilo que hizo la solicitud.

---

# Soporte para Coroutines de Kotlin

Retrofit tiene soporte de primera clase para coroutines de Kotlin, permitiendo escribir código asíncrono más limpio.

```kotlin
@GET("users")
suspend fun getUser(): Response<User>
```

Si la función `suspend` retorna directamente el objeto y ocurre un error (código no 2xx), se lanza una `HttpException`.

---

# Configuración

## Convertidores (Converters)

Por defecto, Retrofit solo maneja `RequestBody` y `ResponseBody`. Puedes agregar convertidores para JSON, XML, etc.

**Convertidores populares:**

*   Gson: `com.squareup.retrofit2:converter-gson`
*   Jackson: `com.squareup.retrofit2:converter-jackson`
*   Moshi: `com.squareup.retrofit2:converter-moshi`
*   Kotlin Serialization: `com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter`

Ejemplo con Gson:

```java
Retrofit retrofit = new Retrofit.Builder()
    .baseUrl("https://api.github.com/")
    .addConverterFactory(GsonConverterFactory.create())
    .build();
```

También puedes crear tus propios convertidores implementando `Converter.Factory`.

---

## Adaptadores de Llamada (Call Adapters)

Retrofit permite integrar diferentes mecanismos de ejecución como RxJava, Coroutines, etc.

**Adaptadores integrados:**

*   RxJava 2 & 3
*   Guava `ListenableFuture`
*   Java 8 `CompletableFuture`

El soporte para `suspend` de Kotlin está incluido por defecto.

---

# Dependencias

### Gradle

```groovy
implementation "com.squareup.retrofit2:retrofit:2.9.0" // Reemplaza con la última versión
```

### Maven

```xml
<dependency>
  <groupId>com.squareup.retrofit2</groupId>
  <artifactId>retrofit</artifactId>
  <version>2.9.0</version> <!-- Reemplaza con la última versión -->
</dependency>
```

Retrofit requiere **Java 8+** o **Android API 21+**.

---

# R8 / ProGuard

Si usas **R8**, las reglas de ProGuard ya están incluidas. Si usas **ProGuard** manualmente, debes agregar las reglas desde `retrofit2.pro`. También podrías necesitar reglas para **OkHttp** y **Okio**.

---

# Conclusión

Retrofit es una herramienta poderosa y flexible que simplifica enormemente el trabajo con APIs en Android. Su enfoque declarativo, su integración con OkHttp y su extensibilidad lo convierten en una opción ideal para cualquier proyecto que necesite consumir servicios web.
