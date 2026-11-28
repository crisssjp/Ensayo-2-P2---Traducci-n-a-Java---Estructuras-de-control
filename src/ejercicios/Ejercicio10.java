package ejercicios;

/**
 *
 * @author Cristhian Palma
 */
import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, suma, i;
        double prom;
        suma = 0;
        for (i = 0; i <= 9; i++) {
            System.out.println("Ingrese un numero entero:");
            num = sc.nextInt();
            suma = suma + num;
        }
        prom = (double) suma / 10.0;
        System.out.println("La suma de los numeros enteros:");
        System.out.println(suma);
        System.out.println("El promedio:");
        System.out.println(prom);
    }

}
