package ejercicios;

/**
 *
 * @author Cristhian Palma
 */
import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num, mayor, menor;
        int i;
        System.out.println("Ingrese un numero:");
        num = sc.nextDouble();
        mayor = num;
        menor = num;
        for (i = 1; i <= 9; i++) {
            System.out.println("Ingrese otro numero:");
            num = sc.nextDouble();
            if (num > mayor) {
                mayor = num;
            }
            if (num < menor) {
                menor = num;
            }
        }
        System.out.println("Numero mayor:");
        System.out.println(mayor);
        System.out.println("Numero menor:");
        System.out.println(menor);
    }

}
