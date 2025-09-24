package clases;

public class ComputadoraPortatil  extends ProductoElectrodomestico{
    private String marca;
    private int memoriaRAM;
    private int numeroSerie;

    public ComputadoraPortatil(String marca, int memoriaRAM, int numeroSerie){
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

    public void mostrarInformacion(){
        System.out.println(marca);
        System.out.println(memoriaRAM);
        System.out.println(numeroSerie);
    }
}