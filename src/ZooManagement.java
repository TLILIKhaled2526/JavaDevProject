import java.util.Scanner;

public class ZooManagement {

    //Prosit1 Code
  /*
    private int nbrCages = 20;
    private String zooName = "my zoo";

    public static void main(String[] args) {
        ZooManagement zoo = new ZooManagement();

        zoo.displayInfo();
        zoo.getUserInput();
        zoo.displayInfo();
    }


    public void displayInfo() {
        System.out.println("Le zoo \"" + zooName + "\" contient " + nbrCages + " cages.");
    }


    public void getUserInput() {
        Scanner sc = new Scanner(System.in);
        String inputName;
        do {
            System.out.print("Entrez le nom du zoo : ");
            inputName = sc.nextLine().trim();
            if (inputName.isEmpty()) {
                System.out.println("Le nom du zoo ne peut pas être vide.");
            }
        } while (inputName.isEmpty());
        zooName = inputName;

        int inputNbr = -1;
        do {
            System.out.print("Entrez le nombre de cages : ");
            while (!sc.hasNextInt()) {
                System.out.println("Veuillez entrer un entier positif.");
                sc.next();
            }
            inputNbr = sc.nextInt();
            if (inputNbr <= 0) {
                System.out.println("Le nombre de cages doit être un entier positif.");
            }
        } while (inputNbr <= 0);
        nbrCages = inputNbr;

        sc.close();
    }
    */


    //Prosit2 code
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("My Zoo", "Tunis", 20);

        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
        Animal snake = new Animal("Serpentes", "Kaa", 3, false);

        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(snake);


        myZoo.displayZoo();

        System.out.println(myZoo);
        System.out.println(lion);
    }
}

