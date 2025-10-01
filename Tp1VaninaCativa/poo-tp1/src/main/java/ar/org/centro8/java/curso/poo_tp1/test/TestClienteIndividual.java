package ar.org.centro8.java.curso.poo_tp1.Test;

import ar.org.centro8.java.curso.poo_tp1.Cliente.ClienteIndividual;

public class TestClienteIndividual {
    public static void main(String[] args) {
        System.out.println("Test Cliente Individual");
        //Se creo un objeto de la clase ClienteIndividual
        ClienteIndividual clienteIndividual1 = new ClienteIndividual("Michael", "Hutchence", 16256668);
        ClienteIndividual clienteIndividual2 = new ClienteIndividual("Till", "Lindemann", 20132336);
        ClienteIndividual clienteIndividual3 = new ClienteIndividual("Mikhail", "Baryshnikov", 10223564);
        //un objeto es una instancia de la clase , es una entidad con caracteristicas en este caso son atributos en este
        //este caso los atributos son nombre,apelldo y dni


       //impresion de los valores de los atributos
        System.out.println(clienteIndividual1);
        System.out.println(clienteIndividual2);
        System.out.println(clienteIndividual3);

    }
}
