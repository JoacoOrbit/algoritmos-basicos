package clases;

public class Algoritmos {

    public static boolean esPar(int numero){
        if (numero % 2 == 0){
            return true;
        } else {
            return false;
        }
    }

// todo: arreglar
    public static boolean esPrimo(int numero){
        for (int i = numero; i>0; i--){
            if (numero % i == 0 && i != 1 && i!= numero){
                return false;
            }
        }
        return true;
    }

    public static String stringEnReversa(String palabra){
        String reversa;
        reversa = "";
        for (int i = palabra.length()-1; i>=0;i--){
            reversa += palabra.charAt(i);
        }
        return reversa;
    }
    
    public static boolean esPalindromo(String palabra){
        int start = 0;
        int end = palabra.length()-1;
        while (start<end) {
            if (palabra.charAt(start) == palabra.charAt(end)) {
                start++;
                end--;
            } else {
                return false;
            }
        }

        return true;

    }

    public static void secuenciaFizzBuzz(int numero){
        for (int i = 1; i <= numero; i++){
            if (i%3==0 && i%5==0){
                System.out.println("FizzBuzz");
            }
            else if (i%3==0){
                System.out.println("Fizz");
            } else if (i%5==0){
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }

}