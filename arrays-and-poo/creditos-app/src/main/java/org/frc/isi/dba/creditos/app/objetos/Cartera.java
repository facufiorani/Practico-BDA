package org.frc.isi.dba.creditos.app.objetos;

import java.util.NoSuchElementException;

public class Cartera {
    private Cliente[] cuentas;
    private int posicion;
    public Cartera() {
        this.cuentas = new Cliente[10];
        this.posicion = 0;
    }
    public Cartera(int size) {
        this.cuentas = new Cliente[size];
        this.posicion = 0;
    }
    private void asegurarCapacidad() {
        if (posicion >= this.cuentas.length) {
            Cliente[] nuevo = new Cliente[2*cuentas.length];
            System.arraycopy(this.cuentas, 0, nuevo, 0, this.cuentas.length);
            cuentas = nuevo;
        }
    }
    private void mantenerIntegridad(int pos) {
        Cliente[] nuevo = new Cliente[this.cuentas.length - 1];
        System.arraycopy(this.cuentas, 0, nuevo, 0, pos);
        System.arraycopy(this.cuentas, pos + 1, nuevo, pos, posicion - pos - 1);
        this.cuentas = nuevo;
        posicion--;
    }
    public void agregarCuenta(Cliente cuenta) {
        asegurarCapacidad();
        cuentas[posicion] = cuenta;
        posicion++;
    }
    public Cliente eliminarElemento(int pos) {
        if (pos < 0 || pos >= posicion) {
            throw new NoSuchElementException("Remove: No existe el elemento a eliminar");
        }
        Cliente eliminado = cuentas[pos];
        mantenerIntegridad(pos);
        return eliminado;
    }
    public int buscarUnaCuenta(String codigo) {
        for (int i = 0; i < posicion; i++) {
            if (cuentas[i] != null && cuentas[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        throw new NoSuchElementException("Error: NO existe la cuenta buscada en el arreglo.");
    }
    public ReporteNivel[] generarReporte() {
        NivelCrediticio[] niveles = NivelCrediticio.values();
        ReporteNivel[] frecuencia = new ReporteNivel[niveles.length];
        for (int i = 0; i < niveles.length; i++) {
            frecuencia[i] = new ReporteNivel(niveles[i]);
        }
        for (int i = 0; i < posicion; i++) {
            frecuencia[cuentas[i].getNivelCrediticio().ordinal()].incrementar();
        }
        return frecuencia;
    }
    public int obtenerTamano() {
        return cuentas.length;
    }
    public int obtenerPosicion() {
        return posicion;
    }
    public Cliente obtenerElemento(int i) {
        return cuentas[i];
    }
}
