# Práctica 1: Ampliación de la App de Login

## Errores y complicaciones encontradas

Durante la realización de la práctica me fui encontrando con varios errores. Los dejo apuntados junto con la solución que apliqué en cada caso.

### 1. Error en la clase `Icons`

**Problema:** Al usar `Icons.Default.Person` y `Icons.Default.ArrowBack`, Android Studio marcaba error en la clase `Icons`.

**Causa:** Faltaba la dependencia de la librería de iconos (`material-icons-core`) en el proyecto.

**Solución:** Añadí la dependencia en `libs.versions.toml` y en `build.gradle`. Más adelante, al simplificar la práctica, dejé de usar iconos y ya no fue necesaria.

### 2. Error `Undefined version reference` en `libs.versions.toml`

**Problema:** Al sincronizar Gradle salía este error:

```
In version catalog libs, version reference 'androidxUiVersion' doesn't exist
```

**Causa:** Al añadir la librería usé `version.ref = "androidxUiVersion"`, que es el nombre de versión que aparece en los apuntes. En mi proyecto esa versión no existe, porque yo tengo declarado el `composeBom`.

**Solución:** Como el BOM de Compose ya gestiona las versiones, la librería se declara sin indicar versión:

```
androidx-material-icons-core = { group = "androidx.compose.material", name = "material-icons-core" }
```

### 3. Error `Could not find androidx.lifecycle:lifecycleviewmodel-compose:2.6.2`

**Problema:** Gradle no encontraba la dependencia de `lifecycle-viewmodel-compose`.

**Causa:** Al copiar la línea del PDF, el guion del nombre se perdió porque la línea está partida en dos. Quedó `lifecycleviewmodel-compose` en lugar de `lifecycle-viewmodel-compose`.

**Solución:** Corregí el nombre en `libs.versions.toml`, dejando todo en una sola línea y con los guiones:

```
lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycle" }
```

También revisé el resto de librerías copiadas del PDF por si tenían el mismo problema.


### 4. Validación de los campos

**Problema:** Al principio solo comprobaba que los campos no estuvieran vacíos, pero había que validar que cada dato estuviera bien escrito.

**Solución:** Seguí la teoría de validación de patrones:

- **Correo:** con `Patterns.EMAIL_ADDRESS`.
- **Nombre y apellidos:** con un `Regex` que solo admite letras y espacios.
- **Teléfono:** con un `Regex` que exige 9 dígitos.
- - `esTelefonoValido()`: `Regex` que exige 9 dígitos y admite un prefijo internacional opcional (`+34`, `+44`, `+351`...), para poder introducir teléfonos de otros países.

Los `Regex` los declaré como constantes fuera de la función para que no se compilen en cada pulsación, tal y como se recomienda en el tip de rendimiento. La validación es reactiva usando `remember(valor)`, `isError` y `supportingText`.

### 5. Error en el regex del teléfono de los apuntes

**Problema:** En la teoría, el ejemplo del teléfono de España tiene el comentario "9 dígitos", pero el regex es `^\\d{8}$`, que solo admite 8.

**Solución:** Usé `^\\d{9}$` para que acepte exactamente 9 dígitos.


### 6. El botón "Volver atrás" no funcionaba

**Problema:** Al pulsar el botón de volver atrás desde el perfil no pasaba nada.

**Causa:** Dentro de `PantallaPerfil` había creado un nuevo `rememberNavController()`. Ese controlador es distinto del que gestiona el `NavHost`, tiene el historial vacío y por eso `popBackStack()` no tenía a dónde volver.

**Solución:** Eliminé ese `rememberNavController()` y usé el mismo `navController` que se crea en `AppNavegacionLogin`, pasándolo por parámetro como se indica en el punto anterior.

### 7. El botón "Volver atrás" no comprobaba los campos

**Problema:** El botón volvía atrás aunque los campos estuvieran vacíos o mal escritos, y el enunciado dice que no se debe poder volver si falta un campo obligatorio.

**Solución:** Antes de llamar a `popBackStack()` compruebo que `todoValido` sea `true`. Si no lo es, marco los campos con error y muestro un `Toast`. Para el botón físico de atrás uso `BackHandler(enabled = !todoValido)`, de forma que solo se bloquea cuando hay algún dato incorrecto.

### 8. Prefijo internacional en el teléfono

**Problema:** El regex del teléfono solo aceptaba 9 dígitos, y la profesora indicó que también debía poder escribirse el prefijo +34 por si alguien extranjero introduce su teléfono.

**Solución:** Modifiqué el regex para que el prefijo sea opcional y admita cualquier prefijo internacional de 1 a 3 dígitos: `^(\\+\\d{1,3} ?)?\\d{9}$`. Así se aceptan `612345678`, `+34612345678` y `+44 612345678`, y se mantiene la exigencia de los 9 dígitos. También actualicé el mensaje de error del campo.

## Conclusión

Los errores más frecuentes tuvieron que ver con la configuración de las dependencias en `libs.versions.toml` (versiones que no existían, guiones perdidos al copiar del PDF) y con el uso del `NavController`: es importante que todas las pantallas usen el mismo que se crea junto al `NavHost`, y no crear uno nuevo dentro de cada pantalla.