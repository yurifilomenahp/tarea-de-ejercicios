public class ejercicio01 {
    public static void main(String[] args) {

        boolean tieneEntrada = true;
        int edad = 15;

        if (tieneEntrada) {

            if (edad >= 18) {
                System.out.println("Puede entrar a cualquier película");
            } else {
                System.out.println("Solo puede entrar a películas familiares");
            }

        } else {
            System.out.println("No puede ingresar al cine");
        }

    }
}