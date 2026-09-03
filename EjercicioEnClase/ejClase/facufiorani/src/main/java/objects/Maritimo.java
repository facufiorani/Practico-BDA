package objects;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
public class Maritimo extends Viaje {
    private int cantidadContenedores;
    private double costoPorKilo;
    private double pesoTransportado;
    public Maritimo(String codigo, int nroReserva, double precio, int tipoViaje, Cliente cliente, int cantidadContenedores, double costoPorKilo, double pesoTransportado) {
        super(codigo, nroReserva, precio, tipoViaje, cliente);
        this.cantidadContenedores = cantidadContenedores;
        this.costoPorKilo = costoPorKilo;
        this.pesoTransportado = pesoTransportado;
    }
    public double calcularCostoTotal() {
        return (costoPorKilo * pesoTransportado);
    }
}
