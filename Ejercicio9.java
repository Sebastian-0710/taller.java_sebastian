import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int niños = 0, adolescentes = 0, adultos = 0, mayores = 0;

        for (int i = 1; i <= 8; i++) {
            System.out.print("Ingrese la edad: ");
            int edad = leer.nextInt();

            if (edad <= 12){
                niños++;
            }
            else if (edad <= 17){
                adolescentes++;
            }
            else if (edad <= 59){
                adultos++;
            }
            else{
                mayores++;
            }
        }
        System.out.println("Niños: " + niños);
        System.out.println("Adolescentes: " + adolescentes);
        System.out.println("Adultos: " + adultos);
        System.out.println("Adultos mayores: " + mayores);
    }
}