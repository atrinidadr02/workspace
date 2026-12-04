package tema5ejercicio24;

public class Productos {
    //Atributos
    private String fechaCaducidad;
    private int numeroLote;
    
    //Constructores
    public Productos(){
        fechaCaducidad = "";
        numeroLote = 0;
    }
    public Productos(String f, int n){
        fechaCaducidad = f;
        numeroLote = n;
    }
    
    //Getters y Setters
    public String getFechaCaducidad(){
        return fechaCaducidad;
    }
    public int getNumeroLote(){
        return numeroLote;
    }
    
    public void setFechaCaducidad(String f){
        fechaCaducidad = f;
    }
    public void setNumeroLote(int n){
        numeroLote = n;
    }
    
    //Mostrar y toStrinng
    public void mostrarProductos(){
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Número de lote: " + numeroLote);
    }
    @Override
    public String toString(){
        return "Fecha de caducidad: " + fechaCaducidad + ", número de lote: " + numeroLote;
    }
}
