import java.util.Scanner;
public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double nota = 0, suma = 0;
        double acumulador = 0;
        for (int i = 1; i <= 5; i++){
            System.out.println("ingrese la nota "+ i + ": ");
            nota = leer.nextDouble();
            suma += nota;
        }
        acumulador = suma / 5;
        System.out.println("El promedio del estudiante es : " + acumulador);
        if (nota >= 4.5 && nota <= 5) {
            System.out.println("excelente");
        }
        else if (nota >= 4 && nota <= 4.4) {
            System.out.println("Sobresaliente");
        }
        else if (nota >= 3 && nota <= 3.9) {
            System.out.println("Aprobado");
        }
        else if (nota >= 0 && nota <= 2.9) {
            System.out.println("Reprobado");
        }
        else {
            System.out.println("La nota no es valida, debe de estar en un promedio entre 0 a 5");
        }
    }
}
