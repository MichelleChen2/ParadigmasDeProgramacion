## TB025 - Paradigmas de Programación 
### Curso Essaya - 1er Cuatrimestre 2025

### TP1 - Robots

El objetivo de este trabajo práctico es implementar el videojuego Robots en lenguaje Java, este juego es una variente de un juego clásico conocido como Chase.

El Juego Robots consiste en un Tablero ajustable en tamaño donde el Jugador debe intentar esquivar a los Robots que lo persiguen y conseguir todos los diamantes del tablero que son spawneados de manera aleatoria en cada nivel. 

El Jugador pasa al siguiente nivel cuando consigue todos los diamantes o cuando se destruyen todos los Robots (los robots se destruyen cuando chocan entre ellos o cuando pisan una celda incendiada). Una celda se vuelve incendiada cuando chocan dos robots. 

![alt text](image.png)


## Aplicaciones de los Conceptos Teóricos

En este presente trabajo práctico aplicamos los conceptos Programación Orientada a Objetos
(POO) en el desarrollo del Modelo e Interfaces Gráficas y Programación Orientada a Eventos en
el desarrollo de la Vista. 

### Herencia y Polimorfismo
En este trabajo se utilizó el **Principio de Herencia** para representar a los distintos personajes
del juego. La Clase Abstracta `Actuante` define los atributos y métodos comunes que son compartidos
por todas las entidades actuantes, como la clase `Jugador` y la clase abstracta `Robot`. 

Las clases `Robot1x` y `Robot2x` extienden la clase `Robot` que proporciona el método de `movimientoEsquivandoRecolectables`.

Además, se emplea **Polimorfismo de Sobrecarga** en métodos `mover`, definiendo diferentes firmas de
`mover()` adaptadas a los movimientos de cada personaje. 

- El `Jugador` implementa un método `mover(int sentidoMov)` que permite desplazarse en función de la dirección elegida. 
- Los `Robots` implementan un método `mover(int xJugador, int yJugador, int filas, int columnas)` que ajusta su movimiento en función de la
posición actualizada del `Jugador`. 

## 👥 Integrantes

| Legajo | Nombre                   |
|--------|--------------------------|
| 105506 | Michelle Melisa Chen     |
| 108853 | Guillermina Ailen Valdez |
[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/UoY0NL5F)
