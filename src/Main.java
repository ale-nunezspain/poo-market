import java.util.ArrayList;
public class Main { //Alejandro Nuñez 4to A
    public static void main(String[] args) {
        Producto p1 = new Producto("cargador", 5000, 30);
            Producto p2 = new Producto("lentejas", 3500, 7);
        Producto p3 = new Producto("pan", 2000, 40);

        Compra compra1 = new Compra("AlePro");

        compra1.agregarProductos(p1);
        compra1.agregarProductos(p2);

        compra1.mostrarCompra();
        System.out.println("Total a pagar" + compra1.calcularTotal());
    }
}