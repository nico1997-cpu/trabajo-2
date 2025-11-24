import java.util.Scanner;
public class decicion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        do {
            System.out.print("descoge el numero ganador\n");
            System.out.print("Ingrese un número de 1 a 20 :");
            numero = sc.nextInt();
        } while (numero != 11);

        System.out.println("Número ganador: " + numero);
    }
}