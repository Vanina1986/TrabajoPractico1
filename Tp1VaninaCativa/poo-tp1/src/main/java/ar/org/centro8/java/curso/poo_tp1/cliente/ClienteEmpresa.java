package ar.org.centro8.java.curso.poo_tp1.Cliente;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
//ToString

@Getter
//Getter

@Setter
//Setter

public class ClienteEmpresa extends Cliente {

    private String nombreFantasia;
    private int cuit;

    public ClienteEmpresa(int numeroCliente, String nombreFantasia, int cuit) {

        this.nombreFantasia = nombreFantasia;
        this.cuit = cuit;
    }

}
