/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ui;
import Data.GestorServicios;
import model.ServicioTuristico;
/**
 *
 * @author NICO
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                          GestorServicios gestor =new GestorServicios();
                          gestor.cargarServicios();
                          
                          System.out.println("CATALOGO LLANQUIHUE TOUR");
                          for(ServicioTuristico s : gestor.getLista()) {
                              s.mostrarInformacion();
                          }
    }
    
}
