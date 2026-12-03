package tema5ejercicio23;

public class Vehiculo {
    //Atributos
    private String matricula;
    private String modelo;
    private int potenciaCV;
    
    //Constructores
    public Vehiculo(){
        matricula = "";
        modelo = "";
        potenciaCV = 0;
    }
    public Vehiculo(String m, String mo, int p){
        matricula = m;
        modelo = mo;
        potenciaCV = p;
    }
    
    //Getter y Setters
    public String getMatricula(){
        return matricula;
    }
    public String getModelo(){
        return modelo;
    }
    public int getPotenciaCV(){
        return potenciaCV;
    }
    
    public void setMatricula(String m){
        matricula = m;
    }
    public void setModelo(String mo){
        modelo = mo;
    }
    public void setPotenciaCV(int p){
        potenciaCV = p;
    }
    
    //Mostrar y toString
    public void mostrarVehiculo(){
        System.out.println("Matrícula: " + matricula);
        System.out.println("Modelo: " + modelo);
        System.out.println("Potencia: " + potenciaCV + "CV");
    }
    @Override
    public String toString(){
        return "Matrícula= " + matricula + ", modelo: " + modelo + " y potencia: " + potenciaCV + "CV";
    }
}
