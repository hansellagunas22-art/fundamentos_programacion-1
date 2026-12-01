import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        int[] datos = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("Original:  " + Arrays.toString(datos));

        voltear(datos);
        System.out.println("Invertido: " + Arrays.toString(datos));

        mostrarResultado(datos, 20);
        mostrarResultado(datos, 99);
    }


    static void voltear(int[] a) {
        for (int i = 0; i < a.length / 2; i++) {
            int j = a.length - 1 - i;
            int aux = a[i];
            a[i] = a[j];
            a[j] = aux;
        }
    }


    static int encontrar(int[] a, int valor) {
        int pos = -1;
        int i = 0;
        while (i < a.length && pos == -1) {
            if (a[i] == valor) {
                pos = i + 1;
            }
            i++;
        }
        return pos;
    }

    static void mostrarResultado(int[] a, int valor) {
        int pos = encontrar(a, valor);
        String mensaje = (pos == -1)
                ? "El " + valor + " no está en el arreglo (" + pos + ")"
                : "El " + valor + " quedó en la posición: " + pos;
        System.out.println(mensaje);
    }
}