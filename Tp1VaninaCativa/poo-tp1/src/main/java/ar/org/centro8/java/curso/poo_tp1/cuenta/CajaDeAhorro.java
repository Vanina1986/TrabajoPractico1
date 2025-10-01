package ar.org.centro8.java.curso.poo_tp1.Cuenta;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString

public class CajaDeAhorro extends Cuenta {
private float saldo;
private float tasaDeInteres;

public void depositar(float monto ){
    this.saldo+=saldo;
}

public void extraer(float monto){
    this.saldo-=saldo;
}
 public void cobrarInteres(float monto){
    this.tasaDeInteres=tasaDeInteres*monto/12;
 }
 
}