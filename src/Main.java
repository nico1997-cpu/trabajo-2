import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.printf("* Bienvenido\n");
            Scanner sc = new Scanner(System.in);
            int numero;
        System.out.printf("* si ingresa un dato incorrecto seguira preguntando\n");
            do {
                System.out.print("* Ingrese un número positivo: ");
                numero = sc.nextInt();
            } while (numero < 0);
            System.out.println("Número aceptado: " + numero);
        }
    }

