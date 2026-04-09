package Actividades;

import java.util.Scanner;

public class Ejercicio3 {
  public static void main(String[] args) {

    double nro1 = 30;
    double nro2 = 35;


    System.out.println("Ingrese el número de la operacion que desea completar");
    System.out.println("Suma: +  |  Resta: -  |  Multiplicación: *  |  División: / ");

    Scanner scanner = new Scanner(System.in);
    String eleccion = scanner.nextLine();

    switch (eleccion) {
      case "+" :
        System.out.println("El resultado de la suma es: " + (nro1 + nro2));
        break;

      case "-" :
        System.out.println("El resultado de la resta es: " + (nro1 - nro2));
        break;

      case "*" :
        System.out.println("El resultado de la Multiplicación es: " + (nro1 * nro2));
        break;

      case "/" :
        if (nro2 != 0){
          System.out.println("El resultado de la División es: " + (nro1 / nro2));
        }else
          System.out.println("No es posible dividir por 0");
        break;

      default:
        System.out.println("No es posible completar la operación2");
    }



  }
}
