package encapsulamiento;


public class Estudiante {

    String nombre;
    int edad;
    String apellido;
    String direccion;

    public Estudiante(String nombreC, int edadC, String apellidoC, String direccionC) {
        //El constructor, no necesito utilizar mucho contenido por eso no se utiliza return

        this.nombre = nombreC;
        this.edad = edadC;
        this.apellido = apellidoC;
        this.direccion = direccionC;

    }
    
    //Archivo es una clase 
    //Getter permite leer el valor de un atributo privado de forma controlada
    //Obtiene el nombre Santiago
    public String getNombre() {
        return nombre;
    }

    //Setter permite cambiar el valor de un atributo privado de forma controlada
    // El set siempre tendra parametros 
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public int getEdad(){
        return edad;
    }
    
    public void setEdad(int edad){
        
        if(edad > 0){
            
            this.edad = edad;
            
        }else{
            
            System.out.println("Aun no nace oe");
        }
    }
    
    public void MostrarInfor(){
        
        System.out.println("Su nombre es " + nombre + " Su edad es "+ edad);
        
    }
}
