
package deber;


public class Programador {
    
    String nombre;
    String lenguaje_programacion;
    double sueldo;
    
    public Programador(){
        
    }
    
    public Programador(String nombre, String lenguaje_programacion,double sueldo){
        
        this.nombre = nombre;
        this.lenguaje_programacion = lenguaje_programacion;
        this.sueldo = sueldo;
        
    }
    
    public void informacion_programador(){
        
        System.out.println("El nombre del programador es: "+nombre+" Programa en: "+lenguaje_programacion+" gana un sueldo de "+sueldo+" dolares");
        
    }
}
