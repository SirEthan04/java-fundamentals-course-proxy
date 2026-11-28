import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Estudiante[] grupo = {
            new Estudiante("Sol", 14),
            new Estudiante("Mar", 17),
            new Estudiante("Luz", 12)
        };
        for (int i = 0; i < grupo.length; i++) {
            System.out.println((i + 1) + ". " + grupo[i].getAlias()
                    + " | nota " + grupo[i].getNota());
        }
        System.out.println("Escribe el número de ficha y la nueva nota:");
        Scanner teclado = new Scanner(System.in);
        if (!teclado.hasNextInt()) {
            System.out.println("Ficha inválida");
            return;
        }
        int opcion = teclado.nextInt();
        if (opcion < 1 || opcion > grupo.length) {
            System.out.println("Ficha inválida");
            return;
        }
        if (!teclado.hasNextInt()) {
            System.out.println("Se esperaba una nota entera");
            return;
        }
        Estudiante elegido = grupo[opcion - 1];
        if (!elegido.setNota(teclado.nextInt())) {
            System.out.println("Nota rechazada. Se conserva " + elegido.getNota());
            return;
        }
        System.out.println("Actualizada: " + elegido.getAlias() + " | " + elegido.getNota());
        int total = 0;
        for (Estudiante persona : grupo) {
            total += persona.getNota();
        }
        System.out.println("Promedio del grupo: " + (double) total / grupo.length);
    }
}

class Estudiante {
    private String alias;
    private int nota;

    Estudiante(String alias, int notaInicial) {
        this.alias = alias;
        if (!setNota(notaInicial)) {
            throw new IllegalArgumentException("Nota inicial fuera de rango");
        }
    }

    String getAlias() {
        return alias;
    }

    int getNota() {
        return nota;
    }

    boolean setNota(int nuevaNota) {
        if (nuevaNota < 0 || nuevaNota > 20) {
            return false;
        }
        nota = nuevaNota;
        return true;
    }
}
