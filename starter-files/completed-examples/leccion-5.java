public class Main {
    static double promedio(int a, int b) {
        return (a + b) / 2.0;
    }

    static void mostrar(String alias, double resultado) {
        System.out.println(alias + " | promedio " + resultado);
    }

    static boolean alcanza(double valor, double meta) {
        return valor >= meta;
    }

    public static void main(String[] args) {
        double valor = promedio(14, 17);
        mostrar("Sol", valor);
        mostrar("Mar", promedio(12, 16));
        System.out.println("¿Llega a 15? " + alcanza(valor, 15));
    }
}
