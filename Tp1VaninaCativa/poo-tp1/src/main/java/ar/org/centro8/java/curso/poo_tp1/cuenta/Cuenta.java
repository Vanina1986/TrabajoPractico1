package ar.org.centro8.java.curso.poo_tp1.Cuenta;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class Cuenta {
private String numeroCliente;
private float saldo;

public void depositar(float saldo ){
this.saldo +=saldo;
}

public void extraer(float saldo ){
this.saldo -=saldo;
}
}
