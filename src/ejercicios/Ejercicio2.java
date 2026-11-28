package ejercicios;

/**
 *
 * @author Cristhian Palma
 */
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1, num2;
        int suma, resta, residuo, multiplicacion;
        double division;
        System.out.println("Ingrese dos numero enteros para realizar las operaciones:");
        System.out.println("Primer número entero:");
        num1 = sc.nextInt();
        System.out.println("Segundo número entero:");
        num2 = sc.nextInt();
        System.out.println("Operaciones matemáticos:");
        System.out.println("Suma:");
        suma = num1 + num2;
        System.out.println(num1 + " + " + num2 + ": " + suma);
        System.out.println("Resta:");
        resta = num1 - num2;
        System.out.println(num1 + " - " + num2 + ": " + resta);
        multiplicacion = num1 * num2;
        System.out.println(num1 + " x " + num2 + ": " + multiplicacion);
        division = (double) num1 / num2;
        System.out.println(num1 + " / " + num2 + ": " + division);
        residuo = num1 % num2;
        System.out.println(num1 + " MOD " + num2 + ": " + residuo);
    }
}
