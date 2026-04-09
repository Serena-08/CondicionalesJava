package Actividades;

import java.util.Scanner;

public class Ejercicio2 {
  public static void main(String[] args) {

    /*
  Ejercicio 2: Operaciones con menú simple
  Declarar dos variables numéricas (pueden ser int o double).
  Pedir al usuario que ingrese un número del 1 al 4 para elegir la operación:Suma, Resta,  Multiplicación,  División
  Mostrar el resultado según la opción elegida.
   */

    double nro1 = 30;
    double nro2 = 25;

    int eleccion;

    System.out.println("Ingrese el número de la operacion que desea completar");
    System.out.println("Suma: 1  -  Resta: 2  -  Multiplicación: 3  -  División: 4");

    Scanner scanner = new Scanner(System.in);
    eleccion = scanner.nextInt();

    switch (eleccion) {
      case 1:
        System.out.println("El resultado de la suma es: " + (nro1 + nro2));
        break;

      case 2:
        System.out.println("El resultado de la resta es: " + (nro1 - nro2));
        break;

      case 3:
        System.out.println("El resultado de la Multiplicación es: " + (nro1 * nro2));
        break;

      case 4:
        System.out.println("El resultado de la División es: " + (nro1 / nro2));
        break;

      default:
        System.out.println("No es posible completar la operación2");
    }
  }

}
