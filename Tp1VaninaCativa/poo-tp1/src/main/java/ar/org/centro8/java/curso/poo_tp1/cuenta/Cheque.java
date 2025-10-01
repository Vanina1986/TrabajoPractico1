package ar.org.centro8.java.curso.poo_tp1.Cuenta;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
@AllArgsConstructor

public class Cheque {

    private String bancoEmisor;
    private LocalDate fechaDePago;
    private float montoCheque;
}
