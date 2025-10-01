package ar.org.centro8.java.curso.poo_tp1.Cuenta;



import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@ToString
@Setter

public class CuentaConvertivilidad extends CuentaCorriente {
 
public CuentaConvertivilidad(int numeroCuenta, float saldo) {
        super(numeroCuenta, saldo);
        //TODO Auto-generated constructor stub
    }
private float monedaPeso;
private float monedaDolar;
private float montoDolar;
private Object montoPeso;

public void depositarDolar(float montoDolar){
this.montoDolar+=montoDolar;
}

public void extraerDolar(float montoDolar){
this.montoDolar-=montoDolar;
}
public void convertirDolarApeso(float tasaDeConvertibilidad){
this.montoDolar=tasaDeConvertibilidad/monedaPeso;
}
public void convertirPesoAdolar(float tasaDeConvertibilidad){
this.montoPeso=monedaPeso*tasaDeConvertibilidad;
}
}
