package viaje;

import viaje.entities.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import viaje.utils.*;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Set<Cliente> clientes = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader(
                "C:\\Users\\facun\\OneDrive\\Desktop\\3ro Ing Sistemas\\BDA\\Practico BDA\\viaje\\src\\main\\java\\viaje\\resources\\viajes (1).csv"))) {
            List<Viaje> viajes = br.lines()
                    .skip(1)
                    .map(linea -> {
                        System.out.println("Linea leida: " + linea);
                        return linea.split(";");
                    })
                    .map(datos -> ViajeFactory.create(datos))
                    .collect(Collectors.toList());
            for (Viaje v : viajes) {
                clientes.add(v.getCliente());
            }
            int cantidadClientes = clientes.size();
            Map<Integer, Long> cantidadViajesTipo = viajes.stream()
                    .collect(Collectors.groupingBy(viaje -> viaje.getTipo(), Collectors.counting()));

            // Consigna I: Mostrar por pantalla la cantidad única de clientes cargados.
            System.out.println("Consigna numero I: Mostrar por pantalla la cantidad única de clientes cargados.");
            System.out.println();
            System.out.println(cantidadClientes);
            System.out.println();

            // Consigna II: Solicitar y mostrar la cantidad de cada tipo de viaje.
            System.out.println("Consigna numero II: Solicitar y mostrar la cantidad de cada tipo de viaje");
            System.out.println();
            cantidadViajesTipo.forEach((key, value) -> {
                System.out.println("Tipo: " + key + "Cantidad por Tipo: " + value);
            });

            // Consigna III: Totales transportados
            int totalPasajerosPorTipo = viajes.stream().filter(v -> v.getTipo() == 2)
                    .mapToInt(v -> ((Terrestre) v).getCantidadPasajeros()).sum();

            int totalMillasAcumuladas = viajes.stream().filter(v -> v.getTipo() == 1)
                    .mapToInt(v -> ((Aereo) v).getMillasAcumuladas()).sum();
            int totalContenedores = viajes.stream().filter(v -> v.getTipo() == 3)
                    .mapToInt(v -> ((Maritimo) v).getCantidadContenedores()).sum();

            System.out.println();
            System.out.println("Consigna numero III: a) Cantidad total de pasajeros transportados");
            System.out.println(totalPasajerosPorTipo);
            System.out.println("Consigna numero III: b) Cantidad total de millas acumuladas.");
            System.out.println(totalMillasAcumuladas);
            System.out.println("Consigna numero III: c) Cantidad total de contenedores transportados.");
            System.out.println(totalContenedores);

            // Consigna IV: Costo total de un viaje marítimo (IMPLEMENTAR EL METODO EN LA
            // CLASE)

            // Consigna V: Costo acumulado de viajes marítimos
            double costoAcumuladoMaritimo = viajes.stream()
                    .filter(v -> v.getTipo() == 3 && ((Maritimo) v).getCantidadContenedores() >= 5)
                    .mapToDouble(v -> ((Maritimo) v).costoTotalMaritimo()).sum();
            System.out.println();
            System.out.println("Consigna numero V: Costo acumulado de viajes marítimos");
            System.out.println(costoAcumuladoMaritimo);
            // Consigna Extra Power Point: el viaje más caro
            Optional<Viaje> masCaro = viajes.stream().max(Comparator.comparingDouble(v -> v.getPrecio()));
            System.out.println("El viaje mas caro: " + masCaro.get());
            // Consigna Bonus 1) Precio promedio por tipo de viaje

            // UNA FORMA
            double precioPromedioTipoViaje1 = viajes.stream().filter(V -> V.getTipo() == 1)
                    .mapToDouble(v -> v.getPrecio()).average().orElse(0);
            double precioPromedioTipoViaje2 = viajes.stream().filter(V -> V.getTipo() == 2)
                    .mapToDouble(v -> v.getPrecio()).average().orElse(0);
            double precioPromedioTipoViaje3 = viajes.stream().filter(V -> V.getTipo() == 3)
                    .mapToDouble(v -> v.getPrecio()).average().orElse(0);
            System.out.println("--- SIN GROUPING BY ---");
            System.out.println("Tipo 1  Precio Promedio: " + precioPromedioTipoViaje1);
            System.out.println("Tipo 2  Precio Promedio: " + precioPromedioTipoViaje2);
            System.out.println("Tipo 3  Precio Promedio: " + precioPromedioTipoViaje3);
            // OTRA FORMA CON GROUPING BY

            Map<Integer, Double> precioPromedioPorTipo = viajes.stream()
                    .collect(Collectors.groupingBy(v -> v.getTipo(), Collectors.averagingDouble(v -> v.getPrecio())));
            System.out.println("--- CON GROUPING BY ---");
            System.out.println();
            System.out.println("Precio Promedio Por Tipo");
            System.out.println();
            precioPromedioPorTipo.forEach(
                    (tipo, Promedio) -> System.out.println("Tipo: " + tipo + "     Promedio por tipo: " + Promedio));
            // Consigna Bonus 2) Top 3 viajes más caros
            List<Viaje> topTresViajesMasCaros = viajes.stream()
                    .sorted(Comparator.comparingDouble(Viaje::getPrecio).reversed()).collect(Collectors.toList());
            System.out.println("Top Tres Viajes mas caros");
            for (int i = 0; i < 3; i++) {
                System.out.println("Precio de Viaje:  " + (i + 1) + "   " + topTresViajesMasCaros.get(i));
            }
            // Consigna Bonus 3) Agrupar los viajes por cliente
            Optional<Map.Entry<String, Long>> cantidadViajePorEmpresa = viajes.stream()
                    .collect(Collectors.groupingBy(v -> v.getCliente().getNombreEmpresa(), Collectors.counting()))
                    .entrySet().stream().max(Comparator.comparingLong(v -> v.getValue()));
            System.out.println(cantidadViajePorEmpresa.get());

        } catch (IOException error) {
            System.out.println(error);
        }
    }
}
