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
//        Date fechaNacimiento = new Date(2000, 0, 15);
//        Persona personaUno = new Persona("0101010", "Juan Luis", fechaNacimiento);
//        OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1, "Claro");
//        Telefono telefonoUno = new Telefono(992334245, "Movil", personaUno, operadoraUno);
//        //imprimir atributos telefono
//
//        System.out.println("Datos");
//        System.out.println("Nombre" + personaUno.getNombre());
//        System.out.println("Cedula: " + personaUno.getCedula());
//        System.out.println("Fecha Nacimiento: " + personaUno.getFechaNacimiento());
//        System.out.println();
//
//        System.out.println(telefonoUno);

        //manejo Listas de Java
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
        Scanner entrada = new Scanner(System.in);
        String continuar = "N";

 
        ArrayList<Persona> personas = new ArrayList();
        int opcion = 0;
        do {
            System.out.println("\n MENU ");
            System.out.println("1-Registrar contactos");
            System.out.println("2-Registrar operadoras");
            System.out.println("3-Registrar telefonos");
            System.out.println("4-Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Registrar contacto\n");
                     System.out.print("Ingrese cedula: \n");
                    String cedula = entrada.next();

                    System.out.print("Ingrese nombre: \n");
                    String nombre = entrada.next();

                    

                    Persona persona = new Persona(cedula, nombre);

                    personas.add(persona);
                    break;
                case 2:
                    System.out.println("Registrar Operadora\n");
                    System.out.println("Ingresa el codigo de la operadora:  \n");
                        int codigo = entrada.nextInt();
                        System.out.println("Ingrese el nombre de la operadora: \n");
                        String nombreOperadora = entrada.next();

                        OperadoraTelefonica operadora = new OperadoraTelefonica();
                        operadora.setCodigo(codigo);
                        operadora.setNombre(nombreOperadora);
                        operadoras.add(operadora);
                        break;
                    

                case 3:
                    System.out.println("Nada");
                    break;

                case 4:
                    System.out.println("Salida");
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }

        } while (opcion != 4);
        System.out.println("\n Contacto Registrado");
        for (Persona i : personas) {
            System.out.println(i);
        }

        System.out.println("\n Operadora Registrada");
        for (OperadoraTelefonica i : operadoras) {
            System.out.println(i);
        }
        

    }

}
