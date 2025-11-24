import java.util.Scanner;
public class saludar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.print("1. Saludar\n");
            System.out.print("2. Despedir\n");
            System.out.print("3. Hasta pronto\n");
            System.out.print("4 Terminar el proceso\n");
            opcion = sc.nextInt();

            }
            while (opcion != 4) ;
            System.out.print("progrma terminado");
        }
    }