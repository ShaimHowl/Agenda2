import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Benvingut a la meva agenda");
        System.out.println("1. Crear nou contacte");
        System.out.println("2. Cercar contacte");
        System.out.println("3. Actualitzar contacte");
        System.out.println("4. Eliminar contacte");
        System.out.println("5. Sortir");

        int numero = sc.nextInt();

        switch (numero) {
            case 1 -> {
                System.out.println("Has escollit l'opció que permet crear un nou contacte.");
            }
            case 2 -> {
                System.out.println("Has escollit l'opció que permet cercar un contacte existent.");
            }
            case 3 -> {
                System.out.println("Has escollit l'opció que permet actualitzar un contacte.");
            }
            case 4 -> {
                System.out.println("Has escollit l'opció que permet eliminar un contacte.");
            }
            default -> {
                System.out.println("Has escollit l'opció de sortir de l'agenda.");
            }
        }
    }
}
