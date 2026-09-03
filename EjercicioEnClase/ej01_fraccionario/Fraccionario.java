package ej01_fraccionario;
public class Fraccionario {
    private int numerador;
    private int denominador;

    public Fraccionario() {
        numerador = 0;
        denominador = 0;
    }

    public Fraccionario(int num, int den) {
        numerador = num;
        denominador = den;
    }

    public void setNumerador(int num) {
        numerador = num;
    }

    public void setDenominador(int den) {
        denominador = den;
    }

    public int getNumerador() {
        return numerador;
    }

    public int getDenominador() {
        return denominador;
    }

    public Fraccionario sumar(Fraccionario otro) {
        int nuevoNumerador;
        int nuevoDenominador;
        nuevoDenominador = denominador * otro.getDenominador();
        nuevoNumerador = (numerador * otro.getDenominador())
                + (otro.getNumerador() * denominador);

        return new Fraccionario(nuevoNumerador, nuevoDenominador);
    }

    public Fraccionario restar(Fraccionario otro) {
        int nuevoNumerador;
        int nuevoDenominador;

        if (denominador == otro.getDenominador()) {
            nuevoNumerador = numerador - otro.getNumerador();
            nuevoDenominador = denominador;
        } else {
            nuevoDenominador = denominador * otro.getDenominador();
            nuevoNumerador = (numerador * otro.getDenominador())
                    - (otro.getNumerador() * denominador);
        }

        return new Fraccionario(nuevoNumerador, nuevoDenominador);
    }

    public Fraccionario dividir(Fraccionario otro) {
        int nuevoNumerador;
        int nuevoDenominador;

        nuevoNumerador = numerador * otro.getDenominador();
        nuevoDenominador = denominador * otro.getNumerador();

        return new Fraccionario(nuevoNumerador, nuevoDenominador);
    }

    private int obtenerMCD(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }

        return a;
    }

    public void simplificar() {
        int mcd;

        mcd = obtenerMCD(numerador, denominador);

        numerador = numerador / mcd;
        denominador = denominador / mcd;
    }

    @Override
    public String toString() {
        return numerador + "/" + denominador;
    }
}