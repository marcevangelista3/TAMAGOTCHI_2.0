# Tamagotchi

Mascota virtual hecha en Java para la Actividad 1 de MP03 Programación (1º DAM).

**Autor:** Marc Evangelista Saludo

## Cómo ejecutarlo

1. Abre el proyecto en IntelliJ IDEA.
2. Abre `src/Main.java`.
3. Pulsa el botón ▶ verde (o `Ctrl + Shift + R` en Mac) y juega desde la consola.

También se puede ejecutar desde la terminal:

```bash
cd src
javac Main.java
java Main
```

## Instrucciones de uso

### Al empezar
1. Escribe el nombre de tu mascota (una sola palabra).
2. Elige su aspecto en el menú: gato 🐈‍⬛, conejo 🐇, oso 🧸 o pollito 🐥.
3. Decide si empiezas a jugar o si quieres cambiar el nombre o el aspecto.

En los menús se escribe el número de la opción y se pulsa Intro.

### Atributos
La energía, el hambre y la felicidad van de 0 a 10 y empiezan en 5. También tienes monedas (empiezas con 5) y comida (empiezas con 1).

### Menú principal
| Opción | Qué hace |
|---|---|
| 1. Dar de comer | Si tienes comida: +3 hambre y -1 energía. Si no: "No tienes comida. Compra en la tienda." |
| 2. Dormir | +4 energía y -1 felicidad. |
| 3. Jugar | Eliges entre **Dados** o **Piedra, papel o tijera**. Si ganas: +2 felicidad, +3 monedas y -2 energía. Si pierdes: -1 felicidad. Si empatas no pasa nada. |
| 4. Tienda | Muestra tus monedas y los productos: comida (2 monedas) y caramelo (3 monedas, +2 felicidad). Puedes comprar o salir. |
| 5. Ver estado | Muestra la mascota, sus estadísticas y un mensaje sobre cómo está. |
| 6. Salir | Termina el programa. |

Dormir y jugar también gastan 1 punto de hambre.

### Muerte y reinicio
Si la energía, el hambre o la felicidad llegan a 0, la mascota muere. Después el juego pregunta si quieres crear una nueva mascota. Si dices que sí, vuelve a empezar desde el nombre y el aspecto.

## Criterios de evaluación (RA3)

**RA3:** Escribe y depura código, analizando y utilizando las estructuras de control del lenguaje.

| Criterio | Dónde se cumple |
|---|---|
| **3.b** Se han utilizado estructuras de repetición. | `while` para repetir partidas, para el menú principal, para la tienda y para el menú de confirmación inicial. |
| **3.c** Se han reconocido las posibilidades de las sentencias de salto. | `break` en los `switch` y `continue` cuando se elige una opción que no existe en el menú principal. |
| **3.e** Se han creado programas ejecutables utilizando diferentes estructuras de control. | Programa completo y ejecutable que combina `if / else if / else`, `switch` y `while`, todo dentro del método `main`. |
