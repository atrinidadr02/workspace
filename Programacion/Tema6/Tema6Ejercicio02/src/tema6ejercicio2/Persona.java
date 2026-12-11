package tema6ejercicio2;

public abstract class Persona{
    //Atributos
    private String nombre;
    
    //Constructores
    public Persona(){
        nombre = "";
    }
    public Persona(String n){
        nombre = n;
    }
    
    //Getters y Setters
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String n){
        nombre = n;
    }
    
    //Otros metodos
    public abstract String saludar();
    
    //Mostrar y toString
    public void mostrarPersona(){
        System.out.println("Nombre: " + nombre);
    }
    @Override
    public String toString() {
        return "Persona: nombre = " + nombre ;
    }
       
}
