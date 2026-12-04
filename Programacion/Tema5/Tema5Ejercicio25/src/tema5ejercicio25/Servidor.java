package tema5ejercicio25;

public class Servidor extends Ordenador {
    //Atributos
    private int tamanioMonitor;
    private String modeloTeclado;
    private String modeloRaton;
    
    //Constructores
    public Servidor(){
        super();
        tamanioMonitor = 0;
        modeloTeclado = "";
        modeloRaton = "";
    }
    public Servidor(int cr, int cd, String mp, String mt, double p, int tm, String mte, String mr){
        super(cr, cd, mp, mt, p);
        tamanioMonitor = tm;
        modeloTeclado = mte;
        modeloRaton = mp;
    }
    
    //Getters y Setters
    public int getTamañoMonitor(){
        return tamanioMonitor;
    }
    public String getModeloTeclado(){
        return modeloTeclado;
    }
    public String getModeloRaton(){
        return modeloRaton;
    }
    
    public void setTamañoMonitor(int tm){
        tamanioMonitor = tm;
    }
    public void setModeloTeclado(String mte){
        modeloTeclado = mte;
    }
    public void setModeloRaton(String mr){
        modeloRaton = mr;
    }
    
    //Mostrar y toString
    public void mostrarServidor(){
        super.mostrarOrdenar();
        System.out.println("Tamaño del monitor: " + tamanioMonitor);
        System.out.println("Modelo del teclado: " + modeloTeclado);
        System.out.println("Modelo del ratón: " + modeloRaton);
    }
    
    @Override
    public String toString(){
        return super.toString() + ", tamaño del monitor: " + tamanioMonitor + ", modelo del teclado: " + modeloTeclado + ", modelo del ratón: " + modeloRaton;
    }
}
