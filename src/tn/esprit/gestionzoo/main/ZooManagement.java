package tn.esprit.gestionzoo.main;
import  tn.esprit.gestionzoo.entities.Animal;
import  tn.esprit.gestionzoo.entities.Zoo;


public class ZooManagement {
    /*
    #Prosit1 Code

    private int nbrCages = 20;
    private String zooName = "my zoo";

    public static void main(String[] args) {
        tn.esprit.gestionzoo.main.ZooManagement zoo = new tn.esprit.gestionzoo.main.ZooManagement();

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


    public static void main(String[] args) {
        Zoo myZoo = new Zoo("MyZoo", "Tunis", 20);
        Animal lion = new Animal("Felidae", "Simba", -5, true);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
        Animal snake = new Animal("Serpentes", "Kaa", 3, false);
        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(snake);
        myZoo.displayZoo();
        int index = myZoo.searchAnimal(lion);
        System.out.println("Recherche de " + lion.getName() + " → index retourné = " + index);
        Animal lion2 = new Animal("Felidae", "Simba", 5, true);
        int index2 = myZoo.searchAnimal(lion2);
        System.out.println("Recherche de " + lion2.getName() + " (nouvel objet identique) → index retourné = " + index2);
        Zoo zoo1 = new Zoo("belvedere tn.esprit.gestionzoo.entities.Zoo", "Tunis",25);
        Zoo zoo2 = new Zoo("WildPark", "Gabes",25);
        Animal giraffe = new Animal("Giraffidae", "Melman", 7, true);
        zoo1.addAnimal(lion);
        zoo1.addAnimal(elephant);
        //zoo1.addAnimal(lion2);
        zoo1.removeAnimal(elephant);
        zoo2.addAnimal(giraffe);
        zoo1.listAnimals();
        zoo2.listAnimals();

        int pos = zoo1.searchAnimal(lion);
        System.out.println("Recherche de Simba dans zoo1 → indice = " + pos);
        System.out.println("Zoo1 plein ? " + zoo1.isZooFull());
        Zoo biggerZoo = Zoo.comparerZoo(zoo1, zoo2);
        System.out.println("Le zoo avec le plus d’animaux est : " + biggerZoo.getName());
    }

}

