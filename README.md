# zTotems API

API Java pública para que otros plugins consulten y administren los totems de `zTotems`, y reciban sus eventos de equipamiento y activación. Este módulo contiene contratos, eventos y clases de datos; no reemplaza el plugin `zTotems`, que debe estar instalado en el servidor.

## Requisitos

- Java 8 para el bytecode de los plugins que usan la API.
- JDK 17 o superior para ejecutar Gradle 9.3.0.
- Spigot/Bukkit 1.8.8 en el servidor.
- `zTotems` habilitado como dependencia del plugin consumidor.

## Uso desde otro plugin

Descarga el archivo `zTotems-API-<version>.jar` desde **Releases** y añádelo al classpath de compilación de tu proyecto; no lo incluyas dentro del JAR de tu plugin. En Gradle:

```kotlin
dependencies {
    compileOnly(files("libs/zTotems-API-<version>.jar"))
}
```

Declara `zTotems` como dependencia en el `plugin.yml` de tu plugin:

```yaml
depend: [zTotems]
```

Obtén el API comprobando que el plugin esté disponible:

```java
TotemAPI api = TotemAPI.get();
if (api == null) {
    getLogger().warning("zTotems no está habilitado");
    return;
}

TotemManager manager = api.getTotemManager();
Totem equipped = api.getEquippedTotem(player);
```

La API también expone `TotemUseEvent`, `TotemEquipEvent`, `TotemUnequipEvent`, `TotemChangeEvent` y `TotemTriggerEvent` para integraciones basadas en eventos Bukkit.

## Compilar

Este repositorio es Gradle independiente e incluye su wrapper:

```bash
./gradlew clean build
```

El JAR de API y su JAR de fuentes se generan en `build/libs/`. Para compilar con una versión concreta del plugin:

```bash
./gradlew clean build -PpluginVersion=1.0.0
```

## Releases y versión

Las releases de la API deben usar el mismo tag de versión que `zTotems`: por ejemplo, al publicar el plugin como `v1.0.0`, crea también el tag `v1.0.0` en este repositorio. El workflow compila el módulo con la versión obtenida del tag y adjunta los JAR generados a la GitHub Release.

## Capturas

Las imágenes ilustran el plugin que ofrece esta API: totem equipado, interfaz de selección, cooldown global y datos de una habilidad activa.

![Totem equipado y jugador en el mundo](imgs/Captura%20de%20pantalla_20261223_001517.png)

![Interfaz de selección de totems](imgs/Captura%20de%20pantalla_20261223_001529.png)

![Aviso de cooldown global](imgs/Captura%20de%20pantalla_20261223_001546.png)

![Información de un totem con habilidad activa](imgs/Captura%20de%20pantalla_20261223_001608.png)