import java.util.Scanner;
public class sumar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        String respuesta;
        do {
            System.out.print("Ingrese un número: ");
            int num = sc.nextInt();
            suma += num;
            System.out.print("¿Desea ingresar otro número? (si/no):");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
        System.out.println("La suma total es: " + suma);
    }
}