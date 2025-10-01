package ar.org.centro8.java.curso.poo_tp1.Cliente;


import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class ClienteIndividual extends Cliente {
        private String nombre;
        private String apellido;
        private int dni;
        
       public ClienteIndividual(String nombre, String apellido, int dni) {
            this.nombre = nombre;
            this.apellido = apellido;
            this.dni = dni;
        }

    

}
 