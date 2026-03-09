import java.util.Scanner;
public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int opcion;
        double a, b;

        do{
            System.out.println("1: Suma");
            System.out.println("2: Resta");
            System.out.println("3: Multiplicacion");
            System.out.println("4: Divicion");
            System.out.println("5: Salir");

            System.out.println("Elija una opcion de forma numerica");
            opcion = leer.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.println("Ingrese el numero 1 : ");
                a = leer.nextInt();
                System.out.println("Ingrese el numero 2 : ");
                b = leer.nextInt();

                switch (opcion) {
                case 1:
                     System.out.println("Resultado: " + (a+b));
                      break;
                case 2:
                     System.out.println("Resultado: " + (a-b));
                     break;
                case 3:
                     System.out.println("Resultado: " + (a*b));
                     break;
                case 4:
                     System.out.println("Resultado: " + (a/b));
                     break;
                }
            }
        } while (opcion != 5);
    }
}
