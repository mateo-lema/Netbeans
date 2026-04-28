/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.clases;

/**
 *
 * @author mateo
 */
public class Telefono {

    private int numero;
    private String tipo;
    //Los siguientes atributos se crean a partir de las relaciones del diagrama
    private Persona unaPersona;
    private OperadoraTelefonica unaOperadora;

    public Telefono(int numero, String tipo, Persona unaPersona, OperadoraTelefonica unaOperadora) {
        this.numero = numero;
        this.tipo = tipo;
        this.unaPersona = unaPersona;
        this.unaOperadora = unaOperadora;
    }

    public Telefono(int numero, String tipo) {
        //buscar persona en la lista de personas
        this.numero = numero;
        this.tipo = tipo;

    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Persona getUnaPersona() {
        return unaPersona;
    }

    public void setUnaPersona(Persona unaPersona) {
        this.unaPersona = unaPersona;
    }

    public OperadoraTelefonica getUnaOperadora() {
        return unaOperadora;
    }

    public void setUnaOperadora(OperadoraTelefonica unaOperadora) {
        this.unaOperadora = unaOperadora;
    }
//    @Override
//   public String toString (){
//       String resultado = "Datos del telefono:  \n";
//       resultado+="Numero de telefono: "+numero+ "\n";
//       resultado+="Tipo de telefono:"+ tipo+ "\n";
//       resultado+=unaPersona+"\n";
//       resultado+="operadora: "+ unaOperadora + "\n";
//       
//       return resultado;
//               
//   }

    @Override
    public String toString() {
        return "Numero de telefono: " + numero+ "\nTipo de telefono: " + tipo;

    }

}
