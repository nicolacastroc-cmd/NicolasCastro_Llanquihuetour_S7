/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author NICO
 */
public class ExcursionCultural extends ServicioTuristico {
    

    private String ubicacion; 


    public ExcursionCultural() {
        super();
    }

    // Constructor con parámetros
    public ExcursionCultural(String nombre, int precio, String ubicacion) {
        super(nombre, precio); 
        this.ubicacion = ubicacion; 
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
   @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); 
        System.out.println("Ubicación: " + ubicacion);
    }
}
