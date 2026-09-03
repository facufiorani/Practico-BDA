package viaje.utils;
import viaje.entities.*;
public class ViajeFactory {
    public static Viaje create(String[] datos) {
        String codigo = datos[0];
        int nroReserva = Integer.parseInt(datos[1]);
        double precio = Double.parseDouble(datos[2]);
        int tipoViaje = Integer.parseInt(datos[3]);
        int millasAcumuladas = Integer.parseInt(datos[4]);
        String codAerolinea = datos[5];
        int provinciasVisitadas = Integer.parseInt(datos[6]);
        int cantidadPasajeros = Integer.parseInt(datos[7]);
        int cantidadContenedores = Integer.parseInt(datos[8]);
        double costoPorKilo = Double.parseDouble(datos[9]);
        double pesoTransportado = Double.parseDouble(datos[10]);
        String nombreEmpresa = (datos[11]);
        String cuit = (datos[12]);
        Cliente cliente = new Cliente(nombreEmpresa, cuit);
        return switch(tipoViaje) {
            case 1 -> new Aereo(codigo, nroReserva, precio, tipoViaje, cliente, millasAcumuladas, codAerolinea);
            case 2 -> new Terrestre(codigo, nroReserva, precio, tipoViaje, cliente, provinciasVisitadas, cantidadPasajeros);
            case 3 -> new Maritimo(codigo, nroReserva, precio, tipoViaje, cliente, cantidadContenedores, costoPorKilo, pesoTransportado);
            default -> throw new IllegalArgumentException("Tipo de vije desconocido" + tipoViaje);
        };
    }
}
