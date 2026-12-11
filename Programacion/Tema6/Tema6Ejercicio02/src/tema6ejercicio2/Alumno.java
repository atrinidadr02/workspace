package tema6ejercicio2;

public class Alumno extends Persona{
    //Atributos
    private String grupo;
    
    //Constructores
    public Alumno(){
        grupo = "";
    }
    public Alumno(String p, String g){
        super(p);
        grupo = g;
    }
    
    //Getters y Setters
    public String getGrupo(){
        return grupo;
    }
    public void setGrupo(String g){
        grupo = g;
    }
    
    //Otros metodos
    @Override
    public String saludar(){
        return "Hola, soy el alumno " + getNombre() + " y estoy en el grupo de " + grupo;
    }
    
    //Mostrar y toString
    public void mostrarEspecialidad(){
        System.out.println("Grupo: " + grupo);
    }
    @Override
    public String toString() {
        return super.toString() + ", grupo = " + grupo ;
    }
}
