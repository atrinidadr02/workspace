package tema5ejercicio25;

public class Portatil extends Ordenador{
    //Atributos
    private int tamanioPantalla;
    private String marca;
    private double peso;
    
    //Constructores
    public Portatil(){
        super();
        tamanioPantalla = 0;
        marca = "";
        peso = 0;
    }
    public Portatil(int cr, int cd, String mp, String mt, double p, int tp, String m, double pe){
        super(cr, cd, mp, mt, p);
        tamanioPantalla = tp;
        marca = m;
        peso = pe;
    }
    
    //Getters y Setters
    public int getTamañoPantalla(){
        return tamanioPantalla;
    }
    public String getMarca(){
        return marca;
    }
    public double getPeso(){
        return peso;
    }
    
    public void setTamañoPantalla(int tp){
        tamanioPantalla = tp;
    }
    public void setMarca(String m){
        marca = m;
    }
    public void setPeso(double pe){
        peso = pe;
    }
    
    //Mostrar y toString
    public void mostrarPortatil(){
        super.mostrarOrdenar();
        System.out.println("Tamaño de la pantalla: " + tamanioPantalla);
        System.out.println("Marca: " + marca);
        System.out.println("Peso: " + peso);
    }
    
    @Override
    public String toString(){
        return super.toString() + ", tamaño de la pantalla: " + tamanioPantalla + ", marca: " + marca + ", peso: " + peso;
    }
}
