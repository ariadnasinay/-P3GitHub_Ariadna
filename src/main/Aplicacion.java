package main;

import java.util.Scanner;

/**
 * Clase principal que ejecuta el juego Adivina el Número.
 * <p>
 * El programa genera un número aleatorio entre 1 y 100 y le pide
 * al usuario que lo adivine mediante intentos sucesivos.
 * Proporciona pistas indicando si el número secreto es mayor o menor.
 * </p>
 * 
 * @author Ariadna
 * @version 1.0
 */
public class Aplicacion {

    /**
     * Método principal que inicia la ejecución del programa.
     * Controla la lógica del juego y la interacción con el usuario.
     * 
     * @param args Argumentos de la línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {

        // Genera un número aleatorio entre 1 y 100
        int secreto = (int) (Math.random() * 100) + 1;

        NuevaFuncionalidad.jugarConDificultad();
        
        // Scanner para leer los datos introducidos por el usuario
        Scanner teclado = new Scanner(System.in);

        int intento = 0;

        System.out.println("He pensado un número del 1 al 100. ¡Intenta adivinarlo!");

        /**
         * Bucle que se repite hasta que el usuario acierta el número secreto.
         * En cada iteración se solicita un número y se dan pistas.
         */
        while (intento != secreto) {
            System.out.print("Introduce tu número: ");
            intento = teclado.nextInt();

            if (intento < secreto) {
                System.out.println("Nop... es más ALTO.");
            } else if (intento > secreto) {
                System.out.println("Frío, frío... es más BAJO.");
            }
        }

        System.out.println("¡BOOM! Lo lograste, el número era " + secreto);

        // Cierre del recurso Scanner
        teclado.close();
    }
}