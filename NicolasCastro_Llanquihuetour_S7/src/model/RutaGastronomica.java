/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author NICO
 */
public class RutaGastronomica extends ServicioTuristico {
    
      private String especialidad;

    public RutaGastronomica(String especialidad) {
        this.especialidad = especialidad;
    }

    public RutaGastronomica( String nombre, int precio, String especialidad) {
        super(nombre, precio);
        this.especialidad = especialidad;
    }
   @Override 
           public void mostrarInformacion(){
               super.mostrarInformacion();
             System.out.println("  tipo: Gastronomico    Especialidad:" +  especialidad);
           }
}
