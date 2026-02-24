package main;

import java.util.Scanner;

public class nuevoArchivoJava_Nani {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("--- GESTOR DE PRESUPUESTOS DE SOFTWARE ---");

		System.out.print("Introduce el coste por hora del desarrollador: ");
		double costeHora = sc.nextDouble();

		System.out.print("Introduce el número de horas estimadas: ");
		int horas = sc.nextInt();

		double total = calcularPresupuesto(costeHora, horas);

		System.out.println("\nResumen del proyecto:");
		System.out.println("- Tarifa: " + costeHora + "€/h");
		System.out.println("- Tiempo: " + horas + " horas");
		System.out.println("---------------------------------------");
		System.out.println("COSTE TOTAL ESTIMADO: " + total + "€");

		sc.close();
	}

	/**
	 * Calcula el presupuesto total aplicando un margen de beneficio del 20%.
	 */
	public static double calcularPresupuesto(double precio, int tiempo) {
		double base = precio * tiempo;
		return base * 1.20; 
	}
}
