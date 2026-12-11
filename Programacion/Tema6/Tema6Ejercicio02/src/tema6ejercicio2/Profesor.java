package tema6ejercicio2;

public class Profesor extends Persona{
    //Atributos
    private String especialidad;
    
    //Constructores
    public Profesor(){
        especialidad = "";
    }
    public Profesor(String p, String e){
        super(p);
        especialidad = e;
    }
    
    //Getters y Setters
    public String getEspecialidad(){
        return especialidad;
    }
    public void setEspecialidad(String e){
        especialidad = e;
    }
    
    //Otros metodos
    @Override
    public String saludar(){
        return "Hola, soy el profesor " + getNombre() + " y soy de la especialidad de " + especialidad;
    }
    
    //Mostrar y toString
    public void mostrarEspecialidad(){
        System.out.println("Especialidad: " + especialidad);
    }
    @Override
    public String toString() {
        return super.toString() + ", especialidad = " + especialidad ;
    }
}
