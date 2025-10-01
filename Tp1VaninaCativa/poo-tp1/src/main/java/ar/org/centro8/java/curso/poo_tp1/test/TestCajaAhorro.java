package ar.org.centro8.java.curso.poo_tp1.Test;
@G

public class TestCajaAhorro {
public static void main(String[] args) {
    System.out.println("Test de caja de ahorro");
    Cuenta1.depositar(monto:150000);
    System.out.println(Cuenta1.get.Saldo());
    Cuenta2.depositar(monto:250000);
    System.out.println(Cuenta2.get.Saldo());
    Cuenta3.depositar(monto:50000);
    System.out.println(Cuenta3.get.Saldo());

    Cuenta1.extraer(monto:10000);
    System.out.println(Cuenta1.get.Saldo());
    Cuenta2.extraer(monto:5000);
    System.out.println(Cuenta2.get.Saldo());
    Cuenta3.extraer(monto:4500);
    System.out.println(Cuenta3.get.Saldo());
}
}   
