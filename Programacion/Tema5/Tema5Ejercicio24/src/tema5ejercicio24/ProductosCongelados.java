package tema5ejercicio24;

public class ProductosCongelados extends Productos{
    //Atributos
    private int temperatura;
    
    //Constructores
    public ProductosCongelados(){
        super();
        temperatura = 0;
    }
    public ProductosCongelados(String f, int n, int t){
        super(f, n);
        temperatura = t;
    }
    
    //Getters y Setters
    public int getTemperatura(){
        return temperatura;
    }

    public void setTemperatura(int t){
        temperatura = t;
    }
    
    //Mostrar y toStrinng
    public void mostrarProductosCongelados(){
        super.mostrarProductos();
        System.out.println("Temperatura recomendada: " + temperatura);
    }
    @Override
    public String toString(){
        return super.toString() + ", temperatura recomendada" + temperatura;
    }  
}
