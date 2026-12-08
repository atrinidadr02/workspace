package tema5ejercicio12;

public class Triangulo {
    //Aributos
    private double cateto1;
    private double cateto2;
    
    //Constructores
    public Triangulo(){
        cateto1 = 0;
        cateto2 = 0;
    }
    public Triangulo(double c1, double c2) {
        cateto1 = c1;
        cateto2 = c2;
    }
    
    //Getters y Setters
    public double getCateto1() {
        return cateto1;
    }

    public double getCateto2() {
        return cateto2;
    }

    public void setCateto1(double c1) {
        cateto1 = c1;
    }
    public void setCateto2(double c2) {
        cateto2 = c2;
    }
    
    //Mostrar y toString
    public void mostrarTriangulo(){
        System.out.println("Cateto 1 = " + cateto1);
        System.out.println("Cateto 2 = " + cateto2);
    }

    @Override
    public String toString() {
        return "Triangulo: cateto 1 = " + cateto1 + ", cateto2 = " + cateto2;
    }
    
}
