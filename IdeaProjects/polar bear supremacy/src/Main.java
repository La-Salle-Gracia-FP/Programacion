import java.util.Scanner;

/**
 * Programa de menús sobre animales (cautividad, libertad e información).
 * <p>
 * El usuario elige una opción del menú principal y después una subopción.
 * Si no escribe un número válido, el menú se vuelve a mostrar hasta que lo haga.
 * Si elige "Cautividad" y luego "Pais", se muestra un tercer nivel con la opción "zoo".
 *
 * @author Adrián Bellido, Josep Gonzalez
 * @version 1.0
 */

void main() {
    Scanner input = new Scanner(System.in);
    int opcion = 0;
    int subopcion = 0;
    int subsubopcion = 0;
    int maxSub = 0;

    while (opcion < 1 || opcion > 3) {
        System.out.println("Menú: ");
        System.out.println("1.Cautividad");
        System.out.println("2.Llibertad");
        System.out.println("3.Informació");
        opcion = input.nextInt();
    }

    if (opcion == 1) {
        maxSub = 3;
    } else if (opcion == 2) {
        maxSub = 1;
    } else {
        maxSub = 4;
    }
    while (subopcion < 1 || subopcion > maxSub) {
        if (opcion == 1) {
            System.out.println("1.Pais");
            System.out.println("2.Nom");
            System.out.println("3.Recent nascuts");
        } else if (opcion == 2) {
            System.out.println("1.Pais");
        } else if (opcion == 3) {
            System.out.println("1.Menjar");
            System.out.println("2.Areeas on habiten");
            System.out.println("3.Comportament");
            System.out.println("4.Perills a la seva supervivencia");
        }
        subopcion = input.nextInt();
    }
    if (opcion == 1 && subopcion == 1) {
        System.out.println("1.zoo");
        subsubopcion = input.nextInt();
    }
}

