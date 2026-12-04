# Buscaminas en Consola

Juego de Buscaminas de 10x10 casillas y 10 minas, hecho en Java para el examen final de Programación Orientada a Objetos (Universidad Politécnica Salesiana).

- Autor: Alejandro Granda
- Repositorio: https://github.com/nexus-a11/Buscaminas.git
  
## Requisitos

- JDK 17 o superior (se desarrolló con Java 25)
- Eclipse IDE (recomendado)
- JUnit 5 (solo para ejecutar las pruebas)

## Instalación y ejecución

1. Clona el repositorio:
   ```
   git clone https://github.com/[USUARIO]/[REPOSITORIO].git
   ```
2. En Eclipse: **File → Import → Existing Projects into Workspace** y selecciona la carpeta `Buscaminas_10x10`.
3. Abre `src/app/Main.java`, clic derecho → **Run As → Java Application**.

## Cómo se juega

El tablero tiene filas A a J y columnas 1 a 10. El objetivo es descubrir todas las casillas sin mina. Si descubres una mina, pierdes.

| Comando | Acción |
|---|---|
| `A5` | Descubrir la casilla A5 |
| `F A5` | Marcar o desmarcar la casilla A5 como posible mina |
| `G` | Guardar la partida |
| `S` | Salir del juego |

| Símbolo | Significado |
|---|---|
| `#` | Casilla cubierta |
| `V` | Casilla vacía descubierta (0 minas alrededor) |
| `1` a `8` | Número de minas en las casillas vecinas |
| `F` | Casilla marcada |
| `X` | Mina (se muestra al perder) |

Si descubres una casilla vacía, el juego abre automáticamente las vecinas vacías hasta llegar a casillas con número. Al iniciar, si existe una partida guardada (`partida.dat`), el juego pregunta si quieres continuarla.

## Ejemplo de ejecución

```
Hay una partida guardada. ¿Continuar? (s/n): s
Partida cargada.
Comandos:
  A5     -> descubrir la casilla A5
  F A5   -> marcar/desmarcar la casilla A5
  G      -> guardar partida
  S      -> salir
    1  2  3  4  5  6  7  8  9  10
A   #  #  #  #  #  #  #  #  #  #
B   #  #  #  #  #  #  #  #  #  #
C   #  #  #  #  #  #  1  #  #  #  
D   #  #  #  #  #  #  #  #  #  #  
E   #  #  #  2  1  2  #  2  1  1  
F   #  #  #  2  V  1  F  1  V  V  
G   #  #  #  1  V  1  1  1  V  V  
H   #  #  #  1  V  V  V  V  V  V  
I   #  #  #  1  1  1  V  V  V  V  
J   #  #  #  #  #  1  V  V  V  V
```

## Estructura del proyecto

```
src/
├── app/           Main
├── modelo/        Casilla, CasillaMina, CasillaSegura, Tablero, Jugador, EstadoJuego
├── vista/         VistaConsola
├── controlador/   JuegoControlador, ConversorCoordenada
├── excepciones/   CasillaYaDescubiertaException, CoordenadaInvalidaException
└── persistencia/  Persistible, GestorArchivo
test/
├── modelo/        TableroTest
└── controlador/   ConversorCoordenadaTest
```

## Características

- Programación orientada a objetos: encapsulamiento, herencia, polimorfismo e interfaces
- Patrón MVC
- Excepciones personalizadas
- Guardado y carga de partidas con serialización
- Pruebas unitarias con JUnit 5 (12 pruebas)
- Técnica de código limpio: KISS

## Pruebas

Clic derecho sobre la carpeta `test` → **Run As → JUnit Test**.

## Diagrama de clases

![Diagrama de clases UML](DIAGRAMA.png)
