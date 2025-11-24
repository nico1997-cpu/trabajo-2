import java.util.Scanner;

import java.util.Scanner;
public class opcines {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\nMENU");
            System.out.println("1. Carne");
            System.out.println("2. Pollo");
            System.out.println("3. Cerdo");
            System.out.println("4. Salir");
            System.out.print("Elija una opción:");
            opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println("en 10 minutos estara su carne");
            } else if (opcion == 2) {
                System.out.println("en 12 minutos estara su pollo");
            } else if (opcion == 3) {
                System.out.print("en 11 minutos estara su carne");
            }
        } while (opcion != 4);
        System.out.println("Programa finalizado.");
    }
}
