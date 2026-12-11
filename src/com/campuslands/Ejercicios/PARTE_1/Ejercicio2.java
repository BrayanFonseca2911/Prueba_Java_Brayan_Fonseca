package com.campuslands.Ejercicios.PARTE_1;

import java.util.Scanner;

public class Ejercicio2 {
    //Palíndromo
    //Implemente boolean esPalindromo(String texto), que devuelva true si el texto se lee igual de izquierda
    //a derecha y de derecha a izquierda, sin tener en cuenta mayúsculas ni espacios.
    // En este metodo, quita espacios, pasa a minusculas y compara letra por letra la oracion que el usuario puso desde ambos extremos
    public static boolean esPalindromo(String texto){
        if (texto == null){
            return false;
        }

        String Limpio = texto.toLowerCase().replace(" ", "");
        int inicio = 0;
        int fin = Limpio.length() - 1;

        while (inicio < fin){
            if (Limpio.charAt(inicio) != Limpio.charAt(fin)){
                return false;
            }
            inicio++;
            fin--;
        }
        return true;
    }
    // En el Main, lee una frase por la terminal y muestra si es palindromo o no
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingresa una frase o una palabra: ");
        String texto=scanner.nextLine();

        if  (esPalindromo(texto)){
            System.out.println("Esto es un palíndromo. ");
        }else{
            System.out.println("Esto NO es un palindromo. ");
        }
        scanner.close();
    }
}
