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

public class AgendaTelefonica {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
       

        ArrayList<Persona> personas = new ArrayList<>();
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList<>();
        ArrayList<Telefono> telefonos = new ArrayList<>();

        int opcion;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1- Registrar contactos");
            System.out.println("2- Registrar operadoras");
            System.out.println("3- Registrar telefonos");
            System.out.println("4- Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:

                    System.out.println("\n--- REGISTRAR CONTACTO ---");

                    System.out.print("Ingrese cedula: ");
                    String cedula = entrada.next();

                    System.out.print("Ingrese nombre: ");
                    String nombre = entrada.next();
                    
                    System.out.print("Ingrese el dia de nacimiento: ");
                    int dia = entrada.nextInt();

                    System.out.print("Ingrese el mes de nacimiento: ");
                    int mes = entrada.nextInt();

                    System.out.print("Ingrese el año de nacimiento: ");
                    int anio = entrada.nextInt();

                    Date fechaNac = new Date(anio - 1900, mes - 1, dia);

                    Persona persona = new Persona(cedula, nombre, fechaNac);
                    personas.add(persona);

                    System.out.println("Contacto registrado correctamente");
                    break;

                case 2:

                    System.out.println("\n--- REGISTRAR OPERADORA ---");

                    System.out.print("Ingrese codigo de la operadora: ");
                    int codigo = entrada.nextInt();

                    System.out.print("Ingrese nombre de la operadora: ");
                    String nombreOperadora = entrada.next();

                    OperadoraTelefonica operadora = new OperadoraTelefonica();

                    operadora.setCodigo(codigo);
                    operadora.setNombre(nombreOperadora);

                    operadoras.add(operadora);

                    System.out.println("Operadora registrada correctamente");
                    break;

                case 3:

                    System.out.println("\n--- REGISTRAR TELEFONO ---");

                    if (!personas.isEmpty() && !operadoras.isEmpty()) {

                        System.out.print("Ingrese numero de telefono: ");
                        int numero = entrada.nextInt();

                        System.out.print("Ingrese tipo de telefono (Movil/Casa/etc): ");
                        String tipo = entrada.next();

                        Telefono telefono = new Telefono(numero, tipo);

                        // BUSCAR PERSONA
                        boolean fuePersonaEncontrada = false;

                        do {

                            System.out.print("Ingrese cedula de la persona: ");
                            String cedulaBuscada = entrada.next();

                            for (Persona personaEncontrada : personas) {

                                if (personaEncontrada.getCedula().equals(cedulaBuscada)) {

                                    telefono.setUnaPersona(personaEncontrada);

                                    fuePersonaEncontrada = true;
                                    break;
                                }
                            }

                            if (!fuePersonaEncontrada) {
                                System.out.println("No se encontro la persona");
                            }

                        } while (!fuePersonaEncontrada);

                        // BUSCAR OPERADORA
                        boolean fueOperadoraEncontrada = false;

                        do {

                            System.out.print("Ingrese codigo de la operadora: ");
                            int codigoBuscado = entrada.nextInt();

                            for (OperadoraTelefonica operadoraEncontrada : operadoras) {

                                if (operadoraEncontrada.getCodigo() == codigoBuscado) {

                                    telefono.setUnaOperadora(operadoraEncontrada);

                                    fueOperadoraEncontrada = true;
                                    break;
                                }
                            }

                            if (!fueOperadoraEncontrada) {
                                System.out.println("No se encontro la operadora");
                            }

                        } while (!fueOperadoraEncontrada);

                        telefonos.add(telefono);

                        System.out.println("Telefono registrado correctamente");

                    } else {

                        System.out.println("Debe registrar personas y operadoras primero");
                    }

                    break;

                case 4:

                    System.out.println("Salida del sistema");
                    break;

                default:

                    System.out.println("Opcion invalida");
                    break;
            }

        } while (opcion != 4);

        // MOSTRAR DATOS

        System.out.println("\n===== CONTACTOS REGISTRADOS =====");

        for (Persona persona : personas) {
            System.out.println(persona);
        }

        System.out.println("\n===== OPERADORAS REGISTRADAS =====");

        for (OperadoraTelefonica operadora : operadoras) {
            System.out.println(operadora);
        }

        System.out.println("\n===== TELEFONOS REGISTRADOS =====");

        for (Telefono telefono : telefonos) {
            System.out.println(telefono);
        }
    }
}