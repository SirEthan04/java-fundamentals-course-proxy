public class Main {
    public static void main(String[] args) {
        Estudiante sol = new Estudiante("Sol", 14);
        Estudiante mar = new Estudiante("Mar", 17);
        sol.nota = 16;
        sol.mostrarFicha();
        mar.mostrarFicha();
    }
}

class Estudiante {
    String alias;
    int nota;

    Estudiante(String alias, int nota) {
        this.alias = alias;
        this.nota = nota;
    }

    void mostrarFicha() {
        System.out.println(alias + " | nota " + nota);
    }
}
