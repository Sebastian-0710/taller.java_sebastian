import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        String clave = "java123";
        int intentos = 0;

        while (intentos < 3) {
            System.out.print("Ingrese contraseña: ");
            String ingreso = leer.nextLine();

            if (ingreso.equals(clave)) {
                System.out.println("Acceso concedido");
                break;
            } else {
                intentos++;
                System.out.println("Incorrecta");
            }
        }

        if (intentos == 3) {
            System.out.println("Cuenta bloqueada");
        }
    }
}