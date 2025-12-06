# Buscaminas

Implementacion del clasico juego Buscaminas en Java usando programacion orientada a objetos y el patron MVC.

## Descripcion

Juego de Buscaminas en consola con tablero de 8x10 casillas y 10 minas distribuidas aleatoriamente. El objetivo es descubrir todas las casillas seguras sin detonar ninguna mina.

## Requisitos

- Java JDK 8 o superior
- JUnit 5 para ejecutar pruebas unitarias



## Compilacion y Ejecucion

### Compilar

```bash
cd src
javac Main.java modelo/*.java vista/*.java controlador/*.java excepciones/*.java persistencia/*.java
```

### Ejecutar

```bash
java Main
```

## Como Jugar

1. Selecciona "Nuevo Juego" en el menu principal
2. Ingresa tu nombre
3. Usa coordenadas como A5, B3, H10 para seleccionar casillas
4. Opciones disponibles:
   - Descubrir casilla
   - Marcar/Desmarcar casilla (F)
   - Guardar partida
   - Salir

### Simbolos del Tablero

- `.` = Casilla cubierta
- `V` = Casilla vacia descubierta
- `1-8` = Numero de minas adyacentes
- `X` = Mina
- `F` = Casilla marcada

## Funcionalidades

- Patron MVC (Modelo-Vista-Controlador)
- Manejo de excepciones personalizadas
- Persistencia de datos mediante serializacion
- Revelacion automatica de casillas vacias
- Sistema de marcado de casillas
- Guardar y cargar partidas

## Pruebas Unitarias

```bash
javac -cp .:junit-platform-console-standalone.jar test/*.java
java -jar junit-platform-console-standalone.jar --class-path . --scan-class-path
```

## Principios de Codigo Limpio

- DRY: Sin codigo duplicado
- KISS: Logica simple y directa
- Encapsulamiento de datos
- Separacion de responsabilidades (MVC)

## Autores

Danny López
