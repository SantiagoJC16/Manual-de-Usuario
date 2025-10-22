
package deber;


public class Arquitecto {
    
    String nombre;
    String cedula;
    
    public Arquitecto(){
        
    }
    
    public Arquitecto(String nombre,String cedula){
        
        this.nombre = nombre;
        this.cedula = cedula;
        
    }
    
    public void informacion(){
        
           System.out.println("El nombre del arquitecto es "+nombre+" y su cedula es: "+cedula);
           
    }
    
}
