public class Main {
    public static void main(String[] args) {
        int suma = 0;
        for (int i = 1; i <= 4; i++) {
            suma = suma + i;
            System.out.println("Vuelta " + i + " | suma " + suma);
        }
        int quedan = 3;
        while (quedan > 0) {
            System.out.println("Quedan " + quedan);
            quedan--;
        }
        System.out.println("Fin");
    }
}
