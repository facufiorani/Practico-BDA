package objects;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
public class Terrestre extends Viaje {
    private int provinciasVisitadas;
    private int cantidadPasajeros;
    public Terrestre(String codigo, int nroReserva, double precio, int tipoViaje, Cliente cliente, int provinciasVisitadas, int cantidadPasajeros ) {
        super(codigo, nroReserva, precio, tipoViaje, cliente);
        this.provinciasVisitadas = provinciasVisitadas;
        this.cantidadPasajeros = cantidadPasajeros;
    }
}
