package com.fiorani.bda;

import java.util.Scanner;

public class App { public static void main(String[] args) {
Scanner miEscaner = new Scanner(System.in);
int opcion = 1;
while (opcion != 4) {
    System.out.print("""
    ╔════════════════════════════════════╗
    ║ ✨ MENÚ PRINCIPAL ✨              ║
    ╠════════════════════════════════════╣
    ║ 1️⃣ 🎲 Saludar al usuario          ║
    ║ 2️⃣ 🧙 Calcular Suma               ║
    ║ 3️⃣ 🎓 Mostrar condición académica ║
    ║ 4️⃣ 🚪 Salir                       ║
    ╚════════════════════════════════════╝
    """);
    System.out.print("Ingrese una opcion:");
    opcion = miEscaner.nextInt();

    if (opcion == 3) {
    int aprobados = 0;
    int total = 0;
    System.out.print("Ingrese su nota:");
    int nota = miEscaner.nextInt();
    while (nota != -1) {
    if (nota >= 6) {
    System.out.println("Aprobado");
    aprobados++;
    } else {
    System.out.println("Desaprobado");
    }
    total++;

    System.out.print("Ingrese una nota (-1 para terminar): ");
    nota = miEscaner.nextInt();
    }

    System.out.println("Aprobados: " + aprobados + " de " + total);
    }
    if (opcion == 1) {
    System.out.println("Bienvenido a mi menu hecho con JAVA");
    }
    if (opcion == 2) {
    System.out.print("Ingrese un numero:");
    int num1 = miEscaner.nextInt();
    System.out.print("Ingrese otro numero:");
    int num2 = miEscaner.nextInt();
    int sum = num1 + num2;
    System.out.print("La suma de los dos numeros es: " + sum);
    }
    if (opcion == 4) {
    System.out.println("¡Hasta luego!");
    }
}
}
}