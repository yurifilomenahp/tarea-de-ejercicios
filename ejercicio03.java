import java.util.Scanner;

public class ejercicio03 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Tiene entrada? (true/false): ");
        boolean tieneEntrada = sc.nextBoolean();

        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();

        System.out.print("¿Tiene entrada VIP? (true/false): ");
        boolean entradaVIP = sc.nextBoolean();

        System.out.print("¿Está acompañado por un adulto? (true/false): ");
        boolean acompanadoAdulto = sc.nextBoolean();

        if (tieneEntrada) {

            if (edad >= 18) {

                if (entradaVIP) {
                    System.out.println("Ingreso a zona VIP");
                } else {
                    System.out.println("Ingreso a zona general");
                }

            } else {

                if (acompanadoAdulto) {
                    System.out.println("Ingreso permitido con acompañante");
                } else {
                    System.out.println("No puede ingresar solo");
                }

            }

        } else {
            System.out.println("No puede ingresar al concierto");
        }

        sc.close();
    }
}