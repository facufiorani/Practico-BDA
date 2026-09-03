package objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public abstract class Viaje {
    private String codigo;
    private int nroReserva;
    private double precio;
    private int tipoViaje;
    private Cliente cliente;
}
