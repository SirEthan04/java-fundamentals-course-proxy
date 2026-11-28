import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Escribe un alias:");
        String alias = teclado.nextLine().trim();
        System.out.println("Escribe una nota entera de 0 a 20:");
        if (!teclado.hasNextInt()) {
            System.out.println("Se esperaba un entero");
            return;
        }
        int nota = teclado.nextInt();
        if (alias.isEmpty() || nota < 0 || nota > 20) {
            System.out.println("Revisa el alias y la nota");
            return;
        }
        System.out.println(alias + " | nota " + nota);
    }
}
