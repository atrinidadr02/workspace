package tema6ejercicio01;

public class Potencia extends Calculadora{
    //Atributos
    private int exponente;
    
    //Constructores
    public Potencia(){
        super();
        exponente = 0;
    }
    public Potencia(int n, int e){
        super(n);
        exponente = e;
    }
    
    //Getters y Setters
    public int getPotencia() {
        return exponente;
    }

    public void setPotencia(int m) {
        exponente = m;
    }
    
    //Otros metodos
    @Override
    public void realizarOperacion(){
        System.out.println("La potencia de " + getNum() + " elevado a " + exponente + " es igual a: " + Math.pow(getNum(), exponente));
    }
    
    //Mostrar y toString
    public void mostrarSuma(){
        super.mostrarCalculadora();
        System.out.println("Exponente = " + exponente);
    }

    @Override
    public String toString() {
        return super.toString() + ", exponente = " + exponente;
    }
}
