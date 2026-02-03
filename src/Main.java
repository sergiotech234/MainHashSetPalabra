import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Teclado = new Scanner(System.in);
        HashSet<String> palabras = new HashSet<String>();

        System.out.println("Introduce una lista de palabras separadas: ");
        String palabrasString = Teclado.nextLine();

        String[] palabra = palabrasString.split("\\s+ ");

        for (String palabra1 : palabra) {
            palabras.add(palabra1);
        }
        System.out.println("Estas son las palabras unicas: ");
        for (String palabra2 : palabras) {
            System.out.println(palabra2);
        }
        Teclado.close();
    }
}