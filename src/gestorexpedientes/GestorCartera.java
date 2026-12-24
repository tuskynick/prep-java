/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestorexpedientes;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author nikol
 */
public class GestorCartera {
    ArrayList<Expediente>expedientes = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);
    
   public void añadirExpediente(Expediente nuevoExpediente){
       for(int i=0;i<expedientes.size();i++){
           if(expedientes.get(i).getNumExpediente().equals(nuevoExpediente.getNumExpediente())){
               throw new IllegalArgumentException("Este expediente ya existe, prueba otro.");
               
           }
           
       }
       expedientes.add(nuevoExpediente);
   
       
       
       
       
       
   }
    


public ArrayList<Expediente> buscarPorNombre(String nombre){
    ArrayList<Expediente>encontrados = new ArrayList<>(); 
    for(int i=0; i<expedientes.size();i++){
        if(expedientes.get(i).getNombreCliente().equals(nombre)){
            
            
            
        }
        
    }
    return encontrados;
}


public boolean eliminarPorNumero(String num){
    ArrayList<Expediente>resultado = new ArrayList<>(); 
    for(int i=0; i<expedientes.size();i++){
        if(expedientes.get(i).getNumExpediente().equals(num)){
            expedientes.remove(i);
            return true;
        }
       
    }
    return false;
}


public Expediente buscarPorNumero(String num){
    for(int i=0; i<expedientes.size();i++){
        if(expedientes.get(i).getNumExpediente().equals(num)){
            return expedientes.get(i);
        }
    }
    return null;    
}
}