import java.util.ArrayList;

public class Compra {

  private String nombreCliente;
  private ArrayList<Producto> productos;

  public Compra(String nombreCliente) {
    this.nombreCliente = nombreCliente;
    productos = new ArrayList<>();
  }
  public void agregarProductos(Producto producto){
    productos.add(producto);
  }

  public void mostrarCompra() {
    System.out.println("Nombre Cliente:" + nombreCliente);
    for (int i = 0; i < productos.size(); i++) {
      productos.get(i).mostrarInfo();
    }

  }

  //Metodo calcularTotal
  public double calcularTotal(){
    double total= 0;
    for(int i = 0; i < productos.size(); i++){
      total = total + productos.get(i).getPrecio();
    }
    return total;
  }
}