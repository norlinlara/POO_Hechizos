import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ForHechizo fh = new ForHechizo(1, 10, 1);
        WhileHechizo wh = new WhileHechizo(1, 10, 1);

        int opcion;
        do {
            System.out.println("====== MENU PRINCIPAL ======");
            System.out.println("1. Ejecutar for hechizo");
            System.out.println("2. Ejecutar while hechizo");
            System.out.println("3. Salir");
            System.out.println("Selecciona una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    fh.forHechizo();
                    break;
                case 2:
                    wh.whileHechizo();
                    break;
                case 3:
                    System.out.println("Saliendo.....");
                default:
                    System.out.println("Opcion invalida");

            }

        } while (opcion != 3);
        teclado.close();
}
}