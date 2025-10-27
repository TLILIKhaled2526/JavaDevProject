package tn.esprit.gestionzoo.main;
import tn.esprit.gestionzoo.entities.*;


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


        Aquatic aquatic = new Aquatic("Mer");
        Terrestrial terrestrial = new Terrestrial(4);
        Dolphin dolphin = new Dolphin("Océan", 25.5f);
        Penguin penguin = new Penguin("Antarctique", 50.2f);

        System.out.println("Tous les animaux ont été créés avec succès !");
        System.out.println(aquatic);
        System.out.println(terrestrial);
        System.out.println(dolphin);
        System.out.println(penguin);
        aquatic.swim();
        dolphin.swim();
        penguin.swim();


        Aquatic[] aquaticAnimals = new Aquatic[10];

        aquaticAnimals[0] = new Aquatic("Mer");
        aquaticAnimals[1] = new Dolphin("Océan", 25.5f);
        aquaticAnimals[2] = new Penguin("Pole Nord", 50.2f);

        myZoo.addAquaticAnimal(aquaticAnimals[0]);
        myZoo.addAquaticAnimal(aquaticAnimals[1]);
        myZoo.addAquaticAnimal(aquaticAnimals[2]);
        //myZoo.addAnimal(aquaticAnimals[3]);
        //myZoo.addAnimal(aquaticAnimals[4]);

        myZoo.addAquaticAnimal(new Dolphin("Mediterian", 30.5f));
        myZoo.addAquaticAnimal(new Penguin("Antarctique", 45.0f));

        myZoo.showAquaticAnimals();

        System.out.println("\nProfondeur maximale des pingouins : " + myZoo.maxPenguinSwimmingDepth() + " m");

        myZoo.displayNumberOfAquaticsByType();

    }



}

