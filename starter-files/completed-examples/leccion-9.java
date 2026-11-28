public class Main {
    public static void main(String[] args) {
        Estudiante sol = new Estudiante("Sol", 14);
        System.out.println("¿Acepta 25? " + sol.setNota(25));
        System.out.println("Nota actual: " + sol.getNota());
        System.out.println("¿Acepta 18? " + sol.setNota(18));
        System.out.println(sol.getAlias() + " | nota " + sol.getNota());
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
