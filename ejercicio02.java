public class ejercicio02 {
    public static void main(String[] args) {

        double compra = 150;
        boolean tieneMembresia = true;

        if (compra > 100) {

            if (tieneMembresia) {
                System.out.println("Descuento del 20%");
            } else {
                System.out.println("Descuento del 10%");
            }

        } else {
            System.out.println("No aplica descuento");
        }

    }
}