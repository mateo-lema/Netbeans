/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;

import ec.edu.ups.clases.OperadoraTelefonica;
import ec.edu.ups.clases.Persona;
import ec.edu.ups.clases.Telefono;
import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author mateo
 */
public class AgendaTelefonica {

    public static void main(String[] args) {
        Date fechaNacimiento=new Date(2000,0,15);
        Persona personaUno=new Persona("0101010","Juan Luis", fechaNacimiento);
        OperadoraTelefonica operadoraUno=new OperadoraTelefonica(1,"Claro");
        Telefono telefonoUno= new Telefono(992334245,"Movil",personaUno,operadoraUno);
        //imprimir atributos telefono
        
        System.out.println("Datos");
        System.out.println("Nombre" + personaUno.getNombre());
        System.out.println("Cedula: "+personaUno.getCedula());
        System.out.println("Fecha Nacimiento: "+ personaUno.getFechaNacimiento());
        System.out.println();
       
        
        System.out.println(telefonoUno);
        
        //manejo Listas de Java
        
        ArrayList<OperadoraTelefonica> operadoras =new ArrayList();
        Scanner entrada = new Scanner(System.in);
        String continuar ="N";
        do{
            System.out.println("Ingresa el codigo de la operadora");
            int codigo= entrada.nextInt();
            System.out.println("Ingrese el nombre de la operadora: ");
            String nombre = entrada.next();
            
            OperadoraTelefonica operadora = new OperadoraTelefonica();
            operadora.setCodigo(codigo);
            operadora.setNombre(nombre);
            operadoras.add(operadora);
            
            
            System.out.println("¿Desea ingresar otra operadora");
            continuar = entrada.next();
        }while(continuar.equalsIgnoreCase("S"));
        for (OperadoraTelefonica operadorita:operadoras){
            System.out.println(operadorita);
            
        }
        //menu
        //1.registrar contactos(Implementar)
        //2.registrar operadoras(Implementar)
        //3. registrar telefonos(No Implementar)
         //4.salir
         //Subir a github(enlace publicado en teams)
    }
       
        
     
    
}   
