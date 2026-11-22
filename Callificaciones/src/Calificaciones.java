import java.util.Scanner;

public class Calificaciones {

    static final int TOTAL_ALUMNOS = 10;
    static final int MINIMO_APROBATORIO = 70;
    static final Scanner teclado = new Scanner(System.in);


    public static int[] capturarCalificaciones() {
        int[] calificaciones = new int[TOTAL_ALUMNOS];

        for (int i = 0; i < calificaciones.length; i++) {
            int valor;
            do {
                System.out.print("Captura la calificación del alumno " + (i + 1) + ": ");
                String entrada = teclado.nextLine().trim();
                try {
                    valor = Integer.parseInt(entrada);
                } catch (NumberFormatException e) {
                    valor = -1;
                }
                if (valor < 0 || valor > 100) {
                    System.out.println("Calificación inválida. Debe ser un entero de 0 a 100.");
                }
            } while (valor < 0 || valor > 100);

            calificaciones[i] = valor;
        }
        return calificaciones;
    }


    public static void mostrarCalificaciones(int[] calificaciones) {
        System.out.println("\nCalificaciones capturadas:");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + calificaciones[i]);
        }
    }


    public static int contarAprobados(int[] calificaciones) {
        int aprobados = 0;
        for (int calificacion : calificaciones) {
            if (calificacion >= MINIMO_APROBATORIO) {
                aprobados++;
            }
        }
        return aprobados;
    }


    public static int contarReprobados(int[] calificaciones) {
        int reprobados = 0;
        for (int calificacion : calificaciones) {
            if (calificacion < MINIMO_APROBATORIO) {
                reprobados++;
            }
        }
        return reprobados;
    }


    public static void mostrarResultados(int aprobados, int reprobados) {
        System.out.println("\nAlumnos aprobados: " + aprobados);
        System.out.println("Alumnos reprobados: " + reprobados);
    }


    public static void main(String[] args) {
        int[] calificaciones = capturarCalificaciones();
        mostrarCalificaciones(calificaciones);
        int aprobados = contarAprobados(calificaciones);
        int reprobados = contarReprobados(calificaciones);
        mostrarResultados(aprobados, reprobados);
    }
}