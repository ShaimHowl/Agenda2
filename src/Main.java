import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] ids = new int[50];
        String[] noms = new String[50];
        int contador = 0;
        int ultimId = 0;
        int numero = 0;

        while (numero != 5) {
            System.out.println("Benvingut a la meva agenda");
            System.out.println("1. Crear nou contacte");
            System.out.println("2. Cercar contacte");
            System.out.println("3. Actualitzar contacte");
            System.out.println("4. Eliminar contacte");
            System.out.println("5. Sortir");

            numero = sc.nextInt();
            sc.nextLine();

            switch (numero) {
                case 1 -> {
                    if (contador < noms.length) {
                        System.out.print("Nom: ");
                        String nom = sc.nextLine();

                        ultimId++;
                        ids[contador] = ultimId;
                        noms[contador] = nom;

                        System.out.println(ids[contador] + " - " + noms[contador]);
                        contador++;
                    }
                }
                case 2 -> {
                    System.out.println("a. Mostrar tots els contactes");
                    System.out.println("b. Mostrar un contacte");
                    String op = sc.nextLine();

                    if (op.equals("a")) {
                        for (int i = 0; i < contador; i++) {
                            if (noms[i] != null) {
                                System.out.println(ids[i] + " - " + noms[i]);
                            }
                        }
                    } else if (op.equals("b")) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        int idx = -1;
                        for (int i = 0; i < contador; i++) {
                            if (noms[i] != null && ids[i] == id) {
                                idx = i;
                                break;
                            }
                        }

                        if (idx != -1) {
                            System.out.println(ids[idx] + " - " + noms[idx]);
                        } else {
                            System.out.println("No existeix cap contacte amb aquest ID.");
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Has escollit l'opció que permet actualitzar un contacte.");
                }
                case 4 -> {
                    System.out.println("Has escollit l'opció que permet eliminar un contacte.");
                }
                case 5 -> {
                    System.out.println("Has escollit l'opció de sortir de l'agenda.");
                }
                default -> {
                    System.out.println("Opció no vàlida. Torna-ho a provar.");
                }
            }
        }
    }
}