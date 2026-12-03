package tema5ejercicio23;

public class Autobus extends Vehiculo {
    //Atributos
    private int numPlazas;
    
    //Constructores
    public Autobus(){
        super();
        numPlazas = 0;
    }
    public Autobus(String m, String mo, int p, int np){
        super(m, mo, p);
        numPlazas = np;
    }
    
    //Getter y Setters
    public int getNumPlazas(){
        return numPlazas;
    }
    
    public void setNumPlazas(int np){
        numPlazas = np;
    }
    
    //Mostrar y toString
    public void mostrarAutobus(){
        super.mostrarVehiculo();
        System.out.println("Número de plazas: " + numPlazas);
    }
    @Override
    public String toString(){
        return super.toString() + ", número de plazas = " + numPlazas;
    }
}
