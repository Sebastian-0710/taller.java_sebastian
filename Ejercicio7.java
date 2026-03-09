import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int num, mayor = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese numero: ");
            num = leer.nextInt();

            if (num > mayor)
                mayor = num;

            if (num < menor)
                menor = num;
        }

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }
}