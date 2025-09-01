import clases.Algoritmos;

public class Main {
    public static void main (String args []) {
        System.out.println("2 es par? " + Algoritmos.esPar(2));
        System.out.println("3 es par? " + Algoritmos.esPar(3));
        System.out.println("5 es primo? " + Algoritmos.esPrimo(5));
        System.out.println("7 es primo? " + Algoritmos.esPrimo(7));
        System.out.println("4 es primo? " + Algoritmos.esPrimo(4));
        System.out.println("azucaar al reves: " + Algoritmos.stringEnReversa("azucar"));
        System.out.println("roedor al reves: " + Algoritmos.stringEnReversa("roedor"));
        System.out.println("es reconocer palindromo? " + Algoritmos.esPalindromo("reconocer"));
        System.out.println("es javascript palindromo? " + Algoritmos.esPalindromo("javascript"));
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
