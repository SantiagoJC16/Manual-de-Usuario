
package deber;


public class Medico {
    
    String nombre;
    String nombre_hospital;
    int numero_pacientes;
    
    public Medico(){
        
    }
    
    public Medico(String nombre, String hospital, int numero_pacientes){
        
        this.nombre = nombre;
        this.nombre_hospital = hospital;
        this.numero_pacientes = numero_pacientes;
        
    }
    
    public void informacion_medico(){
        
        System.out.println("Su nombre es: "+nombre+" Trabaja en el hospital: "+nombre_hospital+" tuvo un total de "+numero_pacientes+" pacientes");
        
    }
}
