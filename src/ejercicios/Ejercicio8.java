package ejercicios;

/**
 *
 * @author Cristhian Palma
 */
import java.util.Scanner;

public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contra;
        do {
            System.out.println("Ingrese la contraseña:");
            contra = sc.nextLine();
        } while (!contra.equals("java2026"));
        System.out.println("Acceso concedido.");
    }

}
