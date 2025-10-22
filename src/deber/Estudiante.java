
package deber;


public class Estudiante {
    
    String nombre;
    String materia;
    int edad;
 
    
    public Estudiante(){
        
    }
    
    public Estudiante(String nombre, String materia, int edad){
        
        this.nombre = nombre;
        this.materia = materia;
        this.edad = edad;
        
    }
    
    public void Infomacion_estudiante(){
        
        System.out.println("El nombre del estudiante es: "+nombre+" cursa la materia de: "+materia+"y su edad es: "+edad);
                
       
    }
}
