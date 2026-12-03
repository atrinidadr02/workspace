package tema5ejercicio23;

public class Taxi extends Vehiculo {
    //Atributos
    private int numLicencia;
    
    //Constructores
    public Taxi(){
        super();
        numLicencia = 0;
    }
    public Taxi(String m, String mo, int p, int nl){
        super(m, mo, p);
        numLicencia = nl;
    }
    
    //Getter y Setters
    public int getNumLicencia(){
        return numLicencia;
    }
    
    public void setNumLicencia(int nl){
        numLicencia = nl;
    }
    
    //Mostrar y toString
    public void mostrarTaxi(){
        super.mostrarVehiculo();
        System.out.println("Número de licencia: " + numLicencia);
    }
    @Override
    public String toString(){
        return super.toString() + ", número de licencia = " + numLicencia;
    }
}
