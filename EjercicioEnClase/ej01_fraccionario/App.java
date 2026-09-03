package ej01_fraccionario;
public class App {
public static void main(String[] args) {
Fraccionario numeroFraccionario = null;

int numerador, denominador;

numerador = (int) (Math.random() * 1501 + 1);
denominador = (int) (Math.random() * 1501 + 1);

numeroFraccionario = new Fraccionario(numerador, denominador);

Fraccionario otrFraccionario = new Fraccionario();
otrFraccionario.setNumerador((int) (Math.random() * 1501 + 1));
otrFraccionario.setDenominador((int) (Math.random() * 1501 + 1));
System.out.println("Fraccionario 1: " + numeroFraccionario);
System.out.println("Fraccionario 2: " + otrFraccionario);

System.out.println("El numerador de otro fraccionario es "
+ otrFraccionario.getNumerador());

// SUMA
System.out.println("Suma: "
+ numeroFraccionario.sumar(otrFraccionario));

// RESTA
System.out.println("Resta: "
+ numeroFraccionario.restar(otrFraccionario));

// DIVISION
System.out.println("Division: "
+ numeroFraccionario.dividir(otrFraccionario));

// SIMPLIFICAR
numeroFraccionario.simplificar();

System.out.println("Fraccionario 1 simplificado: "
+ numeroFraccionario);
}
}