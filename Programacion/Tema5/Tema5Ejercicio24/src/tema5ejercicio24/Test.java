package tema5ejercicio24;

public class Test {

    public static void main(String[] args) {
        ProductosFrescos productoFresco = new ProductosFrescos("12-12-2026", 3123, "2-12-2026", "España");
        ProductosRefrigerados productoRefrigerado = new ProductosRefrigerados("26-12-2026", 1111, 5555);//Creamos dos de los objetos de forma parametrizada
        ProductosCongelados productoCongelado = new ProductosCongelados();//Creamos uno de ellos por defecto
        
        productoCongelado.setFechaCaducidad("1-3-2027");
        productoCongelado.setNumeroLote(3333);
        productoCongelado.setTemperatura(-12);//le damos valores al objeto por defecto
        
        System.out.println("-- PRODUCTO FRESCO --");
        productoFresco.mostrarProductosFrescos();
        System.out.println("");
        System.out.println("-- PRODUCTO REFRIGERADO --");
        productoRefrigerado.mostrarProductosRefrigerados();
        System.out.println("");
        System.out.println("-- PRODUCTO CONGELADO --");
        System.out.println(productoCongelado.toString());//Mostramos los resultados
    }
    
}
