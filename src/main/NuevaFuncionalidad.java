package main;

import java.util.Scanner;

/**
 * Clase que añade nuevas funcionalidades al juego Adivina el Número.
 * Permite seleccionar dificultad y contar el número de intentos.
 * 
 * @author Ariadna
 * @version 1.0
 */
public class NuevaFuncionalidad {

    /**
     * Ejecuta el juego con dificultad seleccionable y límite de intentos.
     */
    public static void jugarConDificultad() {

        Scanner teclado = new Scanner(System.in);

        int maxIntentos = seleccionarDificultad(teclado);
        int secreto = (int) (Math.random() * 100) + 1;

        int intento = 0;
        int contador = 0;

        System.out.println("He pensado un número del 1 al 100.");

        while (intento != secreto && contador < maxIntentos) {
            System.out.print("Intento " + (contador + 1) + ": ");
            intento = teclado.nextInt();
            contador++;

            if (intento < secreto) {
                System.out.println("Es más ALTO.");
            } else if (intento > secreto) {
                System.out.println("Es más BAJO.");
            }
        }

        if (intento == secreto) {
            System.out.println("¡Ganaste en " + contador + " intentos!");
        } else {
            System.out.println("Sin intentos 😢. El número era: " + secreto);
        }
    }

    /**
     * Permite al usuario elegir la dificultad del juego.
     * 
     * @param teclado Scanner para leer la opción del usuario
     * @return número máximo de intentos según la dificultad
     */
    private static int seleccionarDificultad(Scanner teclado) {
        System.out.println("Selecciona dificultad:");
        System.out.println("1. Fácil (15 intentos)");
        System.out.println("2. Media (10 intentos)");
        System.out.println("3. Difícil (5 intentos)");
        System.out.print("Opción: ");

        int opcion = teclado.nextInt();

        switch (opcion) {
            case 1:
                return 15;
            case 2:
                return 10;
            case 3:
                return 5;
            default:
                System.out.println("Opción inválida. Se asigna dificultad MEDIA.");
                return 10;
        }
    }
}