package facufiorani;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import objects.Aereo;
import objects.Viaje;
import objects.Cliente;
import objects.Maritimo;
import objects.Terrestre;
import objects.RegistroDeViajes;

public class App {
    public static void main(String[] args) {
        String csvFile = "C:\\Users\\facun\\OneDrive\\Desktop\\3ro Ing Sistemas\\BDA\\PRACTICO\\EjercicioEnClase\\ejClase\\facufiorani\\src\\main\\java\\facufiorani\\viajes.csv";
        String csvSplit = ";";

        RegistroDeViajes registro = new RegistroDeViajes();

        Cliente[] clientes = new Cliente[100];
        int cantidadClientes = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(csvSplit);

                String codigo = datos[0];
                int nroReserva = Integer.parseInt(datos[1]);
                double precio = Double.parseDouble(datos[2]);
                int tipo = Integer.parseInt(datos[3]);
                String nombreEmpresa = datos[11];
                String cuit = datos[12];

                Cliente cliente = null;

                for (int i = 0; i < cantidadClientes; i++) {
                    if (clientes[i].getCuit().equals(cuit)) {
                        cliente = clientes[i];
                        break;
                    }
                }
                if (cliente == null) {
                    clientes[cantidadClientes] = new Cliente(nombreEmpresa, cuit);
                    cliente = clientes[cantidadClientes];
                    cantidadClientes++;
                }

                Viaje viaje = null;

                switch (tipo) {
                    case 1:
                        int millas = Integer.parseInt(datos[4]);
                        String codAerolinea = datos[5];
                        viaje = new Aereo(codigo, nroReserva, precio, tipo, cliente, millas, codAerolinea);
                        break;
                    case 2:
                        int provinciasVisitadas = Integer.parseInt(datos[6]);
                        int cantidadPasajeros = Integer.parseInt(datos[7]);
                        viaje = new Terrestre(codigo, nroReserva, precio, tipo, cliente, provinciasVisitadas,
                                cantidadPasajeros);
                        break;
                    case 3:
                        int cantidadContenedores = Integer.parseInt(datos[8]);
                        double costoPorKilo = Double.parseDouble(datos[9]);
                        double pesoTransportado = Double.parseDouble(datos[10]);
                        viaje = new Maritimo(codigo, nroReserva, precio, tipo, cliente, cantidadContenedores,
                                costoPorKilo, pesoTransportado);
                        break;
                    default:
                        break;
                }
                if (viaje != null) {
                    registro.agregar(viaje);
                }
            }
            System.out.println("Clientes: " + cantidadClientes);
        } catch (IOException error) {
            System.out.println("Error al leer el archivo.");
        }
        int cantAereos = 0;
        int cantTerrestres = 0;
        int cantMaritimos = 0;
        int totalPasajeros = 0;
        int totalMillas = 0;
        int totalContenedores = 0;
        for (Viaje v : registro) {
            System.out.println(v);
            if (v.getTipoViaje() == 1) {
                cantAereos ++;
                totalMillas += ((Aereo)v).getMillasAcumuladas();
            }
            if (v.getTipoViaje() == 2) {
                cantTerrestres++;
                totalPasajeros += ((Terrestre)v).getCantidadPasajeros();
            }
            if (v.getTipoViaje() == 3) {
                cantMaritimos++;
                totalContenedores += ((Maritimo)v).getCantidadContenedores();
            }
        }
        double costoAcumulado = 0;
        for (Maritimo m : registro.soloMaritimosConContenedoresDesde(5)) {
            costoAcumulado += m.calcularCostoTotal();
        }

        System.out.println();
        System.out.println("--- Consigna 2: cantidad de viajes por tipo ---");
        System.out.println("Aereos:     " + cantAereos);
        System.out.println("Terrestres: " + cantTerrestres);
        System.out.println("Maritimos:  " + cantMaritimos);

        System.out.println();
        System.out.println("--- Consigna 3: totales acumulados ---");
        System.out.println("Total de pasajeros (terrestres):   " + totalPasajeros);
        System.out.println("Total de millas (aereos):          " + totalMillas);
        System.out.println("Total de contenedores (maritimos): " + totalContenedores);

        System.out.println();
        System.out.println("--- Consigna 5 ---");
        System.out.printf("Costo total acumulado (maritimos con 5+ contenedores): $%,.2f%n", costoAcumulado);
        
    }
}
