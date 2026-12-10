package com.campuslands.Ejercicios.PARTE_1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Ejercicio3 {
    //Contador de palabras
    //Dado un texto, devuelva un Map<String, Integer> con la cantidad de veces que aparece cada palabra, sin
    //distinguir mayúsculas de minúsculas.

    public static Map<String, Integer> ContadorPalabras(String texto){
        Map<String, Integer> Conteo = new LinkedHashMap<>();
        if (texto == null || texto.isBlank()){
            return Conteo;
        }

        String[] palabras = texto.toLowerCase().trim().split("\\s+");
        for (String palabra : palabras){
            Conteo.merge(palabra, 1, Integer::sum);
        }
        return Conteo;
    }
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);

        System.out.println("Ingrersa una frase: ");
        String frase = scanner.nextLine();

        Map<String, Integer> resultado = ContadorPalabras(frase);

        System.out.println("\n Conteo de palabras: ");
        resultado.forEach((palabra, cantidad) -> System.out.println(palabra + ": " + cantidad));
    }
}
