package ar.org.centro8.java.curso.poo_tp1.Test;

import java.time.LocalDate;

import ar.org.centro8.java.curso.poo_tp1.Cuenta.Cheque;

public class TestCheque {
public static void main(String[] args) {
    System.out.println("Test de cheques");
Cheque cheque1= new Cheque("Banco Piano",LocalDate.of(2025, 8, 3), 45000);
Cheque cheque2= new Cheque("Banco Santader",LocalDate.of(2025, 7, 4), 60000);
Cheque cheque3=new Cheque(" Banco Galicia", LocalDate.of(2025, 9, 3), 50000);
System.out.println(cheque1);
System.out.println(cheque2);
System.out.println(cheque3);
}
}
