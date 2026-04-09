package Actividades;

public class Ejercicio1 {
  public static void main(String[] args) {

    /*
    Ejercicio 1: Comparación de números (versión extendida)
    Declarar e inicializar 4 variables enteras.
    Determinar: Cuál es el número mayor y Cuál es el número menor
    Mostrar ambos resultados por consola. ndicar también si hay números iguales.
     */

    int nro1 = 10;
    int nro2 = 15;
    int nro3 = 5;
    int nro4 = 25;

    if (nro1 > nro2){
      System.out.println("Nro1: " + nro1 + " es mayor que Nro2: " + nro2);
    } else if (nro1 < nro2) {
      System.out.println("Nro1: " + nro1 + " es menor que Nro2: " + nro2);
    }

    if (nro1 > nro3){
      System.out.println("Nro1: " + nro1 + " es mayor que Nro3: " + nro3);
    }else if (nro1 < nro3){
      System.out.println("Nro1: " + nro1 + " es menor que Nro3: " + nro3);
    }

    if (nro1 > nro4){
      System.out.println("Nro1: " + nro1 + " es mayor que Nro4: " + nro4);
    } else if (nro1 < nro4) {
      System.out.println("Nro1: " + nro1 + " es menor que Nro4: " + nro4);

    }

  }
}