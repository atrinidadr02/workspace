package tema6ejercicio03;

public class Cuadrado extends FiguraGeometrica{
    //Atributos
    private double lado;
    
    //Constructores
    public Cuadrado(){
        lado = 0;
    }
    public Cuadrado(double l) {
        lado = l;
    }
    
    //Getters y Setters
    public double getLado() {
        return lado;
    }
    public void setLado(double l) {
        lado = l;
    }
    
    //Otros metodos
    @Override
    public double calcularArea(){
        return lado*lado;
    }
    @Override
    public double calcularPerimetro(){
        return lado*4;
    }
    
    //Mostrar y toString
    public void mostrarCuadrado(){
        super.mostrarFigura();
        System.out.println("Tamaño del lado: " + lado);
    }
    @Override
    public String toString() {
        return super.toString() + ", cuadrado: lado=" + lado;
    }
    
    
}
