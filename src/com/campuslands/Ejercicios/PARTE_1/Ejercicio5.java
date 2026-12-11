package com.campuslands.Ejercicios.PARTE_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio5 {
    //Validar contraseña
    //Implemente un metodo que indique si una contraseña es válida: mínimo 8 caracteres, al menos una letra
    //mayúscula, una minúscula y un número. Si no es válida, muestre qué regla no cumple.
    // Revisa que la contrasena cumpla el largo, mayuscula, minuscula y numero, o lista que le falta
    public static String ValidarContrasena(String contrasena) {
        if (contrasena == null || contrasena.isEmpty()){
            return "No valida: la contrasena esta vacia";
        }

        List<String> errores = new ArrayList<>();

        if (contrasena.length() < 8){
            errores.add("La contrasena debe tener como minimo 8 caracteres");
        }

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;

        for (char c : contrasena.toCharArray()){
            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            }else if (Character.isDigit(c)){
                tieneNumero = true;
            }
        }

        if (!tieneMayuscula) {
            errores.add ("Falta una letra mayuscula");
        }
        if (!tieneMinuscula) {
            errores.add ("Falta una letra minuscula");
        }
        if (!tieneNumero) {
            errores.add ("Falta un numero");
        }

        if (errores.isEmpty()){
            return "Valida";
        }
        return "No valida: " +String.join(", ", errores);
    }

    // Pide la contrasena por consola y muestra si es valida o los errores que tiene
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingresa una contraseña: (Debe tener minimo una minuscula otra Mayuscula y un numero) ");
        String contrasena = sc.nextLine();

        String resultado = ValidarContrasena(contrasena);
        System.out.println(resultado);

        sc.close();
    }
}
