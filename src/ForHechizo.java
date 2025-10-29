
import java.util.Scanner;

public class ForHechizo {

    int rangoI;
    int rangoF;
    int incremento;

    public ForHechizo(int n, int fi, int inc) {
        rangoI = n;
        rangoF = fi;
        incremento = inc;
    }

    public void forHechizo() {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("------- FOR HECHIZO ------- ");
            System.out.println("1. Contar hacia arriba");
            System.out.println("2. Contar hacia abajo");
            System.out.println("3. Mostrar numeros pares");
            System.out.println("4. Suma acumulada");
            System.out.println("5. Salir");
            System.out.println("Elija una opcion");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Contar hacia arriba");
                    for (int i = rangoI; i <= rangoF; i += incremento) {
                        System.out.println(i);

                    }
                    break;

                case 2:
                    System.out.println("Contar hacia abajo");
                    for (int i = rangoF; i >= rangoI; i -= incremento) {
                        System.out.println(i);
                    }
                    break;

                case 3:
                    System.out.println("Numeros pares");
                    for (int i = rangoI; i <= rangoF; i += incremento) {

                        if (i % 2 == 0)
                            System.out.println(i);
                    }
                    break;
                case 4:
                    System.out.println("Suma acumulada");
                    int suma = 0;
                    for (int i = rangoI; i <= rangoF; i += incremento) {
                        suma += i;
                        System.out.println("Suma hasta " + i + " = " + suma);

                    }
                    System.out.println("La suma total es:  " + suma);
                    break;

                case 5:
                    System.out.println("Saliendo....");
                    break;
                default:
                    System.out.println("Opcion invalida");


            }

        } while (opcion !=5);
    }
}