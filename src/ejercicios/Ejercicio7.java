package ejercicios;

/**
 *
 * @author Cristhian Palma
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero, suma, contador;
        contador = 0;
        suma = 0;
        System.out.println("Ingrese numeros positivos:");
        numero = sc.nextInt();
        while (numero >= 0) {
            suma = suma + numero;
            contador = contador + 1;
            System.out.println("Ingrese otro numero positivo:");
            numero = sc.nextInt();
        }
        System.out.println("Cantidad de numeros ingresados:");
        System.out.println(contador);
        System.out.println("Suma total de los numeros ingresados:");
        System.out.println(suma);
    }

}
