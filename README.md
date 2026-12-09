# SAY Farm! — Simulador de granja

Materia: Programación Orientada a Objetos | Periodo: [2026-1] | Estado: Completado

Juego de escritorio desarrollado en Java que permite administrar una granja, cultivar alimentos, cuidar animales y guardar el progreso de cada jugador.

## Equipo de trabajo

- [Alejandra Iturralde](https://github.com/AlejandraIturralde)
- [Nathaly Ycaza](https://github.com/NathalyYcaza)
- [Juan Araujo](https://github.com/Juan04A)

## Capturas / Demo

Pendiente: incorporar capturas de la pantalla de inicio y de la granja en `docs/screenshots/`.

La aplicación se ejecuta localmente como programa de escritorio.

## Funcionalidad

- Creación y recuperación de partidas mediante el nombre del jugador.
- Gestión de parcelas para cultivos y animales.
- Siembra, riego y crecimiento de papa, zanahoria, trigo y maíz.
- Alimentación de animales y recolección de sus productos.
- Gestión de vacas, gallinas, ovejas y abejas.
- Avance del tiempo y actualización del estado de la granja.
- Guardado y carga de partidas en un archivo local.
- Manejo de errores de lectura y escritura mediante una excepción personalizada.

## Tecnologías

Java · Swing · AWT · Serialización de objetos · Git · GitHub

Entorno de desarrollo: IntelliJ IDEA.

## Conceptos de Programación Orientada a Objetos

- **Abstracción:** las clases abstractas `Animal` y `Cultivo` representan características y comportamientos comunes.
- **Herencia:** los tipos de animales y cultivos extienden sus respectivas clases base.
- **Interfaces y polimorfismo:** la interfaz `Producible` define el comportamiento de producción que implementan distintos animales.
- **Encapsulamiento:** el estado de los objetos se consulta y modifica mediante sus métodos.
- **Composición:** la granja organiza parcelas que contienen cultivos y animales.
- **Excepciones:** `ArchivoJuegoException` permite comunicar problemas al guardar o cargar partidas.
- **Persistencia:** la serialización permite conservar el estado de las partidas entre ejecuciones.

## Ejecución

### Requisitos

- JDK instalado y configurado.
- IntelliJ IDEA u otro entorno compatible con Java.
- Carpeta `src/imagenes/` incluida entre los recursos de ejecución.

### Pasos

1. Clonar el repositorio:

       git clone https://github.com/AlejandraIturralde/Proyecto_POO.git
       cd Proyecto_POO

2. Abrir la carpeta en IntelliJ IDEA.
3. Seleccionar un JDK en la configuración del proyecto.
4. Marcar `src` como carpeta de código fuente: clic derecho sobre `src` → Mark Directory as → Sources Root.
5. Conservar la carpeta `imagenes` dentro de `src` para que se carguen los recursos gráficos.
6. Ejecutar el método `main` de `src/Main.java`.
7. Ingresar un nombre de jugador para crear una partida o recuperar una existente.

La aplicación guarda las partidas en `partidas.dat`, dentro del directorio de trabajo. No necesita una base de datos externa.

## Estructura del proyecto

- `src/Main.java`: inicio de la aplicación e identificación del jugador.
- `src/GranjaGUI.java`: interfaz gráfica.
- `src/Granja.java`: organización de la granja.
- `src/Granjero.java`: representación del granjero.
- `src/Parcela.java`: gestión de parcelas.
- `src/Animal.java`: clase base y tipos de animales.
- `src/Cultivo.java`: clase base y tipos de cultivos.
- `src/Producible.java`: interfaz de producción.
- `src/Producto.java`: representación de productos.
- `src/AvanceTiempo.java`: gestión del tiempo del juego.
- `src/PartidaJugador.java`: información de una partida.
- `src/GestorPersistencia.java`: guardado y carga de partidas.
- `src/ArchivoJuegoException.java`: excepción personalizada.
- `src/imagenes/`: recursos gráficos.

## Métricas de Progreso

| Indicador | Valor |
|---|---|
| Commits totales | 6 |
| Issues cerrados / PRs fusionados | 0/0 |
| Cobertura de pruebas | No medida |
| Última actualización | [2026-12-09] |

## Reflexión y Aprendizajes

- **Habilidades desarrolladas:** Aprendí a representar los elementos de una granja mediante clases y objetos, relacionando sus atributos y comportamientos con las acciones del juego.

- **Qué funcionó bien:** La herencia permitió compartir comportamientos entre animales y cultivos. La interfaz `Producible` permitió definir una operación común para animales que generan diferentes productos.

- **Qué se podría mejorar:** Separaría más la lógica del juego de la interfaz gráfica e incorporaría pruebas para verificar el crecimiento de los cultivos, la producción de los animales y la persistencia.

- **Conceptos clave aplicados:** Abstracción, encapsulamiento, herencia, polimorfismo, interfaces, composición, colecciones, excepciones y serialización de objetos.
