package ejercicios;

/**
 *
 * @author Cristhian Palma
 */
import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, i;
        System.out.println("Ingrese un numero entero:");
        num = sc.nextInt();
        for (i = 1; i <= 12; i++) {
            System.out.println(num + " x " + i + ": " + (num * i));
        }
    }

}
