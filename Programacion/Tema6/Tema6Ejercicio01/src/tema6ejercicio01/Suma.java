package tema6ejercicio01;

public class Suma extends Calculadora{
    //Atributos
    private int sumando;
    
    //Constructores
    public Suma(){
        super();
        sumando = 0;
    }
    public Suma(int n, int s) {
        super(n);
        sumando = s;
    }
    
    //Getters y Setters
    public int getSumando() {
        return sumando;
    }

    public void setSumando(int s) {
        sumando = s;
    }
    
    //Otros metodos
    @Override
    public void realizarOperacion(){
        System.out.println("La suma de " + getNum() + " + " + sumando + " es igual a: " + (getNum() + sumando));
    }
    
    //Mostrar y toString
    public void mostrarSuma(){
        super.mostrarCalculadora();
        System.out.println("Sumando = " + sumando);
    }

    @Override
    public String toString() {
        return super.toString() + ", sumando = " + sumando;
    }
    
}
