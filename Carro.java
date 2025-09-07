public class Carro extends Vehiculo {
    private Integer numPuertas;


    public Carro (String marca, String modelo, Integer numPuertas){
        super(marca, modelo);
        this.numPuertas =numPuertas;
    }

    public Integer getNumpuertas(){
        return this.numPuertas;
    }

    public void mostrarInformacion(){
        System.out.println("ese es el numero de puertas: " + numPuertas);
    }
}
