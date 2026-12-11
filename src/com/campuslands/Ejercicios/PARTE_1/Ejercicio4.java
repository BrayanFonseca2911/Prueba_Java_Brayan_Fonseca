package com.campuslands.Ejercicios.PARTE_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Ejercicio4 {
    //Eliminar duplicados
    //Reciba un arreglo de enteros y devuelva uno nuevo sin elementos repetidos, conservando el orden en que
    //aparecen por primera vez.

    // En este metodo, guarda solo la primera vez que aparece cada numero y devuelve el nuevo arreglo SIN numeros duplicados
    public static int[] EliminarDuplicados(int[] numeros){
        if (numeros == null){
            return new int[0];
        }

        List<Integer> unicos = new ArrayList<>();
        for (int num : numeros) {
            if (!unicos.contains(num)){
                unicos.add(num);
            }
        }

        int[] resultado = new int[unicos.size()];
        for (int i = 0; i < unicos.size(); i++){
            resultado[i] = unicos.get(i);
        }
        return resultado;
    }
    // Lee los numeros captados por consola y muestra el arreglo antes y despues de limpiar repetidos
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantos numeros vas a Digitar? ");
        int cantidad = sc.nextInt();

        int[] UsuarioNumeros = new int[cantidad];

        for (int i = 0; i < cantidad; i++){
            System.out.println("Ingresa el numero " + (i + 1) + ": ");
            UsuarioNumeros[i] = sc.nextInt();
        }
        int[] NumerosSinDuplicar = EliminarDuplicados(UsuarioNumeros);

        System.out.println("Arreglo original: " + Arrays.toString(UsuarioNumeros));
        System.out.println("Sin Duplicar: " + Arrays.toString(NumerosSinDuplicar));

        sc.close();
    }
}
