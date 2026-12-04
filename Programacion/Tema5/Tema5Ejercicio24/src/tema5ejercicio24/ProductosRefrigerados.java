package tema5ejercicio24;

public class ProductosRefrigerados extends Productos{
    //Atributos
    private int codigo;
    
    //Constructores
    public ProductosRefrigerados(){
        super();
        codigo = 0;
    }
    public ProductosRefrigerados(String f, int n, int c){
        super(f, n);
        codigo = c;
    }
    
    //Getters y Setters
    public int getCodigo(){
        return codigo;
    }

    public void setCodigo(int c){
        codigo = c;
    }
    
    //Mostrar y toStrinng
    public void mostrarProductosRefrigerados(){
        super.mostrarProductos();
        System.out.println("Código de supervisión alimentaria: " + codigo);
    }
    @Override
    public String toString(){
        return super.toString() + ", código de supervisión alimentaria" + codigo;
    }    
}
