package com.campuslands.Ejercicios.PARTE_1;

import java.util.Locale;

public class Ejercicio1 {
    // 1. Estadísticas de un arreglo
    //Reciba un arreglo de enteros y muestre el mayor, el menor, el promedio (con dos decimales) y cuántos
    //números son pares. En este ejercicio no use streams ni Arrays.sort.

    public static void EstadisticasArreglo(int[] numeros) {
        if (numeros == null || numeros.length == 0){
            System.out.println("No existe el arreglo. ");
            return;
        }

        int mayor = numeros[0];
        int menor = numeros[0];
        int suma = 0;
        int pares = 0;

        for (int actual : numeros) {
            if(actual > mayor){
                mayor = actual;
            }
            if(actual < menor){
                menor = actual;
            }
            suma += actual;
            if (actual % 2 == 0) {
                pares ++;
            }
        }
        double promedio = (double) suma / numeros.length;
        System.out.printf(Locale.US,"Mayor: %d | Menor: %d | Promedio: %.2f | Pares: %d%n", mayor, menor, promedio, pares );
    }
    public static void main(String[] args) {
            int[] ejemplo = {4, 9, 2, 5, 10};
            EstadisticasArreglo(ejemplo);
    }
}
