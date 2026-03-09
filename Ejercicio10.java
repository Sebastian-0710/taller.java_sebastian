import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int secreto = 25;
        int numero;
        int intentos = 0;

        do {
            System.out.print("Adivine el numero (1-50): ");
            numero = leer.nextInt();
            intentos++;

            if (numero > secreto)
                System.out.println("El numero es menor");
            else if (numero < secreto)
                System.out.println("El numero es mayor");

        } while (numero != secreto);

        System.out.println("Correcto! Intentos: " + intentos);
    }
}