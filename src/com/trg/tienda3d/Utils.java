package com.trg.tienda3d;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Utils {

    public static int leerEntero(Scanner sc) {
        while (true) {
            try {
                int val = sc.nextInt();
                return val;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("Ingrese un entero válido: ");
            }
        }
    }

    public static double leerDouble(Scanner sc) {
        while (true) {
            try {
                double val = sc.nextDouble();
                sc.nextLine(); // limpiar fin de línea
                return val;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.print("Ingrese un número válido: ");
            }
        }
    }

    public static boolean leerBoolean(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("true") || s.equals("t") || s.equals("si") || s.equals("sí") || s.equals("s")) return true;
            if (s.equals("false") || s.equals("f") || s.equals("no") || s.equals("n")) return false;
            System.out.print("Ingrese true/false (sí/no): ");
        }
    }
}
