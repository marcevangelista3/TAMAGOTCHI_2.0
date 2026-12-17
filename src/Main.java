import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        boolean seguirJugando = true; 

        while (seguirJugando) {
            System.out.println("          TAMAGOTCHI  😛        ");
            System.out.print("Nombre de tu mascota: ");
            String nombre = sc.next();
            System.out.println();
            String aspecto = "";
            int opcionInicio = 3;

            while (opcionInicio != 1) {
                if (opcionInicio == 2) {
                    System.out.print("Nuevo nombre: ");
                    nombre = sc.next();
                    System.out.println();
                } else if (opcionInicio == 3) {
                    System.out.println("Elige el aspecto:  1. Gato 🐈‍⬛   2. Conejo 🐇   3. Oso 🧸   4. Pollito 🐥");
                    System.out.print("Aspecto: ");
                    int numAspecto = sc.nextInt();
                    System.out.println();
                    switch (numAspecto) {
                        case 2: aspecto = "🐇"; break;
                        case 3: aspecto = "🧸"; break;
                        case 4: aspecto = "🐥"; break;
                        default: aspecto = "🐈‍⬛";
                    }
                }
                System.out.println("Tu mascota es " + nombre + " " + aspecto);
                System.out.println("1. Empezar   2. Cambiar el nombre   3. Cambiar el aspecto");
                System.out.print("¿Quieres seguir o cambiar algo? ");
                opcionInicio = sc.nextInt();
                System.out.println();
            }

            int energia = 5;
            int hambre = 5;
            int felicidad = 5;
            int dinero = 5;
            int comida = 1;
            boolean salir = false;
            System.out.println("¡Ha nacido " + nombre + "!");

            while (!salir && energia > 0 && hambre > 0 && felicidad > 0) {
                System.out.println();
                System.out.println("----------------------------------------");
                System.out.println(aspecto + " " + nombre + " | Energía: " + energia + " | Hambre: " + hambre + " | Felicidad: " + felicidad + " | Monedas: " + dinero + " | Comida: " + comida);
                System.out.println("1. Dar de comer   2. Dormir   3. Jugar   4. Tienda   5. Ver estado   6. Salir");
                System.out.print("Elige una opción: ");
                int opcion = sc.nextInt();
                System.out.println();

                if (opcion < 1 || opcion > 6) {
                    System.out.println("Opción no válida.");
                    continue;
                }

                switch (opcion) {
                    case 1:
                        if (comida > 0) {
                            comida = comida - 1;
                            hambre = hambre + 3;
                            energia = energia - 1;
                            System.out.println(nombre + " ha comido. ¡Ñam!");
                        } else {
                            System.out.println("No tienes comida. Compra en la tienda.");
                        }
                        break;

                    case 2:
                        energia = energia + 4;
                        felicidad = felicidad - 1;
                        hambre = hambre - 1;
                        System.out.println(nombre + " ha dormido. Zzz...");
                        break;

                    case 3:
                        System.out.print("1. Dados   2. Piedra, papel o tijera. ¿A qué quieres jugar? ");
                        int juego = sc.nextInt();
                        System.out.println();
                        int resultado;

                        if (juego == 1) {
                            int tuDado = random.nextInt(6) + 1;
                            int dadoMascota = random.nextInt(6) + 1;
                            System.out.println("Tu dado: " + tuDado + " | Dado de " + nombre + ": " + dadoMascota);
                            if (tuDado > dadoMascota) {
                                resultado = 1;
                            } else if (tuDado < dadoMascota) {
                                resultado = 2;
                            } else {
                                resultado = 0;
                            }
                        } else {
                            System.out.print("1. Piedra  2. Papel  3. Tijera. Tu jugada: ");
                            int tu = sc.nextInt();
                            System.out.println();
                            int mascota = random.nextInt(3) + 1;
                            System.out.println(nombre + " ha sacado " + mascota + " (1 = Piedra, 2 = Papel, 3 = Tijera)");
                            if (tu == mascota) {
                                resultado = 0;
                            } else if ((tu == 1 && mascota == 3) || (tu == 2 && mascota == 1) || (tu == 3 && mascota == 2)) {
                                resultado = 1;
                            } else {
                                resultado = 2;
                            }
                        }

                        if (resultado == 1) {
                            felicidad = felicidad + 2;
                            dinero = dinero + 3;
                            energia = energia - 2;
                            System.out.println("¡Has ganado! +2 felicidad, +3 monedas, -2 energía");
                        } else if (resultado == 2) {
                            felicidad = felicidad - 1;
                            System.out.println("Has perdido. -1 felicidad");
                        } else {
                            System.out.println("Empate.");
                        }
                        hambre = hambre - 1;
                        break;

                    case 4:
                        boolean enTienda = true;
                        while (enTienda) {
                            System.out.println();
                            System.out.println("TIENDA - Monedas: " + dinero);
                            System.out.println("1. Comida (2 monedas)   2. Caramelo (3 monedas, +2 felicidad)   3. Salir");
                            System.out.print("¿Qué quieres comprar? ");
                            int compra = sc.nextInt();
                            System.out.println();
                            if (compra == 3) {
                                enTienda = false;
                            } else if (compra == 1 && dinero >= 2) {
                                dinero = dinero - 2;
                                comida = comida + 1;
                                System.out.println("Has comprado comida.");
                            } else if (compra == 2 && dinero >= 3) {
                                dinero = dinero - 3;
                                felicidad = felicidad + 2;
                                System.out.println(nombre + " se ha comido el caramelo.");
                            } else {
                                System.out.println("No puedes comprar eso.");
                            }
                        }
                        break;

                    case 5:
                        System.out.println("ESTADO: " + aspecto + " " + nombre);
                        System.out.println("| Energía: " + energia + " | Hambre: " + hambre + " | Felicidad: " + felicidad + " |");
                        System.out.println("Monedas: " + dinero + " | Comida: " + comida);
                        if (energia <= 2 || hambre <= 2 || felicidad <= 2) {
                            System.out.println(nombre + " no está nada bien, cuídalo.");
                        } else if (energia >= 7 && hambre >= 7 && felicidad >= 7) {
                            System.out.println(nombre + " está genial.");
                        } else {
                            System.out.println(nombre + " está bien.");
                        }
                        break;

                    case 6:
                        salir = true;
                        break;
                }

                if (energia > 10) { energia = 10; }
                if (energia < 0) { energia = 0; }
                if (hambre > 10) { hambre = 10; }
                if (hambre < 0) { hambre = 0; }
                if (felicidad > 10) { felicidad = 10; }
                if (felicidad < 0) { felicidad = 0; }
            }

            if (salir) {
                seguirJugando = false;
            } else {
                System.out.println(aspecto + " GAME OVER. " + nombre + " ha muerto.");
                System.out.print("¿Quieres crear una nueva mascota? (1 = Sí / 2 = No): ");
                int respuesta = sc.nextInt();
                System.out.println();
                if (respuesta != 1) {
                    seguirJugando = false;
                }
            }
        }
        System.out.println("¡Gracias por jugar!");
    }
}
