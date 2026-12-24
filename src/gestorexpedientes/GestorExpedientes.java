/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestorexpedientes;
import java.util.Scanner;
import java.util.ArrayList;


/**
 *
 * @author nikol
 */
public class GestorExpedientes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Expediente ex1 = new Expediente("EX001", "Emiliano Martinez",15000,Estado.RECIBIDO);
        Expediente ex2 = new Expediente("EX002", "Guianluigi Rocio", 20345,Estado.INSCRITO);
        Expediente ex3 = new Expediente("EX003", "Marise Mizanttia",5660,Estado.FIRMADO);
        
        GestorCartera cartera = new GestorCartera();
        cartera.añadirExpediente(ex1);
        
        System.out.println(ex1.getEstado());
        System.out.println(ex2.getEstado());
        System.out.println(ex3.getEstado());
        System.out.println(ex1);
        System.out.println(ex2);
        System.out.println(ex3);
        ex1.avanzar();
        System.out.println(ex1);
        System.out.println(cartera.eliminarPorNumero("EX001") ? "Eliminado" : "No existe");
        Expediente encontrado = cartera.buscarPorNumero("EX001");
        System.out.println(encontrado !=null ? encontrado : "No existe");
         
   } 
    
}
