package objects;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
public class Aereo extends Viaje {
    private int millasAcumuladas;
    private String codAerolinea;
    public Aereo(String codigo, int nroReserva, double precio, int tipoViaje, Cliente cliente, int millasAcumuladas, String codAerolinea) {
        super(codigo, nroReserva, precio, tipoViaje, cliente);
        this.millasAcumuladas = millasAcumuladas;
        this.codAerolinea = codAerolinea;
    }
}
