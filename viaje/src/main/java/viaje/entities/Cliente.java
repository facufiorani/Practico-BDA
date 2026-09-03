package viaje.entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Cliente {
    private String nombreEmpresa;
    private String cuit;
}
