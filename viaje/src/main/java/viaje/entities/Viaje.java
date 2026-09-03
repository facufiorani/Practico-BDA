package viaje.entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class Viaje {
    protected String codigo;
    protected int nroReserva;
    protected double precio;
    protected int tipo;
    protected Cliente cliente;
}
