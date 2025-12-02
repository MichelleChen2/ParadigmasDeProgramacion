## TP1-Robots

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

*Omitimos algunos métodos no tan importantes
![uml](img/DiagramaDeClaseUML.png)

## 🛠️ Justificación de decisiones de diseño

Durante la implementación de la clase `Juego`, fuimos conscientes de que se violaban algunos principios de diseño.  
Estas decisiones se tomaron con el objetivo de **simplificar el código**, **mejorar la modularidad de reglas** y facilitar la **depuración**.

---

### 🔁 Violación al principio **DRY** (Don't Repeat Yourself)

- Utilización de métodos similares como `hayRobot()`, `hayRecolectablesPegados()`, `movimientosEsquivandoRecolectables()` comparten lógica.
- Priorizamos:
    - Claridad y legibilidad del código.
    - Repetir lógica para contemplar diferencias entre actuantes.
---

### 🧩 Violación al principio **SRP** (Single Responsibility Principle)

- La clase `Juego` tiene muchas responsabilidades ya que controla niveles, inicializa actuantes, gestiona movimiento y colisiones, y define el fin del juego.
- Priorizamos:
    - Mantener el flujo del juego en un lugar.
    - Facilitar la depuración.
- 💡 _Sabemos que lo correcto sería separar en clases como `ControladorDeNivel`, `GestionadorDeActuantes`, `ControlDeColisiones`, etc._
---

### 🔗 Violación al principio **DIP** (Dependency Inversion Principle)

- Existen dependencias directas entre algunas clases como: `Robot1x`, `Robot2x`, `Jugador` y `Tablero`.
- Priorizamos la funcionalidad rápida.
---

### 🔄 Violación al principio **SOLID OCP** (Open/Closed Principle)

- La inicialización de actuantes no es extensible sin modificar la clase `Juego`.
- **Ejemplo:** Para agregar otro actuante, se deben modificar métodos ya existentes.
---

### 🕵️ Violación al principio **POLK** (Law of Demeter)

- Acceso a atributos internos:  
  `jugador.getX()`, `tablero.getFila()`, etc.
- Priorizamos el acceso directo por simplicidad y velocidad en el desarrollo.
---

### 🔓 Violación al **Encapsulamiento**

- Se exponen atributos del modelo para facilitar la comunicación con la vista.
- Aceptamos una menor encapsulación en favor de una mejor integración con la GUI.
---
