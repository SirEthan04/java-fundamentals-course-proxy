public class Main {
    public static void main(String[] args) {
        int nota = 11;
        if (nota < 0 || nota > 20) {
            System.out.println("Fuera de rango");
        } else if (nota >= 11) {
            System.out.println("Objetivo alcanzado");
        } else {
            System.out.println("Sigue practicando");
        }
    }
}
