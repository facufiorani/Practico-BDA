package org.frc.isi.dba.creditos.app.objetos;

import java.util.UUID;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
@NoArgsConstructor
public class Cliente {
    private String codigo;
    private String nombre;
    private double saldo;
    private NivelCrediticio nivelCrediticio;

    public Cliente(String nombre, double saldo) {
        this.codigo = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.saldo = saldo;
        actualizarNivelCrediticio();
    };

    public void modificarSaldo(int saldoAgregar) {
        this.saldo += saldoAgregar;
        actualizarNivelCrediticio();
    }

    public void actualizarNivelCrediticio() {
        if (this.saldo < 0) {
            nivelCrediticio = NivelCrediticio.MOROSO;
        } else if (this.saldo > 0 && this.saldo < 300000) {
            nivelCrediticio = NivelCrediticio.BRONCE;
        } else if (this.saldo >= 300000 && this.saldo < 1000000) {
            nivelCrediticio = NivelCrediticio.PLATA;
        } else if (this.saldo > 1000000) {
            nivelCrediticio = NivelCrediticio.ORO;
        }
    }
};