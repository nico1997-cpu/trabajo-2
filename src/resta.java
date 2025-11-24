import java.util.Scanner;
public class resta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = -1;
        int resta = 0;
        while (numero != 0) {
            System.out.print("ingrese el numero para para restar):\n");
            System.out.print("Ingrese un número (0 si desea el resultado): ");
            numero = sc.nextInt();
            resta -= numero;
        }
        System.out.println("La suma total es: " + resta);
    }
}