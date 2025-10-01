package ar.org.centro8.java.curso.poo_tp1.Cuenta;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor

public class CuentaCorriente extends  Cuenta {
private int numeroCuenta;
private float saldo;

public void depositar(float monto){
    this.saldo+=saldo;
}

public void extraer(float monto){
    this.saldo-=saldo;
}
public void depositarCheque(float montoCheque){
this.saldo+=saldo+montoCheque;
}
}
