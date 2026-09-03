package org.frc.isi.dba.creditos.app;

import java.util.NoSuchElementException;

import org.frc.isi.dba.creditos.app.objetos.Cartera;
import org.frc.isi.dba.creditos.app.objetos.Cliente;
import org.frc.isi.dba.creditos.app.objetos.ReporteNivel;

public class App {
    public static void main(String[] args) {
        // Arranco con capacidad 2 a proposito, para ver crecer el arreglo
        Cartera cartera = new Cartera(2);
        mostrar(cartera, "Recien creada");

        Cliente ana = new Cliente("Ana", 500000);
        Cliente beto = new Cliente("Beto", -100);
        Cliente caro = new Cliente("Caro", 2000000);
        Cliente dario = new Cliente("Dario", 150000);

        System.out.println("\n--- Agregar hasta llenar la capacidad ---");
        cartera.agregarCuenta(ana);
        cartera.agregarCuenta(beto);
        mostrar(cartera, "Con 2 cuentas (lleno)");

        System.out.println("\n--- Agregar una mas: asegurarCapacidad duplica ---");
        cartera.agregarCuenta(caro);
        mostrar(cartera, "Con 3 cuentas");

        cartera.agregarCuenta(dario);
        mostrar(cartera, "Con 4 cuentas (lleno de nuevo)");

        System.out.println("\n--- Buscar ---");
        System.out.println("Caro esta en el indice: " + cartera.buscarUnaCuenta(caro.getCodigo()));

        System.out.println("\n--- Eliminar el del medio (indice 1 = Beto) ---");
        Cliente borrado = cartera.eliminarElemento(1);
        System.out.println("Devolvio: " + borrado.getNombre() + " (" + borrado.getNivelCrediticio() + ")");
        mostrar(cartera, "Tras eliminar a Beto");

        System.out.println("\n--- Eliminar el primero (indice 0 = Ana) ---");
        System.out.println("Devolvio: " + cartera.eliminarElemento(0).getNombre());
        mostrar(cartera, "Tras eliminar a Ana");

        System.out.println("\n--- Casos de error ---");
        probarErrorEliminar(cartera, 99);
        probarErrorEliminar(cartera, -1);
        probarErrorEliminar(cartera, 2); // hay capacidad pero no elemento ocupado

        try {
            cartera.buscarUnaCuenta(beto.getCodigo());
        } catch (NoSuchElementException e) {
            System.out.println("buscar a Beto (ya borrado) -> " + e.getMessage());
        }

        System.out.println("\n=== FASE III: Reporte de frecuencia por nivel ===");
        // Cargo mas clientes para que el reporte tenga de todo
        cartera.agregarCuenta(new Cliente("Elena", -5000));    // MOROSO
        cartera.agregarCuenta(new Cliente("Fabio", 50000));    // BRONCE
        cartera.agregarCuenta(new Cliente("Gina", 120000));    // BRONCE
        cartera.agregarCuenta(new Cliente("Hugo", 450000));    // PLATA
        mostrar(cartera, "Cartera final");

        System.out.println("\nFrecuencia:");
        ReporteNivel[] frecuencia = cartera.generarReporte();
        for (ReporteNivel r : frecuencia) {
            System.out.println("   " + r);
        }
    }

    private static void mostrar(Cartera cartera, String titulo) {
        System.out.println(titulo + " -> capacidad: " + cartera.obtenerTamano()
                + " | ocupados: " + cartera.obtenerPosicion());
        for (int i = 0; i < cartera.obtenerPosicion(); i++) {
            System.out.println("   [" + i + "] " + cartera.obtenerElemento(i).getNombre());
        }
    }

    private static void probarErrorEliminar(Cartera cartera, int pos) {
        try {
            cartera.eliminarElemento(pos);
            System.out.println("eliminar(" + pos + ") -> NO lanzo excepcion (mal)");
        } catch (NoSuchElementException e) {
            System.out.println("eliminar(" + pos + ") -> " + e.getMessage());
        }
    }
}
