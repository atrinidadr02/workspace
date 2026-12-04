package tema5ejercicio24;

public class ProductosFrescos extends Productos{
    //Atributos
    private String fechaEnvasado;
    private String paisOrigen;
    
    //Constructores
    public ProductosFrescos(){
        super();
        fechaEnvasado = "";
        paisOrigen = "";
    }
    public ProductosFrescos(String f, int n, String fe, String p){
        super(f, n);
        fechaEnvasado = fe;
        paisOrigen = p;
    }
    
    //Getters y Setters
    public String getFechaEnvasado(){
        return fechaEnvasado;
    }
    public String getPaisOrigen(){
        return paisOrigen;
    }
    
    public void setFechaEnvasado(String fe){
        fechaEnvasado = fe;
    }
    public void setPaisOrigen(String p){
        paisOrigen = p;
    }
    
    //Mostrar y toStrinng
    public void mostrarProductosFrescos(){
        super.mostrarProductos();
        System.out.println("Fecha de envasado: " + fechaEnvasado);
        System.out.println("Pais de origen: " + paisOrigen);
    }
    @Override
    public String toString(){
        return super.toString() + ", fecha de envasado" + fechaEnvasado + ", pais de origen: " + paisOrigen;
    }
}
        
    
    
