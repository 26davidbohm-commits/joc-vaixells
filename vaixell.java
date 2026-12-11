import java.util.Scanner;

public class vaixell {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Benvingut al joc dels vaixells!");
        System.out.println("   A  B  C  D");
        System.out.println("1  *  *  *  *");
        System.out.println("2  *  *  *  *");
        System.out.println("3  *  *  *  *");
        System.out.println("4  *  *  *  *");

        System.out.println("Introdueix coordenades lletra/numero: ");
        String coordenades = sc.nextLine().trim().toUpperCase();

        if (coordenades.length() == 2) {
            char lletra = coordenades.charAt(0);
            char numero = coordenades.charAt(1);

            if (lletra >= 'A' && lletra <= 'D' && numero >= '1' && numero <= '4') {
                System.out.println("Coordenades vàlides: " + coordenades);

                if (coordenades.equals("A1")) {
                    System.out.println(coordenades + " Has encertat!");
                } else {
                    System.out.println(coordenades + " Aigua!");
                }

            } else {
                System.out.println("Coordenades no vàlides");
            }
        } else {
            System.out.println("Coordenades no vàlides");
        }

        sc.close();
    }
}
