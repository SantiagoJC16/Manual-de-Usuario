
package deber;


public class Deber {

   
    public static void main(String[] args) {
        
        Arquitecto arquitecto1 = new Arquitecto();
        Arquitecto arquitecto2 = new Arquitecto("Esteban", "1789345723");
        
        Estudiante xavier = new Estudiante();
        Estudiante santiago = new Estudiante("Santiago", "POO", 20);
        
        Medico doctor = new Medico();
        Medico cirujano = new Medico("Anastasio", "Mariscal Sucre", 30);
        
        Profesor docente = new Profesor();
        Profesor docente2 = new Profesor("Christian", "POO", 2);
        
        Programador junior = new Programador();
        Programador senior = new Programador("Santiago", "JAVA", 2000);
    }
    
}
