package encapsulamiento;

import java.util.Scanner;

public class Encapsulamiento {

    public static void main(String[] args) {
       
        Estudiante alumno = new Estudiante("", 0, "", "");
        System.out.println(" " + alumno.nombre);
        
        //alumno.setNombre("Xavier");
        Scanner teclado = new Scanner(System.in);
        
        String ingreso_nombre = teclado.nextLine();
        alumno.setNombre(ingreso_nombre);
        System.out.println(" " +  alumno.getNombre());
        
        int edad =0;
        do{
            edad = teclado.nextInt();
            if(edad <=0 ){
                System.out.println("El wawa aun no nace");
            }
            
        }while(edad <= 0 );  
        alumno.setEdad(edad);
        System.out.println(" El wawa tiene " +  alumno.getEdad());
        
        alumno.MostrarInfor();
        
    }

}
