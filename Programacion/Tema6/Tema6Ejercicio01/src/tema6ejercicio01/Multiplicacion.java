package tema6ejercicio01;

public class Multiplicacion extends Calculadora{
    //Atributos
    private int multiplicador;
    
    //Constructores
    public Multiplicacion(){
        super();
        multiplicador = 0;
    }
    public Multiplicacion(int n, int m) {
        super(n);
        multiplicador = m;
    }
    
    //Getters y Setters
    public int getMultiplicador() {
        return multiplicador;
    }

    public void setMultiplicador(int m) {
        multiplicador = m;
    }
    
    //Otros metodos
    @Override
    public void realizarOperacion(){
        System.out.println("La multiplicación de " + getNum() + " x " + multiplicador + " es igual a: " + (getNum() * multiplicador));
    }
    
    //Mostrar y toString
    public void mostrarSuma(){
        super.mostrarCalculadora();
        System.out.println("Multiplicador = " + multiplicador);
    }

    @Override
    public String toString() {
        return super.toString() + ", multiplicador = " + multiplicador;
    }
}
