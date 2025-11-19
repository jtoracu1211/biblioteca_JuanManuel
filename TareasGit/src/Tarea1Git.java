import java.util.Scanner;

public class Tarea1Git {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Escribe un número: ");
        int num1 = teclado.nextInt();
        System.out.print("Escribe otro número: ");
        int num2 = teclado.nextInt();
        System.out.println(num1 + " + " + num2 + " = " + (num1+num2));
    }
}
