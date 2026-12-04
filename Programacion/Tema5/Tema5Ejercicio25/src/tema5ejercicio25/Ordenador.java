package tema5ejercicio25;

public class Ordenador {
    //Atributos
    private int cantidadRAM;
    private int capacidadDD;
    private String modeloProces;
    private String modeloTarjetaGraf;
    private double precio;
    
    //Constructores
    public Ordenador(){
        cantidadRAM = 0;
        capacidadDD = 0;
        modeloProces = "";
        modeloTarjetaGraf = "";
        precio = 0;
    }
    public Ordenador(int cr, int cd, String mp, String mt, double p){
        cantidadRAM = cr;
        capacidadDD = cd;
        modeloProces = mp;
        modeloTarjetaGraf = mt;
        precio = p;
    }
    
    //Getters y Setters
    public int getCantidadRAM(){
        return cantidadRAM;
    }
    public int getCapacidadDD(){
        return capacidadDD;
    }
    public String getModeloProces(){
        return modeloProces;
    }
    public String getModeloTarjetaGraf(){
        return modeloTarjetaGraf;
    }
    public double getPrecio(){
        return precio;
    }
    
    public void setCantidadRAM(int cr){
        cantidadRAM = cr;
    }
    public void setCapacidadDD(int cd){
        capacidadDD = cd;
    }
    public void setModeloProces(String mp){
        modeloProces = mp;
    }
    public void setModeloTarjetaGraf(String mt){
        modeloTarjetaGraf = mt;
    }
    public void setPrecio(double p){
        precio = p;
    }
    
    //Mostrar y toString
    public void mostrarOrdenar(){
        System.out.println("Cantidad de RAM: " + cantidadRAM);
        System.out.println("Capacidad del disco duro: " + capacidadDD);
        System.out.println("Modelo del procesador: " + modeloProces);
        System.out.println("Modelo de la tarjeta gráfica: " + modeloTarjetaGraf);
        System.out.println("Precio: " + precio);
    }
    
    @Override
    public String toString(){
        return "Cantidad de RAM: " + cantidadRAM + ", capacidad del disco duro: " + capacidadDD + ", modelo del procesador: " + modeloProces + ", modelo de la tarjeta gráfica: " + modeloTarjetaGraf + " y precio: " + precio;
    }
}
