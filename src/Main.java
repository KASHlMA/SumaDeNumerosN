public class Main {

    public static int suma(int n) {
        if (n == 0) {
            return 0;
        }
        return n + suma(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        int resultado = suma(n);
        System.out.println("La suma de los primeros " + n + " numeros naturales es: " + resultado);
    }
}
