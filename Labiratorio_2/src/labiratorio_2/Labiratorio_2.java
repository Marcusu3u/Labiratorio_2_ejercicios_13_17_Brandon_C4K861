/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labiratorio_2;

import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class Labiratorio_2 {

    /**
     * @param args the command line arguments
     */
    public static void ejercicio13() {
        int suma = 0;
        for (int i = 2; i <= 1000; i = i + 2) {
            suma = suma + i;
        }
        System.out.println("La suma de los pares entre 2 y 1000 es: " + suma);
    }

    // 14
    public static void ejercicio14() {
        Scanner scaan = new Scanner(System.in);
        System.out.print("Ingrese grados celciu: ");
        double celciu = scaan.nextDouble();
        double farenjait = (9.0 / 5.0) * celciu + 32;
        System.out.println("Equivale a " + farenjait + " °farenjait");
    }

    // 15
    public static void ejercicio15() {
        Scanner scaan = new Scanner(System.in);
        System.out.print("Ingrese x: ");
        int x = scaan.nextInt();
        System.out.print("Ingrese ny: ");
        int ny = scaan.nextInt();
        long resultado = 1;
        for (int i = 1; i <= ny; i++) {
            resultado = resultado * x;
        }
        System.out.println(x + "'" + ny + " = " + resultado);
    }

    // 16
    public static void ejercicio16() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese numero (1-12): ");
        int mes = scan.nextInt();
        String[] meses = {
            "Enero","Febrero","Marzo","Abril","Mayo","Junio",
            "Julio","Agosto","Septiembre","Octubre","Noviembre","Diciembre"
        };
        if (mes >= 1 && mes <= 12) {
            System.out.println("Mes: " + meses[mes - 1]);
        } else {
            System.out.println("numero invalido.");
        }
    }

    // 17
    public static void ejercicio17() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese valor de x: ");
        int x = scan.nextInt();
        int f;
        if (x > 0) {
            f = x + 5;
        } else if (x < 0) {
            f = x*x;
        } else {
            f = 1;
        }
        System.out.println("F(x) = " + f);
    }

    // 18
    public static void ejercicio18() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese lado a: ");
        double a = scan.nextDouble();
        System.out.print("Ingrese lado b: ");
        double b = scan.nextDouble();
        System.out.print("Ingrese lado c: ");
        double c = scan.nextDouble();
        double p = (a + b + c) / 2;
        double area = Math.sqrt(p * (p - a) * (p - b) * (p - c));//Math.sqrt devuelve raiz
        System.out.println("area = " + area);
    }

    // 19
    public static void ejercicio19() {
        System.out.print("Ingrese numero a: ");
        Scanner scaan = new Scanner(System.in);
        int a = scaan.nextInt();
        System.out.print("Ingrese numero b: ");
     
        int b = scaan.nextInt();
        System.out.println("Antes = A= " + a + ", B  =" + b);
        int cambio = a;
        a = b;
        b = cambio;
        System.out.println("Despuea = A= " + a + ", B  =" + b);
    }

    // 20
    public static void ejercicio20() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese X0: ");
        double x0 = scan.nextDouble();
        System.out.print("Ingrese Y0: ");
        double y0 = scan.nextDouble();
        System.out.print("Ingrese X1: ");
        double x1 = scan.nextDouble();
        System.out.print("Ingrese Y1: ");
        double y1 = scan.nextDouble();

        double m = (y0 - y1) / (x0 - x1);
        double b = y0 - m * x0;
        System.out.println("La recta es: y = " + m + "x + " + b);
    }

    // 21
    public static void ejercicio21() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese K: ");
        int k = scan.nextInt();
        int suma = 0;
        for (int i = 1; i < k; i++) {
            suma = suma + i;
        }
        System.out.println("Suma = " + suma);
    }

    // 22
    public static void ejercicio22() {
        Scanner scan = new Scanner(System.in);
        System.out.print("ingrese la cantidad de numeros");
        int n = scan.nextInt();
        double suma = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Número " + i + ": ");
            double num = scan.nextDouble();
            suma = suma + num;
        }
        double media = suma / n;
        System.out.println("Promedio = " + media);
    }

    // 23
    public static void ejercicio23() {
        Scanner scaaan = new Scanner(System.in);
        int[] numeros = new int[10];
        int sumaPares = 0;
        int sumaImpares = 0; 
        int sumaTotal = 0;
        int cantidadPares = 0;
        int cantiapares = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = scaaan.nextInt();
            sumaTotal = sumaTotal + numeros[i];
            if (numeros[i] % 2 == 0) {
                sumaPares = sumaPares + numeros[i];
                cantidadPares++;
            } else {
                sumaImpares = sumaImpares + numeros[i];
                cantiapares++;
            }
        }

        System.out.println("Cantidad pares: " + cantidadPares);
        System.out.println("Cantidad impares: " + cantiapares);
        System.out.println("Suma total: " + sumaTotal);
        System.out.println("Suma pares: " + sumaPares);
        System.out.println("Suma impares: " + sumaImpares);
    }

    // 24
    public static void ejercicio24() {
        int sumaPares = 0, sumaImpares = 0;
        for (int i = 1; i <= 200; i++) {
            if (i % 2 == 0) sumaPares += i;
            else sumaImpares += i;
        }
        System.out.println("Suma pares: " + sumaPares);
        System.out.println("Suma impares: " + sumaImpares);
    }

    // 25
    public static void ejercicio25() {
        int suma = 0;
        for (int i = 1; i <= 100; i++) {
            suma += (i * i);
        }
        System.out.println("Suma de cuadrados = " + suma);
    }

    // 26
    public static void ejercicio26() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Ingrese N: ");
        int n = scan.nextInt();
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        System.out.println(n + "! = " + fact);
    }

    // 27
    public static void ejercicio27() {
        Scanner scan = new Scanner(System.in);
        int[] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = scan.nextInt();
        }
        int max = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
        }
        System.out.println("El valor mximo es= " + max);
    }
    
}
