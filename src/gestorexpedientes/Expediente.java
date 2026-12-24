/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestorexpedientes;

/**
 *
 * @author nikol
 */
public class Expediente {
    private String numExpediente;
    private String nombreCliente; 
    private int importe;
    private Estado estado; 
 
    public Expediente(String numExpediente, String nombreCliente, int importe, Estado estado){
        this.numExpediente=numExpediente;
        this.nombreCliente=nombreCliente; 
        this.importe=importe;
        this.estado=estado;
    }
    
    public void avanzar(){
        if(estado==Estado.RECIBIDO){
            estado=Estado.EN_REVISION;
        }else if(estado==Estado.EN_REVISION){
                    estado=Estado.FIRMADO;
        }else if(estado==Estado.FIRMADO){
            estado=Estado.INSCRITO;
        }else if(estado==Estado.INSCRITO){
            System.out.println("El ya está inscrito.");
            return;
        }else{
            throw new IllegalStateException("El expediente ya está inscrito.");
            
            
        }
        
    }
    
    
    public String getNumExpediente(){
        return numExpediente;
        
    }
    
    public String getNombreCliente(){
        return nombreCliente;
    }
    
    public int getImporte(){
        return importe;
    }
    
    public Estado getEstado(){
        return estado;
    }
    
    public void setNumExpediente(String numExpediente){
        this.numExpediente=numExpediente;
    }
    
    public void setNombreCliente(String nombreCliente){
        this.nombreCliente=nombreCliente;
    }
    
    public void setImporte(int importe){
        this.importe=importe;
    }

    public void setEstado(Estado estado){
        this.estado=estado;
    }
    
    @Override
    public String toString(){
        return "Expediente " + numExpediente + " | " + 
                nombreCliente + " | " + importe + " € | " + 
                estado;
        
    }
}
