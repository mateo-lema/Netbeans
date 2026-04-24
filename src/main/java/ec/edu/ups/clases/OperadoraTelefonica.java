/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.clases;

/**
 *
 * @author mateo
 */
public class OperadoraTelefonica {
    //Cuando se crea una clase siempre se debe poner un codigo. Ejemplo persona es la cedula
    private int codigo;
    private String nombre;
    
    public OperadoraTelefonica (int codigo, String nombre){
        this.codigo=codigo;
        this.nombre=nombre;
    }

    public OperadoraTelefonica() {
    }
    

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "OperadoraTelefonica  {" + "codigo=" + codigo + ", nombre=" + nombre + '}';
    }
    
}
