import java.util.Scanner;

public class WhileHechizo {
    int rangoI;
    int rangoF;
    int incremento;

    public WhileHechizo(int n, int fi, int inc){
        this.rangoI = n;
        this.rangoF = fi;
        this.incremento = inc;
    }

    public void whileHechizo() {
        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("========== WHILE HECHIZO ========= ");
            System.out.println("1. Contar hacia arriba");
            System.out.println("2. Contar hacia abajo");
            System.out.println("3. Mostrar multiplos de tres");
            System.out.println("4. Suma acumulada");
            System.out.println("5. Salir");
            System.out.println("Elija una opcion");
            opcion = teclado.nextInt();

            int i;
            switch (opcion) {
                case 1:
                    System.out.println("Contar hacia arriba");
                    i = rangoI;
                    while(i <= rangoF) {
                        System.out.println(i);
                        i += incremento;
                    }
                    break;
                case 2:
                    System.out.println("Contar hacia abajo");
                    i = rangoF;
                    while (i >= rangoI) {
                        System.out.println(i);
                        i -= incremento;
                    }
                    break;

                case 3:
                    System.out.println("Multiplos de tres");
                    i = rangoI;
                    while (i <= rangoF) {
                        if (i % 3 == 0)
                            System.out.println(i);
                        i += incremento;
                    }
                    break;

                case 4:
                    System.out.println("Suma acumulada");
                    int suma = 0;
                    i = rangoI;
                    while (i <= rangoF) {
                        suma += i;
                        System.out.println("Suma hasta " + i + " = " + suma);
                        i += incremento;

                    }
                    System.out.println("Suma total = " + suma);
                    break;

                case 5:
                    System.out.println("Saliendo del while....");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion!=5);
}
}
