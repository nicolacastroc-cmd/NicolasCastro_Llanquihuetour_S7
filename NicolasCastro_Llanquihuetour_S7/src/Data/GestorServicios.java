/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Data;
import model.* ;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author NICO
 */
public class GestorServicios {
    
    private List<ServicioTuristico> lista = new ArrayList<>();
    
    public void cargarServicios() {

       lista.add(new RutaGastronomica("Sabores de casa ", 25000, "Cordero al palo"));

       lista.add(new RutaGastronomica("Ruta de la carne", 20000, "Carnes artesanales"));

       lista.add(new ServicioTuristico("Tour Genérico", 10000)); 
       
       lista.add(new ExcursionCultural ("Termas de Chillan ",15000,"Chillan")); 
       
        lista.add(new ExcursionCultural("Tour Historico", 15000, "Chillan")); 

   }
    public List<ServicioTuristico> getLista(){
         return lista;
    
    }
    
 
    }
    
    

