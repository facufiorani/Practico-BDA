package org.frc.isi.dba.creditos.app.objetos;

import lombok.Getter;

@Getter
public class ReporteNivel {
    private final NivelCrediticio nivel; // El nivel no cambia
    private int cantidad;                // La cantidad SÍ puede cambiar

    public ReporteNivel(NivelCrediticio nivel) {
        this.nivel = nivel;
        this.cantidad = 0;
    }

    // El método clave: modifica el atributo interno directamente sin usar 'new'
    public void incrementar() {
        this.cantidad++;
    }

    @Override
    public String toString() {
        return nivel + ": " + cantidad;
    }
}
