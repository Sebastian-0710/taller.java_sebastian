import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double saldo = 1000000;
        int opcion;

        do {
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");

            opcion = leer.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: " + saldo);
                    break;

                case 2:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = leer.nextDouble();
                    if (retiro <= saldo) {
                        saldo -= retiro;
                    } else {
                        System.out.println("Saldo insuficiente");
                    }
                    break;

                case 3:
                    System.out.print("Cantidad a depositar: ");
                    double deposito = leer.nextDouble();
                    saldo += deposito;
                    break;
            }
        } 
        while (opcion != 4);
    }
}
