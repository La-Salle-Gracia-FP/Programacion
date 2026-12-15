import java.util.Scanner;


void main() {
    Scanner input = new Scanner(System.in);
    int opcion = 0;
    int subopcion = 0;
    int subsubopcion = 0;
    int maxSub = 0;
    String respuesta = "no";

    while (opcion < 1 || opcion > 2) {
        System.out.println("Menú: ");
        System.out.println("1.Cautividad");
        System.out.println("2.Llibertad");
        opcion = input.nextInt();
    }

    if (opcion == 1) {
        maxSub = 2;
    } else if (opcion == 2) {
        maxSub = 5;
    }
    while (subopcion < 1 || subopcion > maxSub) {
        if (opcion == 1) {
            System.out.println("1.Pais");
            System.out.println("2.Nom");
            System.out.println("3.Recent nascuts");
        } else if (opcion == 2) {
            System.out.println("1.Menjar");
            System.out.println("2.Areeas on habiten");
            System.out.println("3.Comportament");
            System.out.println("4.Perills a la seva supervivencia");
            System.out.println("5.Test");
        }
        subopcion = input.nextInt();
    }
}