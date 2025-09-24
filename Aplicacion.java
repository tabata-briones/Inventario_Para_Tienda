import clases.ProductoElectrodomestico;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        ProductoElectrodomestico Televisor1 = new ProductoElectrodomestico("Televisor Samsung", 350.990, 3);
        ProductoElectrodomestico ComputadoraPortatil1 = new ProductoElectrodomestico("Computadora Samsung", 560.980, 2);
        ProductoElectrodomestico Televisor2 = new ProductoElectrodomestico("Televisor LG", 249.990, 5);
        ProductoElectrodomestico ComputadoraPortatil2 = new ProductoElectrodomestico("Computadora mac", 89.980,4);

        tienda.agregarProducto(ComputadoraPortatil1);
        tienda.agregarProducto(ComputadoraPortatil2);
        tienda.agregarProducto(Televisor1);
        tienda.agregarProducto(Televisor2);

        System.out.println("inventario inicial");
        tienda.mostrarProductos();

        tienda.venderProducto("Computadora Samsung");
        tienda.venderProducto("Televisor LG");

        System.out.println("Inventario después de venta");
        tienda.mostrarProductos();
    }
}