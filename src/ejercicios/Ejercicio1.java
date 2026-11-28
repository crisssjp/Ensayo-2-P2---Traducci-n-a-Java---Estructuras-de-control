package ejercicios;

/**
 *
 * @author Cristhian Palma
 *
 */
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombre, carrera;
        int edad;
        double estatura;
        System.out.println("Ingrese su Nombre, edad, carrera y estatura:");
        System.out.println("Nombre:");
        nombre = sc.nextLine();
        System.out.println("Edad:");
        edad = sc.nextInt();
        System.out.println("Carrera:");
        carrera = sc.nextLine();
        sc.nextLine();
        System.out.println("Estatura:");
        estatura = sc.nextDouble();
        System.out.println("Te llamas " + nombre);
        System.out.println("Tienes " + edad + " years old");
        System.out.println("Estas en la carrera de " + carrera);
        System.out.println("Tu estatura es de: " + estatura + " m");

    }

}
