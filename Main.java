import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese marca del vehículo: ");
        String marcaVeh = sc.nextLine();
        System.out.print("Ingrese modelo del vehículo: ");
        String modeloVeh = sc.nextLine();
        Vehiculo vehiculo = new Vehiculo(marcaVeh, modeloVeh);

        System.out.print("Ingrese marca de la moto: ");
        String marcaMoto = sc.nextLine();
        System.out.print("Ingrese modelo de la moto: ");
        String modeloMoto = sc.nextLine();
        System.out.print("Ingrese cilindraje de la moto: ");
        Integer cilindraje = sc.nextInt();
        sc.nextLine();
        Moto moto = new Moto(marcaMoto, modeloMoto, cilindraje);

        System.out.print("Ingrese marca del carro: ");
        String marcaCarro = sc.nextLine();
        System.out.print("Ingrese modelo del carro: ");
        String modeloCarro = sc.nextLine();
        System.out.print("Ingrese número de puertas: ");
        Integer numPuertas = sc.nextInt();
        Carro carro = new Carro(marcaCarro, modeloCarro, numPuertas);

        System.out.println("El vehículo es: " + marcaVeh + " modelo: " + modeloVeh);
        System.out.println("La moto es: " + marcaMoto + " modelo: " + modeloMoto + " cilindraje: " + cilindraje);
        System.out.println("El carro es: " + marcaCarro + " modelo: " + modeloCarro + " número de puertas: " + numPuertas);

        sc.close();
    }
}
