package clases;

public class Televisor extends ProductoElectrodomestico {
    private double tamañoPantalla;
    private String resolucion;

    public Televisor(double tamañoPantalla, String resolucion){
        this.tamañoPantalla = tamañoPantalla;
        this.resolucion = resolucion;
    }

    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println(tamañoPantalla);
        System.out.println(resolucion);
    }
}