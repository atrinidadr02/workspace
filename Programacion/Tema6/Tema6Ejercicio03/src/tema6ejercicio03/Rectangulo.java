package tema6ejercicio03;

public class Rectangulo {
    //Atributos
    private double base;
    private double altura;
    
    //Constructores
    public Rectangulo(){
        base = 0;
        altura = 0;
    }
    public Rectangulo(double b, double a) {
        base = b;
        altura = a;
    }
    
    //Getters y Setters

    public double getBase() {
        return base;
    }
    public void setBase(double b) {
        base = b;
    }

    public double getAltura() {
        return altura;
    }
    public void setAltura(double a) {
        altura = a;
    }
    
    
}
