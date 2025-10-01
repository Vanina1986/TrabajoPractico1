package ar.org.centro8.java.curso.poo_tp1.Test;

import ar.org.centro8.java.curso.poo_tp1.Cliente.ClienteEmpresa;

public class TestClienteEmpresa {
public static void main(String[] args) {
    System.out.println("Test de Cliente Empresas");
  ClienteEmpresa clienteEmpresa1=  new ClienteEmpresa(25,"Rammstein" ,2012335666);
ClienteEmpresa clienteEmpresa2= new ClienteEmpresa(26,"Gojira",2020255421);
ClienteEmpresa clienteEmpresa3=new ClienteEmpresa(26,"Apocalyptica",23600152);
System.out.println(clienteEmpresa1);
System.out.println(clienteEmpresa2);
System.out.println(clienteEmpresa3);


}
}
