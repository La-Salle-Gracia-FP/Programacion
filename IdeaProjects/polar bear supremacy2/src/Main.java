import java.util.Scanner;
public static void main(String[] args) {
    Scanner llegir = new Scanner(System.in);
    String paisos = new String("Alemanya, França, Espanya, Portugal, Regne Unit, EEUU");
    String Zoos = new String("Zoo berlin, Tierpark berlin, Zoo paris, Zoo de cerza, Zoo barcelona, Zoo madrid, Zoo lisboa, Zoo londres, Yorkshire wildlife park, San diego Zoo, Bronx Zoo, Columbus Zoo and Aquarium, Brookfield Zoo, Toledo Zoo");
    System.out.println("1. Cautivitat");
    System.out.println("2. Llibertat");
    System.out.print("La teva opció: ");
    int opcion = llegir.nextInt();

    if (opcion == 1) {
        System.out.println("on vols anar");
        System.out.println("1. Pais");
        System.out.println("2. Nom de l'animal");
        System.out.println("3. animals recent nascut");
        System.out.print("La teva opció: ");

        if (opcion == 1) {
            opcion = llegir.nextInt();
            System.out.println("c");
            if (opcion == 2) {
                opcion = llegir.nextInt();
                System.out.println("b");
            }
            if (opcion == 3) {
                opcion = llegir.nextInt();
                System.out.println("a");
            }
        }
    } else if (opcion == 2) {
        System.out.println("on vols anar");
        System.out.println("1. Que Menjen?");
        System.out.println("2. On Habiten?");
        System.out.println("3. Com es Comporten");
        System.out.println("4. Perills per la Especie");
        System.out.print("La teva opció: ");
        opcion = llegir.nextInt();
        if (opcion == 1) {
            opcion = llegir.nextInt();
            System.out.println("Principalment foques peró també poden menjar peixos i carronya de balenes encallades");
            if (opcion == 2) {
                opcion = llegir.nextInt();
                System.out.println("Principalment al Polt Nort");
            }
            if (opcion == 3) {
                opcion = llegir.nextInt();
                System.out.println("Son animals solitaris i excel·lent depredadors i nadados i extremadament aggressius");
            }
            if (opcion == 4) {
                opcion = llegir.nextInt();
                System.out.println("La pèrdua de gel marí a causa del cambi climàtic");
            } else {
                System.out.println("Opción no válida");
            }
        }
    }
}
