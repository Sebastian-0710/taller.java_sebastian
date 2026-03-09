import java.util.Scanner;
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int positivos = 0, negativos = 0, ceros = 0;
        int i = 1, numero;

        while (i <= 10) {
            System.out.println("Ingrese un numero: ");
            numero = leer.nextInt();

            if (numero > 0){
                positivos++;
            }
            else if (numero < 0){ 
                negativos++;
            }
            else{
                ceros++;
            }
            i++;

        }
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }
}
