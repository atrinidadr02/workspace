package tema6ejercicio03;

public abstract class FiguraGeometrica {
    //Atributos
    private String color;
    
    //Constructores
    public FiguraGeometrica(){
        color = "";
    }
    public FiguraGeometrica(String c) {
        color = c;
    }
    
    //Getters y Setters
    public String getColor() {
        return color;
    }
    public void setColor(String c) {
        color = c;
    }
    
    //Otros metodos
    public abstract double calcularArea();
    public abstract double calcularPerimetro();
    
    //Mostrar y toString
    public void mostrarFigura(){
        System.out.println("Color: " + color);
    }
    @Override
    public String toString() {
        return "FiguraGeometrica: color = " + color;
    }
    
}
