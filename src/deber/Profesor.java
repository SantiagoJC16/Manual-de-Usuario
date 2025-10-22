
package deber;


public class Profesor {
    
    String nombre;
    String materia;
    double sueldo;
    
    public Profesor(){
        
    }
    public Profesor(String nombre, String materia, double sueldo){
        
        this.nombre = nombre;
        this.materia = materia;
        this.sueldo = sueldo;
        
    }
    
    public void informacion_profesor(){
        
        System.out.println("El nombre del profesor es: "+nombre+" Ensenia la materia de: "+materia+" y gana un sueldo de "+sueldo);
        
    }
}
